package org.example.services;

import org.example.entity.Books;
import org.example.repository.BooksRepository;

public class BookServices {

    private final BooksRepository booksRepository;

    public BookServices(BooksRepository booksRepository){
        this.booksRepository = booksRepository;
    };

    public void addBooks(Books book) {
        booksRepository.addBooks(book);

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
        return res;
    }
}
