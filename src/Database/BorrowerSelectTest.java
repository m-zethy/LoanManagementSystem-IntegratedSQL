package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BorrowerSelectTest {

    public static void main(String[] args) {

        String sql = """
            SELECT borrowerID, borrowerName,
                   borrowerPhoneNo, borrowerStatus
            FROM borrowers
            """;

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql);
            ResultSet result = pstmt.executeQuery()
        ) {

            while (result.next()) {

                int id = result.getInt("borrowerID");

                String name = result.getString("borrowerName");

                String phone = result.getString("borrowerPhoneNo");

                String status = result.getString("borrowerStatus");

                System.out.println("-------------------------");
                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Phone: " + phone);
                System.out.println("Status: " + status);
            }

        } catch (SQLException e) {

            System.out.println("Failed to retrieve borrowers.");
            e.printStackTrace();
        }
    }
}
