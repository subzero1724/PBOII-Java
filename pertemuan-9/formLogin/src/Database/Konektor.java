package Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Konektor {

    private static Connection con;

    // Method untuk mengambil koneksi dari mana saja
    public static Connection getConnection() {
        if (con == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/db_login",
                        "root",
                        ""
                );

                System.out.println("Koneksi ke database berhasil!");

            } catch (Exception e) {
                System.out.println("Koneksi gagal: " + e.getMessage());
            }
        }
        return con;
    }
}
