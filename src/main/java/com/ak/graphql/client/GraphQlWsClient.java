package com.ak.graphql.client;

import com.ak.graphql.client.config.WsConfig;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlWsMessage;
import com.ak.graphql.client.support.HeadersProvider;
import com.ak.graphql.util.JsonUtils;
import com.ak.graphql.util.RandomDataUtils;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class GraphQlWsClient {

    private static final Logger log = LoggerFactory.getLogger(GraphQlWsClient.class);

    private static final OkHttpClient SHARED_CLIENT = new OkHttpClient.Builder()
            .readTimeout(Duration.ZERO)
            .build();

    private final WsConfig wsConfig;
    private final BlockingQueue<String> incomingMessages;

    private WebSocket webSocket;

    public GraphQlWsClient() {
        this.wsConfig = new WsConfig();
        this.incomingMessages = new LinkedBlockingQueue<>();
    }

    public void connect() {
        disconnect();

        log.info("Opening WebSocket connection: {}", wsConfig.getBaseUrl());

        Request request = new Request.Builder()
                .url(wsConfig.getBaseUrl())
                .addHeader("Sec-WebSocket-Protocol", "graphql-transport-ws")
                .build();

        this.webSocket = SHARED_CLIENT.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(WebSocket webSocket, Response response) {
                log.info("WebSocket connection opened");
                log.debug("WebSocket handshake response code: {}", response.code());
            }

            @Override
            public void onMessage(WebSocket webSocket, String text) {
                log.debug("WebSocket message received: {}", text);
                incomingMessages.offer(text);
            }

            @Override
            public void onClosing(WebSocket webSocket, int code, String reason) {
                log.info("WebSocket closing: code={}, reason={}", code, reason);
            }

            @Override
            public void onClosed(WebSocket webSocket, int code, String reason) {
                log.info("WebSocket closed: code={}, reason={}", code, reason);
            }

            @Override
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                log.error("WebSocket failure: {}", t.getMessage(), t);
                incomingMessages.offer("{\"type\":\"socket_error\",\"payload\":{\"message\":\"" + t.getMessage() + "\"}}");
            }
        });

        sendConnectionInit();
        awaitConnectionAck();
    }

    public String subscribe(GraphQlRequest graphQlRequest) {
        String operationId = RandomDataUtils.randomOperationId();

        GraphQlWsMessage message = GraphQlWsMessage.builder()
                .id(operationId)
                .type("subscribe")
                .payload(Map.of(
                        "query", graphQlRequest.getQuery(),
                        "variables", graphQlRequest.getVariables() == null ? Map.of() : graphQlRequest.getVariables(),
                        "operationName", graphQlRequest.getOperationName()
                ))
                .build();

        log.info("WebSocket subscribe: operationId={}, operationName={}",
                operationId, graphQlRequest.getOperationName());
        log.debug("WebSocket subscribe payload: {}", JsonUtils.toJson(message));

        send(message);
        return operationId;
    }

    public void complete(String operationId) {
        if (webSocket == null) {
            return;
        }

        GraphQlWsMessage message = GraphQlWsMessage.builder()
                .id(operationId)
                .type("complete")
                .build();

        log.info("WebSocket complete: operationId={}", operationId);
        log.debug("WebSocket complete payload: {}", JsonUtils.toJson(message));

        send(message);
    }

    public String awaitMessage() {
        try {
            String message = incomingMessages.poll(wsConfig.getConnectionInitTimeoutMs(), TimeUnit.MILLISECONDS);
            log.debug("WebSocket awaitMessage result: {}", message);
            return message;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for WS message", e);
        }
    }

    public String awaitConnectionAck() {
        String message = awaitMessage();

        if (message == null) {
            throw new IllegalStateException("No WS message received after connection_init");
        }

        if (!message.contains("\"type\":\"connection_ack\"") && !message.contains("\"connection_ack\"")) {
            throw new IllegalStateException("Expected connection_ack but got: " + message);
        }

        log.info("WebSocket connection acknowledged");
        return message;
    }

    public String awaitNextDataMessage() {
        long deadline = System.currentTimeMillis() + wsConfig.getConnectionInitTimeoutMs();

        while (System.currentTimeMillis() < deadline) {
            String message = awaitMessage();
            if (message == null) {
                continue;
            }

            if (message.contains("\"type\":\"next\"")) {
                log.info("WebSocket next/data message received");
                return message;
            }
        }

        throw new IllegalStateException("No next message received within timeout");
    }

    public void disconnect() {
        if (webSocket != null) {
            try {
                log.info("Closing WebSocket connection");
                webSocket.close(1000, "Normal closure");
            } catch (Exception e) {
                log.warn("Error while closing WebSocket: {}", e.getMessage());
            } finally {
                webSocket.cancel();
                webSocket = null;
            }
        }

        incomingMessages.clear();
    }

    private void sendConnectionInit() {
        GraphQlWsMessage message = GraphQlWsMessage.builder()
                .type("connection_init")
                .payload(HeadersProvider.wsConnectionInitPayload())
                .build();

        log.info("Sending WebSocket connection_init");
        log.debug("WebSocket connection_init payload: {}", JsonUtils.toJson(message));

        send(message);
    }

    private void send(GraphQlWsMessage message) {
        if (webSocket == null) {
            throw new IllegalStateException("WebSocket connection is not established");
        }

        webSocket.send(JsonUtils.toJson(message));
    }
}