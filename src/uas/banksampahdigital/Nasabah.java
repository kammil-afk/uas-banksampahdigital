package uas.banksampahdigital;

public class Nasabah {
    int noRek;
    String nama;
    String blok;
    int saldo;
    int poin;

    Nasabah(int noRek, String nama, String blok, int saldo, int poin) {
        this.noRek = noRek;
        this.nama = nama;
        this.blok = blok;
        this.saldo = saldo;
        this.poin = poin;
    }

    void info() {
        System.out.println(noRek + " | " + nama + " | " + blok + " | Saldo Rp " + saldo + " | Poin: " + poin);
    }
}