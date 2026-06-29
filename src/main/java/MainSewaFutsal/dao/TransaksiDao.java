package MainSewaFutsal.dao;

import MainSewaFutsal.Penyewa;
import MainSewaFutsal.Lapangan;
import MainSewaFutsal.database.Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransaksiDao {

    private Connection conn;

    public TransaksiDao() {
        conn = Koneksi.getKoneksi();
    }

    public void simpan(
            Penyewa penyewa,
            Lapangan lapangan,
            int durasi,
            String metode,
            double totalBayar) {

        try {

            String sql = "INSERT INTO transaksi (penyewa_id, lapangan_id, durasi, metode_pembayaran, total_bayar) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, penyewa.getId());
            ps.setInt(2, lapangan.getId());
            ps.setInt(3, durasi);
            ps.setString(4, metode);
            ps.setDouble(5, totalBayar);

            ps.executeUpdate();

            System.out.println("Data Transaksi berhasil disimpan.");

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}