/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainSewaFutsal;

/**
 *
 * @author DELL
 */
public class TransaksiSewa {

    private Penyewa penyewa;
    private Lapangan lapangan;
    private int durasi;
    private double totalBayar;
    private Pembayaran pembayaran;
    private Petugas petugas;   // TAMBAH
    private Jadwal jadwal;

    public TransaksiSewa(Penyewa penyewa,
                         Lapangan lapangan,
                         int durasi,
                         Pembayaran pembayaran,
                         Petugas petugas,
                         Jadwal jadwal) {

        this.penyewa = penyewa;
        this.lapangan = lapangan;
        this.durasi = durasi;
        this.pembayaran = pembayaran;
        this.petugas = petugas;
        this.jadwal = jadwal;
    }

    public void prosesTransaksi() {
        double biaya = lapangan.hitungBiaya(durasi); // POLYMORPHISM: dia panggil versi Standar atau Premium otomatis
        double diskon = penyewa.getDiskon(); // POLYMORPHISM: kalo member dapet 10%, kalo bukan 0
        this.totalBayar = biaya - (biaya * diskon);
        lapangan.setTersedia(false); // ubah status
    }

    public void cetakStruk() {
        System.out.println("=== STRUK SEWA FUTSAL ===");
        System.out.println("Penyewa: " + penyewa.getNama());
        System.out.println("Lapangan: " + lapangan.getNamaLapangan());
        System.out.println("Durasi: " + durasi + " jam");
        System.out.println("Metode Bayar : " + pembayaran.getMetode());
        System.out.println("Total Bayar: Rp " + totalBayar);
        System.out.println("Petugas      : " + petugas.getNama());
        jadwal.tampilkanJadwal();
    }
}
