package com.example;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) throws Exception {

        App app = new App();

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8080), 0
        );

        server.createContext("/", exchange -> {

            String response =
                "<h1>Java Maven Jenkins Pipeline</h1>" +
                "<h2>Addition Result: " + app.add(10, 20) + "</h2>";

            byte[] bytes = response.getBytes();

            exchange.getResponseHeaders()
                    .set("Content-Type", "text/html; charset=UTF-8");

            exchange.sendResponseHeaders(200, bytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.start();

        System.out.println("Server running on port 8080");
    }
}
