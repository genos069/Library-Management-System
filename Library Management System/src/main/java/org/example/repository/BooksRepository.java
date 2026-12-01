package org.example.repository;

import org.example.entity.Books;

import java.sql.*;

public class BooksRepository {
    String url = "jdbc:mysql://localhost:3306/books";
    String name = "root";
    String password = "root123";


    public void addBooks(Books book) {
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {
                Statement statement = conn.createStatement();

                String addSql = """
                        insert into Books (title,author,count,price)
                        + values('%s','%s','%d','%d')
                        """.formatted(book.getTitle(), book.getAuthor(), book.getCount(), book.getPrice());

                int result = statement.executeUpdate(addSql);

                if (result == 1) {
                    System.out.println("Book added successfully");
                } else {
                    System.out.println("Book addition Failed");
                }

            } catch (SQLException e) {
                System.out.println("Adding New Book failed.");
            }
        } catch (Exception e) {
            System.out.println("Closing connection failed.");
        }
    }

    public String deleteBook(Long id) {
        try {
            Connection conn = DriverManager.getConnection(url, name, password);

            String deleteSql = "delete from Books where age = 99;";

            conn.endRequest();
        } catch (Exception e) {

        }
        return "Record deleted";
    }

    public String updateBook(Long id) {
        try {
            Connection conn = DriverManager.getConnection(url, name, password);

            String updateSql = "update Books set age = 99 where customer_id = 1;";

            conn.endRequest();
        } catch (Exception e) {

        }
        return "Record updates";
    }

    public String getBook(Long id) {
        try {
            Connection conn = DriverManager.getConnection(url, name, password);

            String getSql = "select * from Books where age = 1;";

            conn.endRequest();
        } catch (Exception e) {

        }
        return "Record obtained";
    }
}
