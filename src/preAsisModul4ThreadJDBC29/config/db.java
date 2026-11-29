package preAsisModul4ThreadJDBC29.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db {
    private static final String URL  = "jdbc:mysql://localhost:3306/asis4_db";
    private static final String USER = "root";
    private static final String PASS = "";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("koneksi gagal");
            try { Class.forName("com.mysql.jdbc.Driver"); } catch (Exception ex) {
                System.out.println("koneksi gagal 2");
            }
        }
    }

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // protected void conn() throws SQLException{
    //     try {
    //         DriverManager.getConnection(URL, USER, PASS);
            
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }
    // }

}
