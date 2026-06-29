/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainSewaFutsal;

/**
 *
 * @author DELL
 */
public class LapanganStandar extends Lapangan {
    
    // Constructor (opsional, biar gampang bikin objek)
    public LapanganStandar() {
        // Kosong, atau bisa set default
    }
    
    public LapanganStandar(String namaLapangan, double hargaPerJam, boolean tersedia) {
        super.setNamaLapangan(namaLapangan);
        super.setHargaPerJam(hargaPerJam);
        super.setTersedia(tersedia);
    }
    @Override
    public double hitungBiaya(int durasiJam) {
        return this.getHargaPerJam() * durasiJam;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("=== LAPANGAN STANDAR ===");
        System.out.println("Nama Lapangan : " + this.getNamaLapangan());
        System.out.println("Harga per Jam : Rp " + this.getHargaPerJam());
        System.out.println("Status        : " + (this.isTersedia() ? "Tersedia" : "Sedang Disewa"));
        System.out.println("==========================");
    }
}
