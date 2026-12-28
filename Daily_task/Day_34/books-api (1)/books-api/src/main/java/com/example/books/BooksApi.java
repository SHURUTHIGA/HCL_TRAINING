package com.example.books;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/** REST API for books. Listens on the loopback address only. */
public final class BooksApi implements AutoCloseable {
    private static final int MAX_BODY_BYTES = 4096;

    private final BookService service;
    private final HttpServer server;

    public BooksApi(BookService service, int port) throws IOException {
        this.service = service;
        this.server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), port), 0);
        server.createContext("/books", this::handle);
    }

    public static void main(String[] args) throws IOException {
        new BooksApi(new BookService(), 8080).start();
    }

    public void start() {
        server.start();
    }

    public int port() {
        return server.getAddress().getPort();
    }

    @Override
    public void close() {
        server.stop(0);
    }

    private void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            try {
                route(exchange);
            } catch (IllegalArgumentException e) {
                sendError(exchange, 400, e.getMessage());
            } catch (NoSuchElementException e) {
                sendError(exchange, 404, e.getMessage());
            } catch (IllegalStateException e) {
                sendError(exchange, 409, e.getMessage());
            }
        }
    }

    private void route(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String[] parts = exchange.getRequestURI().getPath().split("/");
        if (parts.length < 2 || !"books".equals(parts[1])) {
            sendError(exchange, 404, "Not found");
        } else if (parts.length == 2 && "GET".equals(method)) {
            String author = parse(exchange.getRequestURI().getRawQuery()).get("author");
            String json = service.search(author).stream().map(BooksApi::toJson)
                    .collect(Collectors.joining(",", "[", "]"));
            send(exchange, 200, json);
        } else if (parts.length == 2 && "POST".equals(method)) {
            byte[] body = exchange.getRequestBody().readNBytes(MAX_BODY_BYTES + 1);
            if (body.length > MAX_BODY_BYTES) {
                sendError(exchange, 413, "Request body too large");
                return;
            }
            Map<String, String> form = parse(new String(body, StandardCharsets.UTF_8));
            send(exchange, 201, toJson(service.add(form.get("title"), form.get("author"))));
        } else if (parts.length == 3 && "GET".equals(method)) {
            Book book = service.find(Integer.parseInt(parts[2]))
                    .orElseThrow(() -> new NoSuchElementException("Book not found"));
            send(exchange, 200, toJson(book));
        } else if (parts.length == 3 && "DELETE".equals(method)) {
            if (service.delete(Integer.parseInt(parts[2]))) {
                exchange.sendResponseHeaders(204, -1);
            } else {
                sendError(exchange, 404, "Book not found");
            }
        } else if (parts.length == 4 && "POST".equals(method) && "borrow".equals(parts[3])) {
            send(exchange, 200, toJson(service.borrow(Integer.parseInt(parts[2]))));
        } else if (parts.length == 4 && "POST".equals(method) && "return".equals(parts[3])) {
            send(exchange, 200, toJson(service.giveBack(Integer.parseInt(parts[2]))));
        } else {
            sendError(exchange, 405, "Unsupported request");
        }
    }

    private static Map<String, String> parse(String encoded) {
        Map<String, String> values = new HashMap<>();
        if (encoded == null) {
            return values;
        }
        for (String pair : encoded.split("&")) {
            int equals = pair.indexOf('=');
            if (equals > 0) {
                values.put(pair.substring(0, equals),
                        URLDecoder.decode(pair.substring(equals + 1), StandardCharsets.UTF_8));
            }
        }
        return values;
    }

    private static String toJson(Book book) {
        return "{\"id\":" + book.id() + ",\"title\":" + quote(book.title())
                + ",\"author\":" + quote(book.author()) + ",\"available\":" + book.available() + "}";
    }

    private static String quote(String value) {
        StringBuilder json = new StringBuilder("\"");
        for (char c : String.valueOf(value).toCharArray()) {
            if (c == '"' || c == '\\') {
                json.append('\\').append(c);
            } else if (c < ' ') {
                json.append(String.format("\\u%04x", (int) c));
            } else {
                json.append(c);
            }
        }
        return json.append('"').toString();
    }

    private static void sendError(HttpExchange exchange, int status, String message) throws IOException {
        send(exchange, status, "{\"error\":" + quote(message) + "}");
    }

    private static void send(HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
    }
}
