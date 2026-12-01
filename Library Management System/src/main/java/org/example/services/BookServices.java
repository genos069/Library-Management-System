package org.example.services;

import org.example.entity.Books;
import org.example.repository.BooksRepository;

import java.sql.*;

public class BookServices {

    public void addBooks(Books book) {
        BooksRepository booksRepository = new BooksRepository();
        booksRepository.addBooks(book);

    }

    public String deleteBook(Integer id) {
        BooksRepository booksRepository = new BooksRepository();
        String res = booksRepository.deleteBook(id);
        return res;
    }

    public String updateBook(Integer id , Books Book) {
        BooksRepository booksRepository = new BooksRepository();
        String res = booksRepository.updateBook(id);
        return res;
    }

    public String getBook(Integer id) {
        BooksRepository booksRepository = new BooksRepository();
        String res = booksRepository.getBook(id);
        return res;
    }
}
