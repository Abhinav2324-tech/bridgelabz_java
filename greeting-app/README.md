# BridgeLabz Greeting App

A Spring Boot JSON API that generates greetings and stores them with Spring Data JPA and H2.

## Run locally

Use JDK 17 or newer. From the `greeting-app` directory, run `.\mvnw.cmd spring-boot:run` on Windows or `./mvnw spring-boot:run` on macOS/Linux.

The app listens on port **8083** and creates its H2 database under `data/`. Saved greetings persist between runs. Run commands from the same directory to reopen the same database.

## Endpoints

| Method and path | Result |
| --- | --- |
| `GET /greetings/preview` | Generate an unsaved greeting using optional `firstName` and `lastName` query parameters |
| `POST /greetings` | Save a greeting using an optional JSON body with `firstName` and `lastName`. Returns HTTP 201 and a `Location` header |
| `GET /greetings/{id}` | Find one saved greeting |
| `GET /greetings` | List all saved greetings in ascending ID order |
| `PUT /greetings/{id}` | Replace the greeting with the JSON body's non-blank `message` |
| `DELETE /greetings/{id}` | Delete one saved greeting and return HTTP 204 |

Names are trimmed. If both names are omitted or blank, the preview or create request produces `Hello World`. A missing greeting returns HTTP 404.

## Try the API

Use `curl.exe` on Windows PowerShell. Replace `1` below with the ID returned by your create request.

```sh
curl http://localhost:8083/greetings/preview
curl 'http://localhost:8083/greetings/preview?firstName=Mark&lastName=Taylor'
echo '{"firstName":"Mark","lastName":"Taylor"}' | curl -i -H 'Content-Type: application/json' --data-binary '@-' http://localhost:8083/greetings
curl http://localhost:8083/greetings/1
curl http://localhost:8083/greetings
echo '{"message":"Good morning, Mark!"}' | curl -X PUT -H 'Content-Type: application/json' --data-binary '@-' http://localhost:8083/greetings/1
curl -i -X DELETE http://localhost:8083/greetings/1
```
