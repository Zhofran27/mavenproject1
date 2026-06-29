/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainSewaFutsal;

/**
 *
 * @author DELL
 */
public abstract class Lapangan {
    private String namaLapangan;
    private double hargaPerJam;
    private boolean tersedia;
    private int id;

    // Encapsulation Getter Setter
    public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}
    public String getNamaLapangan() { return namaLapangan; }
    public void setNamaLapangan(String namaLapangan) { this.namaLapangan = namaLapangan; }
    public double getHargaPerJam() { return hargaPerJam; }
    public void setHargaPerJam(double hargaPerJam) { this.hargaPerJam = hargaPerJam; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    // Abstract Method (Polymorphism & Inheritance dipaksa)
    public abstract double hitungBiaya(int durasiJam);
    public abstract void tampilkanInfo();
}