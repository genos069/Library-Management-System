package org.example.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.example.entity.Books;
import org.example.services.BookServices;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;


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
        System.out.println(path+method);

        if (path.equals("/") && method.equals("GET")) {
            sendResponse(handler,200,"welcome to the homepage.");
        } else if (path.equals("/create") && method.equals("POST")) {
            createBook(handler);
        } else if (path.startsWith("/book/") && method.equals("GET")) {
            getBook(handler,path);
        } else if (path.startsWith("/update/") && method.equals("PUT")) {
            updateBook(handler,path);
        } else if (path.startsWith("/delete/") && method.equals("DELETE")) {
            deleteBook(handler,path);
        } else {
            sendResponse(handler, 405, "Path not Found.");
        }
    }

    private void sendResponse(HttpExchange handler, int statusCode, String response) throws IOException {
        byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
        handler.getResponseHeaders().set(
                "Content-Type","text/plain; charset=UTF-8"
        );
        handler.sendResponseHeaders(statusCode, responseBytes.length);
        try(OutputStream outputStream = handler.getResponseBody();){
            outputStream.write(responseBytes);
        }
    }
    private void createBook(HttpExchange handler) throws IOException{
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream requestBody = handler.getRequestBody();
            Books book = mapper.readValue(requestBody,Books.class);
            String res = bookServices.addBooks(book);
            sendResponse(handler,201,res);

        } catch (Exception e) {
            sendResponse(handler,500,"Book creation Failed.");
        }

    }
    private void getBook(HttpExchange handler,String path) throws IOException{
        try {
            int id = Integer.parseInt(path.substring("/book/".length()));
            String res = bookServices.getBook(id);
            sendResponse(handler,200,res);
        }catch (Exception e){
            sendResponse(handler,500,"Book Fetching Failed"+e.getMessage());
        }
    }
    private void updateBook(HttpExchange handler,String path) throws IOException{
        try {
            int id = Integer.parseInt(path.substring("/update/".length()));
            ObjectMapper mapper = new ObjectMapper();
            InputStream requestBody = handler.getRequestBody();
            Books book = mapper.readValue(requestBody,Books.class);
            String res = bookServices.updateBook(id,book);
            sendResponse(handler,200,res);
        }catch (Exception e){
            sendResponse(handler,500,"Book Fetching Failed"+e.getMessage());
        }
    }
    private void deleteBook(HttpExchange handler,String path) throws IOException{
        try {
            int id = Integer.parseInt(path.substring("/delete/".length()));
            String res = bookServices.deleteBook(id);
            sendResponse(handler,200,res);
        }catch (Exception e){
            sendResponse(handler,500,"Book Fetching Failed"+e.getMessage());
        }
    }

}
