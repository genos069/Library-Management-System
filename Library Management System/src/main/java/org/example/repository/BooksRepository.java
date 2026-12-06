package org.example.repository;

import com.mysql.cj.protocol.Resultset;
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
                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }

            } catch (SQLException e) {
                System.out.println("Adding New Book failed.");
            }
        } catch (Exception e) {
            System.out.println("Establishing connection failed.");
        }
    }  // done

    public String deleteBook(Integer id) {
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {
                String dltSql = """
                        delete from Books where id = ?
                        """;

                PreparedStatement statement = conn.prepareStatement(dltSql);

                statement.setInt(1,id);

                int rowsAffacted = statement.executeUpdate();

                if (rowsAffacted == 1) {
                    System.out.println("Book deleted successfully");
                } else {
                    System.out.println("Book deletion Failed");
                }
                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }

            } catch (SQLException e) {
                System.out.println("Deletion Book failed.");
            }
        } catch (Exception e) {
            System.out.println("Establishing connection failed.");
        }
        return "Record deleted";
    } // done

    public String updateBook(Integer id , Books book) {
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

                statement.setString(1,book.getTitle());
                statement.setString(2,book.getAuthor());
                statement.setInt(3,book.getCount());
                statement.setInt(4,book.getPrice());
                statement.setInt(5,id);

                int rowsAffacted = statement.executeUpdate();

                if (rowsAffacted == 1) {
                    System.out.println("Book updated successfully");
                } else {
                    System.out.println("Book updatation Failed");
                }
                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }

            } catch (SQLException e) {
                System.out.println("Updatation of Existing Book failed.");
            }
        } catch (Exception e) {
            System.out.println("Establishing connection failed.");
        }
        return "Record updated";
    } // done

    public String getBook(Integer id) {
        String data = "";
        try (Connection conn = DriverManager.getConnection(url, name, password)) {
            try {
                String getSql = """
                        select author,title,count,price from Books where id = ?
                        """;

                PreparedStatement statement = conn.prepareStatement(getSql);

                statement.setInt(1,id);

                ResultSet resultSet = statement.executeQuery();

                Integer price = resultSet.getInt("price");
                String title = resultSet.getString("title");
                String author = resultSet.getString("author");
                Integer count = resultSet.getInt("count");
                data = price+title+author+count;
                System.out.println(data);


                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }

            } catch (SQLException e) {
                System.out.println("Didn't get book data.");
            }
        } catch (Exception e) {
            System.out.println("Establishing connection failed.");
        }
        return "Record obtained"+ data;
    } //done
}
