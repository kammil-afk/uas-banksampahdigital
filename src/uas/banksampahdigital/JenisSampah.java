package uas.banksampahdigital;

public class JenisSampah {
    String kode;
    String nama;
    int hargaPerKg;
    int poinPerKg;
    double totalBerat;

    JenisSampah(String kode, String nama, int hargaPerKg, int poinPerKg, double totalBerat) {
        this.kode = kode;
        this.nama = nama;
        this.hargaPerKg = hargaPerKg;
        this.poinPerKg = poinPerKg;
        this.totalBerat = totalBerat;
    }

    void tampil() {
        System.out.println(kode + " - " + nama + " | Rp " + hargaPerKg + "/kg | " + poinPerKg + " poin/kg | Terkumpul: " + totalBerat + " kg");
    }
}