
package Database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class ConnectionTest {

    public static void main(String[] args) {

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            System.out.println("Connected to MySQL!");

            Statement statement = connection.createStatement();

            ResultSet result = statement.executeQuery(
                    "SELECT DATABASE(), VERSION()"
            );

            if (result.next()) {

                System.out.println(
                        "Database: " + result.getString(1)
                );

                System.out.println(
                        "MySQL Version: " + result.getString(2)
                );
            }

            result.close();
            statement.close();

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
