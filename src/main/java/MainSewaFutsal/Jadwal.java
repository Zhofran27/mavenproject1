package MainSewaFutsal;

public class Jadwal {

    private String tanggal;
    private String jamMulai;
    private String jamSelesai;

    public Jadwal(String tanggal, String jamMulai, String jamSelesai) {
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public void tampilkanJadwal() {
        System.out.println("Tanggal      : " + tanggal);
        System.out.println("Jam          : " + jamMulai + " - " + jamSelesai);
    }
}