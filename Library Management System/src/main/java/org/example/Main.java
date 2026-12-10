package org.example;


import org.example.config.ServerConfig;
import org.example.controllers.BooksController;
import org.example.repository.BooksRepository;
import org.example.services.BookServices;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        BooksRepository repository = new BooksRepository();
        BookServices services = new BookServices(repository);
        BooksController controller = new BooksController(services);
        ServerConfig serverConfig = new ServerConfig(controller);
        try {
            String res = serverConfig.startServer();
            System.out.println(res);
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}