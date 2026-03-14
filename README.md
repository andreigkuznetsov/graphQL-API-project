# GraphQL API Automation Framework

Автоматизированный тестовый фреймворк для тестирования **GraphQL API** пользовательских аккаунтов.

Проект демонстрирует архитектуру **масштабируемого фреймворка для тестирования GraphQL Query, Mutation и Subscription**, включая сценарии с **почтовыми уведомлениями и WebSocket событиями**.

Репозиторий показывает, как можно построить **поддерживаемый, читаемый и расширяемый automation framework**, приближенный к тем, что используются в реальных production-проектах.

---

# 🎯 Цель проекта

Основная цель проекта — продемонстрировать:

- архитектуру фреймворка для **GraphQL API тестирования**
- тестирование **Query / Mutation / Subscription**
- автоматизацию сценариев с **email-подтверждениями**
- обработку **асинхронных событий**
- чистое разделение ответственности внутри тестового фреймворка
- читаемые **бизнес-ориентированные тесты**

Проект спроектирован так, чтобы быть похожим на **production automation framework**, применяемый для тестирования backend-систем.

---

# ⚙️ Технологический стек

| Технология | Назначение |
|---|---|
| Java 21 | основной язык |
| Gradle | система сборки |
| JUnit 5 | тестовый фреймворк |
| Rest Assured | HTTP клиент |
| Jackson | сериализация JSON |
| SLF4J | abstraction логирования |
| Logback | backend логирования |
| Awaitility | ожидание асинхронных событий |
| WebSocket Client | GraphQL subscription |

---

# 🧠 Архитектурные принципы

Фреймворк построен на нескольких ключевых принципах.

## Разделение ответственности (Separation of Concerns)

Каждый слой отвечает только за свою задачу.

```text
Tests
↓
Steps
↓
Services
↓
Clients
↓
External Systems
```

---

## Читаемость тестов

Тесты должны описывать **пользовательский сценарий**, а не детали HTTP-запросов.

Пример теста:

```java
@Test
void userShouldResetPassword() {
    var user = authSteps.registerAndActivateUser();
    authSteps.resetPassword(user);
    var token = mailSteps.getResetPasswordToken(user.email());
    authSteps.changePassword(user, token);
}
```

Такой стиль делает тест похожим на user story.

## Повторное использование компонентов

Общая логика вынесена в отдельные слои:

| Слой | Ответственность |
|-----|----------------|
| Client | Низкоуровневое взаимодействие с внешними сервисами (HTTP, WebSocket, Mail API) |
| Service | Формирование GraphQL запросов, передача variables, вызов клиентов |
| Steps | Бизнес-действия пользователя (регистрация, логин, смена пароля и т.д.) |
| Assertions | Проверки ответов API и бизнес-инвариантов |
| Tests | Описание тестовых сценариев |

---

## 🧱 Архитектура проекта

### Client Layer

Слой взаимодействия с внешними сервисами.

---

### GraphQL HTTP Client

```text
GraphQlHttpClient
```

### Функции клиента

- отправка GraphQL запросов
- сериализация запроса
- десериализация ответа
- логирование request/response

---

### GraphQL WebSocket Client

```text
GraphQlWsClient
```

Используется для:

GraphQL subscriptions
тестирования realtime-событий

Пример события:

```text
userLogin subscription
```

### Mail Client

```text
MailClient
```

Позволяет автоматизировать сценарии:

- активация аккаунта
- сброс пароля
- извлечение токенов из письма

## 📦 GraphQL слой

GraphQL операции вынесены в отдельные классы.

### Пример GraphQL запроса

```java
mutation ResetAccountPassword($resetPassword: ResetPasswordInput) {
    resetAccountPassword(resetPassword: $resetPassword) {
        resource {
            login
        }
    }
}
```

### Классы, содержащие GraphQL операции

```text
AccountQueries
AuthMutations
AuthSubscriptions
```

### Преимущества такого подхода

- отсутствие inline GraphQL в коде
- централизованное хранение запросов
- проще обновлять схему API

---

## 🔧 Service Layer

Сервисы формируют GraphQL request и вызывают клиента.

### Пример структуры

```text
AuthService
 ├── registerAccount()
 ├── activateAccount()
 ├── loginAccount()
 ├── resetPassword()
 └── changePassword()
```

