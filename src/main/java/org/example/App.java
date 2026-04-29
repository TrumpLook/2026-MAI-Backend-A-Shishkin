package org.example;

import io.undertow.Undertow;
import io.undertow.server.HttpHandler;
import io.undertow.server.HttpServerExchange;
import io.undertow.util.Headers;

public class App {
    public static void main(String[] args) {
        Undertow server = Undertow.builder()
                .addHttpListener(8000, "127.0.0.1")
                .setHandler(new HttpHandler() {
                    @Override
                    public void handleRequest(HttpServerExchange exchange) throws Exception {
                        String password = PasswordGenerator.generate();

                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }

                        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "text/plain; charset=utf-8");
                        exchange.getResponseSender().send(password);
                    }
                })
                .build();
        server.start();
        System.out.println("Java-сервер запущен на http://127.0.0.1:8000");
    }
}