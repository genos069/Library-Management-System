package org.example.services;

import org.example.entity.Books;
import org.example.repository.BooksRepository;

public class BookServices {

    private final BooksRepository booksRepository;

    public BookServices(BooksRepository booksRepository){
        this.booksRepository = booksRepository;
    };

    public String addBooks(Books book) {
        String res = booksRepository.addBooks(book);
        return res;
    }

    public String deleteBook(Integer id) {
        String res = booksRepository.deleteBook(id);
        return res;
    }

    public String updateBook(Integer id , Books Book) {
        String res = booksRepository.updateBook(id,Book);
        return res;
    }

    public String getBook(Integer id) {
        String res = booksRepository.getBook(id);
        if (res == null){
            res = "no books found";
        }
        return res;
    }
}
