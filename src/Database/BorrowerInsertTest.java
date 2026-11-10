
package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BorrowerInsertTest {

    public static void main(String[] args) {

        String sql = """
            DELETE FROM payments
            WHERE paymentID = ?         
            """;

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)
        ) {

            pstmt.setInt(1, 10);
            int rowsAffected = pstmt.executeUpdate();

            System.out.println(
                "Affected Rows: " + rowsAffected
            );

        } catch (SQLException e) {

            System.out.println("Failed to update borrower.");
            e.printStackTrace();
        }
    }
}
