package org.example.controllers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.example.services.BookServices;

import java.io.IOException;
import java.io.OutputStream;


public class BooksController implements HttpHandler {

    private final BookServices bookServices;

    public BooksController(BookServices bookServices) {
        this.bookServices = bookServices;
    }


    @Override
    public void handle(HttpExchange handler) throws IOException {
        route(handler);
    }

    private void route(HttpExchange handler) throws IOException {

        String path = handler.getRequestURI().getPath();
        String method = handler.getRequestMethod();

        if (path.equals("/") && method.equals("GET")) {

        } else if (path.equals("/create") && method.equals("POST")) {
            createBook(handler);
        } else if (path.equals("/book/{id}") && method.equals("GET")) {
            getBook(handler,path);
        } else if (path.equals("/update/{id}") && method.equals("PUT")) {
            updateBook(handler,path);
        } else if (path.equals("/delete/{id}") && method.equals("DELETE")) {
            deleteBook(handler,path);
        } else {
            sendResponse(handler, 404, "Path not Found.");
        }
    }

    private void sendResponse(HttpExchange handler, int statusCode, String response) throws IOException {
        handler.sendResponseHeaders(statusCode, response.length());
        OutputStream outputStream = handler.getResponseBody();
        outputStream.write(response.getBytes());
        outputStream.close();
    }
    private void createBook(HttpExchange handler){

    }
    private void getBook(HttpExchange handler,String path){
        try {
            int id = Integer.parseInt(path.substring("/books/".length()))
            String res = bookServices.getBook(id);
            sendResponse(handler,200,res);
        }catch (Exception e){
            sendResponse(handler,500,"Book Fetching Failed");
        }
    }
    private void updateBook(HttpExchange handler,String path){

    }
    private void deleteBook(HttpExchange handler,String path){

    }

}
