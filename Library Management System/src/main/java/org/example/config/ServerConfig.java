package org.example.config;

import com.sun.net.httpserver.HttpServer;
import org.example.controllers.BooksController;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class ServerConfig {

    public final BooksController booksController;

    public ServerConfig(BooksController booksController){
        this.booksController = booksController;
    }

    public String startServer() throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(3000),0
        );

        server.createContext("/",booksController);
        server.createContext("/create",booksController);
        server.createContext("/book/{id}",booksController);
        server.createContext("/update/{id}",booksController);
        server.createContext("/delete/{id}",booksController);


        server.start();
        return "server Running on localhost:3000";
    }
}
