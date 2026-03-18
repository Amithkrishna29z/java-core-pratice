import java.sql.Connection;
import java.sql.ConnectionBuilder;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        try {
        String url="jdbc:postgresql://localhost:5432/jdbcdb";
        String username="postgres";
        String password="12345";

        Connection con = DriverManager.getConnection(url, username, password);
        Statement stmt=con.createStatement();

        String sql="INSERT INTO users(name) VALUES('Amith')";
        stmt.executeUpdate(sql);

        System.out.println("Data inserted successfully");

        con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
