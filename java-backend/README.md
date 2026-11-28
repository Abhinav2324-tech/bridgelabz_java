# BridgeLabz Hello Messaging API

This Spring Boot application demonstrates GET, POST, and PUT requests using plain-text greetings.

## Run locally

Install JDK 17 or newer. From the `java-backend` directory, start the application using the Maven wrapper. The wrapper downloads Maven on its first run.

```powershell
.\mvnw.cmd spring-boot:run
```

```sh
./mvnw spring-boot:run
```

## Try the endpoints

Run these commands in Bash. In Windows PowerShell, use `curl.exe` in place of `curl`. The POST example passes the JSON through standard input to work in both shells.

```sh
curl -w '\n' http://localhost:8080/hello
curl -w '\n' 'http://localhost:8080/hello/query?name=Mark'
curl -w '\n' http://localhost:8080/hello/param/Mark
echo '{"firstName":"Mark","lastName":"Taylor"}' | curl -w '\n' -H 'Content-Type: application/json' --data-binary '@-' http://localhost:8080/hello/post
curl -w '\n' -X PUT 'http://localhost:8080/hello/put/Mark/?lastName=Taylor'
```

| Use case | Method and route | Example response |
| --- | --- | --- |
| UC1 | `GET /hello` | `Hello from BridgeLabz` |
| UC2 | `GET /hello/query?name=Mark` | `Hello Mark from BridgeLabz` |
| UC3 | `GET /hello/param/Mark` | `Hello Mark from BridgeLabz` |
| UC4 | `POST /hello/post` with `firstName` and `lastName` in JSON | `Hello Mark Taylor from BridgeLabz` |
| UC5 | `PUT /hello/put/Mark/?lastName=Taylor` | `Hello Mark Taylor from BridgeLabz` |

The PUT route also works without the trailing slash. Missing or blank required names return HTTP 400.
