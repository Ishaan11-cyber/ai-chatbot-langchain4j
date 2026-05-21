# AI Chatbot using Spring Boot + LangChain4j + Ollama

This is a simple AI chatbot backend application built using:

- Java
- Spring Boot
- LangChain4j
- Ollama
- Qwen Local LLM

## Features
- REST API chatbot
- Local AI integration
- LangChain4j integration
- Ollama local model support

## API Endpoint

POST:
```http
/api/v1/chat
```

Request Body:
```json
{
  "message": "Hello AI"
}
```

## Tech Stack
- Java 21
- Spring Boot
- LangChain4j
- Ollama

## Run Locally

1. Install Ollama
2. Run model:

```bash
ollama run qwen2.5:1.5b
```

3. Start Spring Boot app