package MainSewaFutsal.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {

    private static Connection koneksi;

    public static Connection getKoneksi() {

        try {

            if(koneksi == null){

                Class.forName("com.mysql.cj.jdbc.Driver");

                koneksi = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/db_futsal",
                        "root",
                        ""
                );

                System.out.println("Koneksi Berhasil");
            }

        } catch (Exception e){

            System.out.println(e.getMessage());

        }

        return koneksi;

    }

}