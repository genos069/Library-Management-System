package org.example.repository;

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
                Statement statement = conn.createStatement();

                String addSql = """
                        insert into Books (title,author,count,price) values('%s','%s','%d','%d')
                        """.formatted(book.getTitle(), book.getAuthor(), book.getCount(), book.getPrice());

                int result = statement.executeUpdate(addSql);


                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }

                if (result == 1) {
                    return("Book added successfully");
                } else {
                    return("Book addition Failed");
                }

            } catch (SQLException e) {
                return("Adding New Book failed.");
            }
        } catch (Exception e) {
            return("Establishing connection failed.");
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


                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }
                if (rowsAffacted == 1) {
                    return("Book deleted successfully");
                } else {
                    return("Book deletion Failed");
                }

            } catch (SQLException e) {
                return("Deletion Book failed.");
            }
        } catch (Exception e) {
            return("Establishing connection failed.");
        }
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


                try {
                    conn.close();
                }catch (SQLException e){
                    System.out.println("Closing Connection Failed");
                }

                if (rowsAffacted == 1) {
                    return("Book updated successfully");
                } else {
                    return("Book updatation Failed");
                }

            } catch (SQLException e) {
                return("Updatation of Existing Book failed.");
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

                statement.setInt(1,id);
                ResultSet resultSet = statement.executeQuery();
                resultSet.next();

                Integer price = resultSet.getInt("price");
                String title = resultSet.getString("title");
                String author = resultSet.getString("author");
                Integer count = resultSet.getInt("count");
                data = price+title+author+count;

                try {
                    conn.close();
                }catch (SQLException e){
                    return (data);
                }
                return (data);

            } catch (SQLException e) {
                return ("Didn't get book data.");
            }
        } catch (Exception e) {
            return ("Establishing connection failed.");
        }
    } //done
}
