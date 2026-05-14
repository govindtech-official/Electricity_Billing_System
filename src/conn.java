import java.sql.*;

public class conn {

    Connection c;
    Statement s;

    public conn() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            c = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                "HR",
                "hr"
            );

            s = c.createStatement();

            System.out.println("Database Connected");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}