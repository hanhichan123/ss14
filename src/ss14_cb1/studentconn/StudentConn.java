package ss14_cb1.studentconn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StudentConn {
    private static final String DRIVER =  "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/ss14_cb1";
    private static final String USER = "root";
    private static final String PASS = "nhokuccu123";

    public static Connection getConnection() {
        Connection conn = null;
            try {
                Class.forName(DRIVER);
                conn = DriverManager.getConnection(URL, USER, PASS);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return conn;
    }
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw  new RuntimeException(e);
            }
        }
    }
}
