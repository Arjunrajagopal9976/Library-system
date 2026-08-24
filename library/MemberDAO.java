package library;

import java.sql.*;

public class MemberDAO {

    public void addMember(String name,
                          String phone,
                          String email) {

        String sql =
                "INSERT INTO members(name, phone, email) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);

            ps.executeUpdate();

            System.out.println("Member added successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayMembers() {

        String sql = "SELECT * FROM members";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== MEMBERS ==========");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("member_id") +
                        " | Name: " + rs.getString("name") +
                        " | Phone: " + rs.getString("phone") +
                        " | Email: " + rs.getString("email")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