### Ответственности слоя

- формирование operationName
- передача variables
- маппинг ответа в DTO

---

## 🚶 Step Layer

Steps описывают действия пользователя.

### Примеры классов

```text
AuthSteps
AccountSteps
MailSteps
```

### Примеры действий

```text
register user
activate user
login user
reset password
update profile
logout sessions
```

Этот слой делает тесты читаемыми и приближенными к бизнес-сценариям.

---

## 🧪 Структура тестов

Тесты сгруппированы по доменам.

```text
tests
 ├── account
 ├── auth
 └── subscription
```

### Примеры тестов

| Тест | Назначение |
|-----|------------|
| AccountCurrentPositiveTest | Проверка `query` текущего пользователя |
| ResetPasswordTest | Сценарий сброса пароля |
| ChangePasswordTest | Смена пароля по токену |
| LogoutAllAccountTest | Закрытие всех сессий пользователя |
| UserLoginSubscriptionTest | Проверка GraphQL `subscription` |

---

## 🔐 Пример пользовательского сценария

Сценарий регистрации и активации:

```text
registerAccount
     ↓
получение письма
     ↓
извлечение activationToken
     ↓
activateAccount
     ↓
loginAccount
     ↓
accountCurrent
```

Сценарий сброса пароля:

```text
resetAccountPassword
     ↓
получение письма
     ↓
извлечение token
     ↓
changeAccountPassword
```

---

## 📊 Логирование

Используется SLF4J + Logback.

Логируются:

- GraphQL operationName
- тело запроса
- тело ответа
- статус ответа
- время выполнения

Пример лога:

```text
2026-03-14 21:24:15.786 [Test worker] INFO  com.ak.graphql.client.GraphQlHttpClient - GraphQL request: operationName=registerAccount, url=http://185.185.143.231:5051/graphql
2026-03-14 21:24:15.789 [Test worker] DEBUG com.ak.graphql.client.GraphQlHttpClient - GraphQL request headers: {Content-Type=application/json, Accept=application/json}
2026-03-14 21:24:15.789 [Test worker] DEBUG com.ak.graphql.client.GraphQlHttpClient - GraphQL request body: {"operationName":"registerAccount","query":"mutation registerAccount($registration: RegistrationInput) {\n  registerAccount(registration: $registration) {\n    id\n    login\n  }\n}\n","variables":{"registration":{"login":"userCRet6C","email":"userCRet6C@mail.ru","password":"Password123!"}}}
2026-03-14 21:24:16.764 [Test worker] INFO  com.ak.graphql.client.GraphQlHttpClient - GraphQL response: operationName=registerAccount, statusCode=200, durationMs=968
2026-03-14 21:24:16.765 [Test worker] DEBUG com.ak.graphql.client.GraphQlHttpClient - GraphQL response body: {"data":{"registerAccount":{"id":"65c6375e-d32a-432e-a396-3465094ec9ab","login":"userCRet6C"}}}
2026-03-14 21:24:18.871 [awaitility-thread] INFO  com.ak.graphql.client.MailClient - Mail request: url=http://185.185.143.231:8085/mail/mail/messages, limit=50
2026-03-14 21:24:18.963 [awaitility-thread] INFO  com.ak.graphql.client.MailClient - Mail response: statusCode=200
```

Это значительно упрощает диагностику тестов.

---

## ▶️ Запуск тестов

Запуск всех тестов:

```bash
gradle test
```

или

```bash
./gradlew test
```

Запуск одного теста:

```bash
gradle test --tests "com.ak.graphql.tests.account.AccountCurrentPositiveTest"
```

---

## 🔮 Возможные улучшения

Проект можно расширить:
- интеграция Allure отчетов
- настройка CI/CD pipeline
- GraphQL schema validation
- test data builders
- contract testing
- retry-механизмы
- нагрузочное тестирование API

---

## 💡 Что демонстрирует проект

Этот проект демонстрирует навыки:
- разработки automation framework
-тестирования GraphQL API
- архитектуры тестов
- автоматизации сложных пользовательских сценариев
- интеграционного тестирования backend-систем

---

## 👤 Автор

### Андрей Кузнецов

QA Fullstack Engineer

Специализация:
- API тестирование
- Java automation
- архитектура тестовых фреймворков
- тестирование backend-систем
