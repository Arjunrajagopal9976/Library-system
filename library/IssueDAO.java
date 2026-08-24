package library;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueDAO {

    private static final double FINE_PER_DAY = 5.0;

    // ISSUE BOOK
    public void issueBook(int bookId, int memberId) {

        String checkBook =
                "SELECT available_quantity FROM books " +
                "WHERE book_id=? FOR UPDATE";

        String insertIssue =
                "INSERT INTO book_issues " +
                "(book_id, member_id, issue_date, due_date, status) " +
                "VALUES (?, ?, ?, ?, 'ISSUED')";

        String updateBook =
                "UPDATE books SET available_quantity = " +
                "available_quantity - 1 WHERE book_id=?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Lock and check book
                PreparedStatement ps1 =
                        con.prepareStatement(checkBook);

                ps1.setInt(1, bookId);

                ResultSet rs = ps1.executeQuery();

                if (!rs.next()) {

                    System.out.println("Book not found.");
                    con.rollback();
                    return;
                }

                int available =
                        rs.getInt("available_quantity");

                if (available <= 0) {

                    System.out.println(
                            "Book is not available.");

                    con.rollback();
                    return;
                }

                // Issue for 14 days
                LocalDate issueDate = LocalDate.now();
                LocalDate dueDate =
                        issueDate.plusDays(14);

                PreparedStatement ps2 =
                        con.prepareStatement(insertIssue);

                ps2.setInt(1, bookId);
                ps2.setInt(2, memberId);
                ps2.setDate(
                        3,
                        Date.valueOf(issueDate)
                );
                ps2.setDate(
                        4,
                        Date.valueOf(dueDate)
                );

                ps2.executeUpdate();

                // Reduce available quantity
                PreparedStatement ps3 =
                        con.prepareStatement(updateBook);

                ps3.setInt(1, bookId);
                ps3.executeUpdate();

                con.commit();

                System.out.println(
                        "\nBook issued successfully.");

                System.out.println(
                        "Issue Date: " + issueDate);

                System.out.println(
                        "Due Date: " + dueDate);

            } catch (SQLException e) {

                con.rollback();

                System.out.println(
                        "Issue failed. Transaction rolled back.");

                e.printStackTrace();

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // RETURN BOOK + FINE CALCULATION
    public void returnBook(int issueId) {

        String findIssue =
                "SELECT book_id, issue_date, due_date " +
                "FROM book_issues " +
                "WHERE issue_id=? AND status='ISSUED'";

        String updateIssue =
                "UPDATE book_issues SET " +
                "return_date=?, fine=?, status='RETURNED' " +
                "WHERE issue_id=?";

        String updateBook =
                "UPDATE books SET " +
                "available_quantity = available_quantity + 1 " +
                "WHERE book_id=?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                PreparedStatement ps1 =
                        con.prepareStatement(findIssue);

                ps1.setInt(1, issueId);

                ResultSet rs = ps1.executeQuery();

                if (!rs.next()) {

                    System.out.println(
                            "Active issue not found.");

                    con.rollback();
                    return;
                }

                int bookId =
                        rs.getInt("book_id");

                LocalDate dueDate =
                        rs.getDate("due_date")
                          .toLocalDate();

                LocalDate returnDate =
                        LocalDate.now();

                long lateDays =
                        ChronoUnit.DAYS.between(
                                dueDate,
                                returnDate
                        );

                if (lateDays < 0) {
                    lateDays = 0;
                }

                double fine =
                        lateDays * FINE_PER_DAY;

                // Update issue
                PreparedStatement ps2 =
                        con.prepareStatement(updateIssue);

                ps2.setDate(
                        1,
                        Date.valueOf(returnDate)
                );

                ps2.setDouble(2, fine);
                ps2.setInt(3, issueId);

                ps2.executeUpdate();

                // Increase available quantity
                PreparedStatement ps3 =
                        con.prepareStatement(updateBook);

                ps3.setInt(1, bookId);

                ps3.executeUpdate();

                con.commit();

                System.out.println(
                        "\n========== RETURN DETAILS ==========");

                System.out.println(
                        "Return Date: " + returnDate);

                System.out.println(
                        "Late Days: " + lateDays);

                System.out.println(
                        "Fine: ₹" + fine);

                System.out.println(
                        "Book returned successfully.");

            } catch (SQLException e) {

                con.rollback();

                System.out.println(
                        "Return failed. Transaction rolled back.");

                e.printStackTrace();

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // JOIN - VIEW ISSUE DETAILS
    public void displayIssueDetails() {

        String sql =
                "SELECT bi.issue_id, " +
                "b.title, " +
                "m.name, " +
                "bi.issue_date, " +
                "bi.due_date, " +
                "bi.return_date, " +
                "bi.fine, " +
                "bi.status " +
                "FROM book_issues bi " +
                "JOIN books b ON bi.book_id=b.book_id " +
                "JOIN members m ON bi.member_id=m.member_id " +
                "ORDER BY bi.issue_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println(
                    "\n========== ISSUE DETAILS ==========");

            while (rs.next()) {

                System.out.println(
                        "Issue ID: " +
                        rs.getInt("issue_id"));

                System.out.println(
                        "Book: " +
                        rs.getString("title"));

                System.out.println(
                        "Member: " +
                        rs.getString("name"));

                System.out.println(
                        "Issue Date: " +
                        rs.getDate("issue_date"));

                System.out.println(
                        "Due Date: " +
                        rs.getDate("due_date"));

                System.out.println(
                        "Return Date: " +
                        rs.getDate("return_date"));

                System.out.println(
                        "Fine: ₹" +
                        rs.getDouble("fine"));

                System.out.println(
                        "Status: " +
                        rs.getString("status"));

                System.out.println("-----------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
