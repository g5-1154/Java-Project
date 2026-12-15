import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import com.mysql.cj.jdbc.MysqlDataSource;

public class App {
    public static void main(String[] args) {
        MysqlDataSource ds = new MysqlDataSource();
        ds.setUser("root");
        ds.setPassword("Lakshay@pass");

        try {
            ds.setUrl("jdbc:mysql://localhost:3306/");
            try (Connection connection = ds.getConnection();
                 Statement statement = connection.createStatement()) {
                statement.executeUpdate("CREATE DATABASE IF NOT EXISTS empmgmt");
            }

            ds.setUrl("jdbc:mysql://localhost:3306/empmgmt");
            try (Connection connection = ds.getConnection()) {
                System.out.println(connection);
            }
            System.out.println("Connection closed");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}