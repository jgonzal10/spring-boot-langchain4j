## Spring Boot + LangChain4j (Ollama) + OpenTelemetry

Use PowerShell from the project root (`spring-boot` folder).

### 1. Prerequisites

- Java 17 installed
- Ollama installed and running

### 2. Verify Ollama and model

```powershell
ollama list
ollama pull llama3.2
```

### 3. Build

```powershell
./mvnw -q -DskipTests compile
```

### 4. Run the app

```powershell
./mvnw spring-boot:run
```

Default port is configured in `src/main/resources/application.properties`:

```properties
server.port=8088
```

### 5. Test endpoints

Health:

```powershell
curl.exe "http://localhost:8088/health"
```

Chat:

```powershell
curl.exe "http://localhost:8088/chat?message=Give%20me%20a%20soccer%20training%20plan%20for%20beginner%20Kids"
```

### 6. Troubleshooting

- `404 /chat`: check the app is running on the same port you are calling.
- `500 /chat`: verify Ollama is running and the model name in `application.properties` exists in `ollama list`.
- Port in use: change `server.port` and restart.
