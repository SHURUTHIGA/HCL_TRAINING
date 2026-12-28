package com.example.books;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BooksApiTest {
    private final HttpClient client = HttpClient.newHttpClient();
    private BooksApi api;

    @BeforeEach
    void start() throws Exception {
        api = new BooksApi(new BookService(), 0);
        api.start();
    }

    @AfterEach
    void stop() {
        api.close();
    }

    @Test
    void bookLifecycle() throws Exception {
        String json = "{\"id\":1,\"title\":\"Emma\",\"author\":\"Austen\",\"available\":true}";

        check("POST", "/books", "title=Emma&author=Austen", 201, json);
        check("GET", "/books/1", "", 200, json);
        check("GET", "/books", "", 200, "[" + json + "]");
        check("GET", "/books?author=nobody", "", 200, "[]");
        check("POST", "/books/1/borrow", "", 200, json.replace("true", "false"));
        check("POST", "/books/1/return", "", 200, json);
        check("DELETE", "/books/1", "", 204, "");
    }

    @Test
    void errorStatuses() throws Exception {
        status("POST", "/books", "author=A", 400);
        status("POST", "/books", "title=" + "a".repeat(5000), 413);
        status("GET", "/books/abc", "", 400);
        status("GET", "/books/9", "", 404);
        status("DELETE", "/books/9", "", 404);
        status("GET", "/booksX", "", 404);
        status("PUT", "/books", "", 405);
        status("POST", "/books/1/unknown", "", 405);
        status("POST", "/books", "title=T&author=A", 201);
        status("POST", "/books/1/return", "", 409);
    }

    @Test
    void specialCharactersAreEscaped() throws Exception {
        check("POST", "/books", "title=%22%5C%01&author=A", 201,
                "{\"id\":1,\"title\":\"\\\"\\\\\\u0001\",\"author\":\"A\",\"available\":true}");
    }

    private HttpResponse<String> send(String method, String path, String body) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + api.port() + path))
                .method(method, HttpRequest.BodyPublishers.ofString(body))
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private void status(String method, String path, String body, int expected) throws Exception {
        assertEquals(expected, send(method, path, body).statusCode(), method + " " + path);
    }

    private void check(String method, String path, String body, int status, String json) throws Exception {
        HttpResponse<String> response = send(method, path, body);
        assertEquals(status, response.statusCode());
        assertEquals(json, response.body());
    }
}
