/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author anjali
 */
import java.sql.*;

public class Library {

    public void addBook(Book book) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO books(id,title,author) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());

            ps.executeUpdate();

            System.out.println("Book Added Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("title")
                                + " | "
                                + rs.getString("author"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchBook(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM books WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("title")
                                + " | "
                                + rs.getString("author"));
            } else {

                System.out.println("Book Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeBook(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM books WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Removed");
            } else {
                System.out.println("Book Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
