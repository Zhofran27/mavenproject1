package MainSewaFutsal;

public class Pembayaran {

    private String metode;

    public Pembayaran(String metode) {
        this.metode = metode;
    }

    public String getMetode() {
        return metode;
    }

    public void tampilkanPembayaran() {
        System.out.println("Metode Bayar : " + metode);
    }
}