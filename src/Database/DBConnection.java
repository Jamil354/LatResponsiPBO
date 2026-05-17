/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database;

/**
 *
 * @author LENOVO
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection connection;

    public static Connection getConnection() {

        try {

            String url =
                    "jdbc:mysql://localhost/recruit_db";

            String user = "root";

            String pass = "";

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection =
                    DriverManager.getConnection(
                            url,
                            user,
                            pass
                    );

            System.out.println("Koneksi berhasil");

        } catch (Exception e) {

            System.out.println(
                    "Koneksi gagal : "
                    + e.getMessage()
            );
        }

        return connection;

    }

}
