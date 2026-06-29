package MainSewaFutsal;

import MainSewaFutsal.database.Koneksi;
import MainSewaFutsal.dao.LapanganDao;
import MainSewaFutsal.dao.PenyewaDao;
import MainSewaFutsal.dao.TransaksiDao;

import java.sql.Connection;

public class MainSewaFutsal {

    public static void main(String[] args) {

        // ==========================
        // KONEKSI DATABASE
        // ==========================
        Connection conn = Koneksi.getKoneksi();

        if (conn != null) {
            System.out.println("Database berhasil terhubung.\n");
        } else {
            System.out.println("Database gagal terhubung.");
            return;
        }

        // ==========================
        // DAO
        // ==========================
        PenyewaDao penyewaDao = new PenyewaDao();
        LapanganDao lapanganDao = new LapanganDao();
        TransaksiDao transaksiDao = new TransaksiDao();

        // ==========================
        // DATA TRANSAKSI 1
        // ==========================

        Lapangan lap1 = new LapanganPremium();
        lap1.setNamaLapangan("Lapangan A");
        lap1.setHargaPerJam(150000);
        lap1.setTersedia(true);

        Penyewa p1 = new Penyewa("Budi", "0812xxxx");

        // Simpan ke Database
        lapanganDao.simpan(lap1);
        penyewaDao.simpan(p1);

        Pembayaran bayar1 = new Pembayaran("QRIS");
        Petugas petugas1 = new Petugas("Rian");
        Jadwal jadwal1 = new Jadwal("28 Juni 2026", "19.00", "21.00");

        TransaksiSewa trans1 = new TransaksiSewa(
                p1,
                lap1,
                2,
                bayar1,
                petugas1,
                jadwal1
        );

        trans1.prosesTransaksi();
        trans1.cetakStruk();

        transaksiDao.simpan(
                p1,
                lap1,
                2,
                bayar1.getMetode(),
                lap1.hitungBiaya(2) - (lap1.hitungBiaya(2) * p1.getDiskon())
        );

        System.out.println();

        // ==========================
        // DATA TRANSAKSI 2
        // ==========================

        Lapangan lap2 = new LapanganStandar();
        lap2.setNamaLapangan("Lapangan B");
        lap2.setHargaPerJam(100000);
        lap2.setTersedia(true);

        PenyewaMember p2 = new PenyewaMember(
                "Andi",
                "0833xxxx",
                "M001"
        );

        // Simpan ke Database
        lapanganDao.simpan(lap2);
        penyewaDao.simpan(p2);

        Pembayaran bayar2 = new Pembayaran("Transfer");
        Petugas petugas2 = new Petugas("Doni");
        Jadwal jadwal2 = new Jadwal("29 Juni 2026", "20.00", "23.00");

        TransaksiSewa trans2 = new TransaksiSewa(
                p2,
                lap2,
                3,
                bayar2,
                petugas2,
                jadwal2
        );

        trans2.prosesTransaksi();
        trans2.cetakStruk();

        transaksiDao.simpan(
                p2,
                lap2,
                3,
                bayar2.getMetode(),
                lap2.hitungBiaya(3) - (lap2.hitungBiaya(3) * p2.getDiskon())
        );

    }
}