package MainSewaFutsal.dao;

import MainSewaFutsal.Penyewa;
import MainSewaFutsal.database.Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class PenyewaDao {

    private Connection conn;

    public PenyewaDao() {
        conn = Koneksi.getKoneksi();
    }

    public void simpan(Penyewa p) {

        try {

            String sql = "INSERT INTO penyewa(nama, no_telp) VALUES (?, ?)";

            PreparedStatement ps =
            conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoTelp());

            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()){
            p.setId(rs.getInt(1));
            }

            System.out.println("Data Penyewa Berhasil Disimpan.");

        } catch (Exception e) {

            System.out.println("Gagal menyimpan data!");
            e.printStackTrace();

        }

    }

}