package library;

import java.sql.*;

public class BookDAO {

    // CREATE
    public void addBook(String title, String author,
                         String category, int quantity) {

        String sql =
                "INSERT INTO books " +
                "(title, author, category, quantity, available_quantity) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, quantity);
            ps.setInt(5, quantity);

            ps.executeUpdate();

            System.out.println("Book added successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public void displayBooks() {

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== BOOKS ==========");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("book_id") +
                        " | Title: " + rs.getString("title") +
                        " | Author: " + rs.getString("author") +
                        " | Category: " + rs.getString("category") +
                        " | Total: " + rs.getInt("quantity") +
                        " | Available: " +
                        rs.getInt("available_quantity")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SEARCH
    public void searchBook(String keyword) {

        String sql =
                "SELECT * FROM books " +
                "WHERE title LIKE ? OR author LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== SEARCH RESULTS ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "ID: " + rs.getInt("book_id") +
                        " | Title: " + rs.getString("title") +
                        " | Author: " + rs.getString("author") +
                        " | Category: " + rs.getString("category") +
                        " | Available: " +
                        rs.getInt("available_quantity")
                );
            }

            if (!found) {
                System.out.println("No books found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateBook(int bookId, String title,
                           String author, String category,
                           int quantity) {

        String sql =
                "UPDATE books SET title=?, author=?, " +
                "category=?, quantity=?, " +
                "available_quantity=? WHERE book_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, quantity);
            ps.setInt(5, quantity);
            ps.setInt(6, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book updated successfully.");
            else
                System.out.println("Book not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteBook(int bookId) {

        String sql =
                "DELETE FROM books WHERE book_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book deleted successfully.");
            else
                System.out.println("Book not found.");

        } catch (SQLException e) {
            System.out.println(
                    "Cannot delete book if it has issue records.");
        }
    }
}
