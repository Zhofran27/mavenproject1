package MainSewaFutsal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class LapanganPremium extends Lapangan {
    private double biayaPerlengkapan = 20000; // sewa sepatu/rompi

    @Override
    public double hitungBiaya(int durasiJam) {
        return (this.getHargaPerJam() * durasiJam) + (biayaPerlengkapan * durasiJam);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Lapangan Premium: " + this.getNamaLapangan() + " | Harga/Jam: " + this.getHargaPerJam() + " + Perlengkapan");
    }
}
