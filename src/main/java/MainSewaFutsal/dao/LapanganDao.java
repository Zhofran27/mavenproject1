package MainSewaFutsal.dao;

import MainSewaFutsal.Lapangan;
import MainSewaFutsal.LapanganStandar;
import MainSewaFutsal.database.Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class LapanganDao {

    private Connection conn;

    public LapanganDao() {
        conn = Koneksi.getKoneksi();
    }

    public void simpan(Lapangan lapangan) {

        try {

            String sql = "INSERT INTO lapangan(nama_lapangan, harga_per_jam, tersedia) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, lapangan.getNamaLapangan());
            ps.setDouble(2, lapangan.getHargaPerJam());
            ps.setBoolean(3, lapangan.isTersedia());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                lapangan.setId(rs.getInt(1));
            }

            System.out.println("Data Lapangan berhasil disimpan.");
            System.out.println("ID Lapangan : " + lapangan.getId());

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
    // Tambahin di bawah method simpan()

public java.util.List<Lapangan> getAll() {
    java.util.List<Lapangan> list = new java.util.ArrayList<>();
    try {
        String sql = "SELECT * FROM lapangan";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        
        while (rs.next()) {
            Lapangan l;
            // Asumsi ada kolom tipe di DB, atau beda tabel
            // Ini contoh sederhana:
            l = new LapanganStandar(); // atau cek tipe
            
            l.setId(rs.getInt("id"));
            l.setNamaLapangan(rs.getString("nama_lapangan"));
            l.setHargaPerJam(rs.getDouble("harga_per_jam"));
            l.setTersedia(rs.getBoolean("tersedia"));
            
            list.add(l);
        }
        rs.close();
        st.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

}