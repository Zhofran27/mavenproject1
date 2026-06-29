/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainSewaFutsal;

/**
 *
 * @author DELL
 */
public class Penyewa {
    private String nama;
    private String noTelp;
    private int id;

    public Penyewa(String nama, String noTelp) {
        this.nama = nama;
        this.noTelp = noTelp;
    }
    // Getter dan Setter (Encapsulation)
    public int getId() {
    return id;
}
    public void setId(int id) {
    this.id = id;
}
    public String getNama() { return nama; }
    public double getDiskon() { return 0; } // default no diskon
    
    public String getNoTelp() {
    return noTelp;
}
}