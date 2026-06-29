/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainSewaFutsal;

/**
 *
 * @author DELL
 */
public class PenyewaMember extends Penyewa {
    private String idMember;

    public PenyewaMember(String nama, String noTelp, String idMember) {
        super(nama, noTelp);
        this.idMember = idMember;
    }

    @Override
    public double getDiskon() {
        return 0.1; // 10% diskon
    }
}
