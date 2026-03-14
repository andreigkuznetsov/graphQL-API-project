package com.ak.graphql.client;

import com.ak.graphql.client.config.WsConfig;
import com.ak.graphql.client.model.GraphQlRequest;
import com.ak.graphql.client.model.GraphQlWsMessage;
import com.ak.graphql.client.support.HeadersProvider;
import com.ak.graphql.client.support.ObjectMapperFactory;
import com.ak.graphql.util.JsonUtils;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class GraphQlWsClient {

    private final WsConfig wsConfig;
    private final OkHttpClient okHttpClient;
    private final BlockingQueue<String> incomingMessages;

    private WebSocket webSocket;

    public GraphQlWsClient() {
        this.wsConfig = new WsConfig();
        this.okHttpClient = new OkHttpClient.Builder()
                .readTimeout(Duration.ZERO)
                .build();
        this.incomingMessages = new LinkedBlockingQueue<>();
        ObjectMapperFactory.defaultMapper();
    }

    public void connect() {
        Request request = new Request.Builder()
                .url(wsConfig.getBaseUrl())
                .addHeader("Sec-WebSocket-Protocol", "graphql-transport-ws")
                .build();

        this.webSocket = okHttpClient.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onMessage(WebSocket webSocket, String text) {
                incomingMessages.offer(text);
            }

            @Override
            public void onFailure(WebSocket webSocket, Throwable t, okhttp3.Response response) {
                incomingMessages.offer("{\"type\":\"socket_error\",\"payload\":{\"message\":\"" + t.getMessage() + "\"}}");
            }
        });

        sendConnectionInit();
    }

    public void sendConnectionInit() {
        GraphQlWsMessage message = GraphQlWsMessage.builder()
                .type("connection_init")
                .payload(HeadersProvider.wsConnectionInitPayload())
                .build();

        send(message);
    }

    public String subscribe(GraphQlRequest graphQlRequest) {
        String operationId = com.ak.graphql.util.RandomDataUtils.randomOperationId();

        GraphQlWsMessage message = GraphQlWsMessage.builder()
                .id(operationId)
                .type("subscribe")
                .payload(Map.of(
                        "query", graphQlRequest.getQuery(),
                        "variables", graphQlRequest.getVariables() == null ? Map.of() : graphQlRequest.getVariables(),
                        "operationName", graphQlRequest.getOperationName()
                ))
                .build();

        send(message);
        return operationId;
    }

    public void complete(String operationId) {
        GraphQlWsMessage message = GraphQlWsMessage.builder()
                .id(operationId)
                .type("complete")
                .build();

        send(message);
    }

    public String awaitMessage() {
        try {
            return incomingMessages.poll(wsConfig.getConnectionInitTimeoutMs(), java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for WS message", e);
        }
    }

    public <T> T awaitMessage(Class<T> clazz) {
        String message = awaitMessage();
        if (message == null) {
            throw new IllegalStateException("No WS message received within timeout");
        }
        return JsonUtils.fromJson(message, clazz);
    }

    public void disconnect() {
        if (webSocket != null) {
            webSocket.close(1000, "Normal closure");
        }
        incomingMessages.clear();
    }

    private void send(GraphQlWsMessage message) {
        if (webSocket == null) {
            throw new IllegalStateException("WebSocket connection is not established");
        }

        webSocket.send(JsonUtils.toJson(message));
    }
}