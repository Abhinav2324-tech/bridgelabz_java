/*
 * Starts the standalone Java HTTP server used by the reverse-proxy
 * demonstration.
 */
package com.bridgelabz.servlets.demo;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;

import static java.nio.charset.StandardCharsets.UTF_8;

public final class SimpleHttpServer {
    private static final int MAX_BODY_BYTES = 8192;

    private SimpleHttpServer() {
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        int port = args.length == 0 ? 9000 : Integer.parseInt(args[0]);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        route(server, "/", "GET", exchange -> respond(exchange, 200, "Hello from BridgeLabz\n"));
        route(server, "/echoHeader", "GET", SimpleHttpServer::echoHeaders);
        route(server, "/echoGet", "GET", exchange -> echoForm(exchange, exchange.getRequestURI().getRawQuery()));
        route(server, "/echoPost", "POST", SimpleHttpServer::echoBody);
        // Start the worker so its task runs in a separate thread.
        server.start();
        System.out.println("Listening on http://127.0.0.1:" + server.getAddress().getPort());
    }

    private static void route(HttpServer server, String path, String method, HttpHandler handler) {
        // Create context using the supplied values.
        server.createContext(path, exchange -> {
            try (exchange) {
                if (!path.equals(exchange.getRequestURI().getPath())) {
                    respond(exchange, 404, "Route not found\n");
                } else if (!method.equals(exchange.getRequestMethod())) {
                    exchange.getResponseHeaders().set("Allow", method);
                    respond(exchange, 405, "Method not allowed\n");
                } else {
                    handler.handle(exchange);
                }
            }
        });
    }

    private static void echoHeaders(HttpExchange exchange) throws IOException {
        // Look up the request headers used by this operation.
        StringBuilder result = new StringBuilder();
        exchange.getRequestHeaders().forEach((name, values) ->
                result.append(name).append(": ").append(String.join(", ", values)).append('\n'));
        respond(exchange, 200, result.toString());
    }

    private static void echoBody(HttpExchange exchange) throws IOException {
        // Look up the n bytes used by this operation.
        byte[] bytes = exchange.getRequestBody().readNBytes(MAX_BODY_BYTES + 1);
        if (bytes.length > MAX_BODY_BYTES) {
            respond(exchange, 413, "Form body is too large\n");
            return;
        }
        echoForm(exchange, new String(bytes, UTF_8));
    }

    private static void echoForm(HttpExchange exchange, String form) throws IOException {
        // Build the result incrementally by appending each selected piece.
        StringBuilder result = new StringBuilder();
        try {
            if (form != null && !form.isEmpty()) {
                for (String pair : form.split("&")) {
                    String[] parts = pair.split("=", 2);
                    String name = URLDecoder.decode(parts[0], UTF_8);
                    String value = parts.length == 2 ? URLDecoder.decode(parts[1], UTF_8) : "";
                    result.append(name).append(" = ").append(value).append('\n');
                }
            }
        } catch (IllegalArgumentException exception) {
            respond(exchange, 400, "Invalid form encoding\n");
            return;
        }
        respond(exchange, 200, result.toString());
    }

    private static void respond(HttpExchange exchange, int status, String message) throws IOException {
        // Look up the bytes used by this operation.
        byte[] body = message.getBytes(UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        exchange.sendResponseHeaders(status, body.length);
        exchange.getResponseBody().write(body);
    }
}
