# Bank Microservices POC

A Spring Boot proof of concept for managing bank beneficiaries and transfers. The project demonstrates a Maven multi-module architecture with CQRS and Event Sourcing using Axon Framework, plus a chatbot that can read service data through MCP tools.

## Services

| Module | Responsibility | Default URL |
|---|---|---|
| `beneficiaires` | Create and query beneficiaries | `http://localhost:8080` |
| `transfer-service` | Create transfers, update their status, and query transfers | `http://localhost:8081` |
| `chatbot-service` | Ask questions about beneficiary and transfer data using OpenAI and MCP | `http://localhost:8082` |

The beneficiary and transfer services publish events to Axon Server and maintain H2 read projections. The transfer service currently simulates the source-account balance check.

## Requirements

- Java 25
- Docker with Docker Compose
- An OpenAI API key to use the chatbot

## Run locally

From the repository root, start Axon Server:

```bash
docker compose up -d
```

In separate terminals, start the services:

```bash
./mvnw -pl beneficiaires spring-boot:run
./mvnw -pl transfer-service spring-boot:run
```

Set `OPENAI_API_KEY` in your environment, then start the chatbot:

```bash
export OPENAI_API_KEY="your-new-api-key"
./mvnw -pl chatbot-service spring-boot:run
```

Keep the beneficiary and transfer services running so the chatbot can connect to their MCP endpoints. The API key is a secret: do not commit it or put it in source control.

## Swagger and example endpoints

Each service exposes Swagger UI at `/swagger-ui/index.html`:

- Beneficiaries: `http://localhost:8080/swagger-ui/index.html`
- Transfers: `http://localhost:8081/swagger-ui/index.html`
- Chatbot: `http://localhost:8082/swagger-ui/index.html`

The chatbot also provides `GET /api/chat/tools` to list discovered MCP tools and `POST /api/chat` to ask a question:

```json
{
  "question": "List my beneficiaries"
}
```

Axon Server's local console is at `http://localhost:8024`.

## Tests

Run all module tests from the repository root:

```bash
./mvnw test
```
