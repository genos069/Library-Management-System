package org.example.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mysql.cj.protocol.Resultset;
import org.example.entity.Books;

import java.sql.*;

public class BooksRepository {
    String url = "jdbc:mysql://localhost:3306/books";
    String name = "root";
    String password = "root123";


    public String addBooks(Books book) {
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {

                String addSql = """
                        insert into Books (title,author,count,price) values(?,?,?,?)
                        """;

                PreparedStatement statement = conn.prepareStatement(addSql);
                statement.setString(1, book.getTitle());
                statement.setString(2, book.getAuthor());
                statement.setObject(3, book.getCount());
                statement.setObject(4, book.getPrice());
                int result = statement.executeUpdate();

                if (result == 1) {
                    return ("Book added successfully");
                } else {
                    return ("Book addition Failed");
                }

            } catch (SQLException e) {
                return ("Adding New Book failed.");
            }
        } catch (Exception e) {
            return ("Establishing connection failed.");
        }
    }  // done

    public String deleteBook(Integer id) {
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {
                String dltSql = """
                        delete from Books where id = ?
                        """;

                PreparedStatement statement = conn.prepareStatement(dltSql);

                statement.setInt(1, id);

                int rowsAffacted = statement.executeUpdate();


                if (rowsAffacted == 1) {
                    return ("Book deleted successfully");
                } else {
                    return ("Book deletion Failed");
                }

            } catch (SQLException e) {
                return ("Deletion Book failed.");
            }
        } catch (Exception e) {
            return ("Establishing connection failed.");
        }
    } // done

    public String updateBook(Integer id, Books book) {
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {
                String updateSql = """
                        update Books 
                            set title = COALESCE(?,title) ,
                            author = COALESCE(?,author) , 
                            count = COALESCE(?,count) , 
                            price = COALESCE(?,price) 
                        where id = ?
                        """;

                PreparedStatement statement = conn.prepareStatement(updateSql);

                statement.setString(1, book.getTitle());
                statement.setString(2, book.getAuthor());
                statement.setObject(3, book.getCount());
                statement.setObject(4, book.getPrice());
                statement.setObject(5, id);

                int rowsAffacted = statement.executeUpdate();


                if (rowsAffacted == 1) {
                    return ("Book updated successfully");
                } else {
                    return ("Book updatation Failed");
                }

            } catch (SQLException e) {
                return ("Updatation of Existing Book failed.");
            }
        } catch (Exception e) {
            return ("Establishing connection failed.");
        }
    } // done

    public String getBook(Integer id) {
        String data = "";
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {
                String getSql = """
                        select author,title,count,price from Books where id = ?
                        """;

                PreparedStatement statement = conn.prepareStatement(getSql);

                statement.setInt(1, id);
                ResultSet resultSet = statement.executeQuery();
                resultSet.next();
                if (!resultSet.next()) {
                    return null;
                }
                Integer price = resultSet.getInt("price");
                String title = resultSet.getString("title");
                String author = resultSet.getString("author");
                Integer count = resultSet.getInt("count");
                data = "Price: " + price +
                        ", Title: " + title +
                        ", Author: " + author +
                        ", Count: " + count;

                return (data);

            } catch (SQLException e) {
                return ("Didn't get book data.");
            }
        } catch (Exception e) {
            return ("Establishing connection failed.");
        }
    } //done
}
