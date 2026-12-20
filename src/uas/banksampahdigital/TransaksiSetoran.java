package uas.banksampahdigital;

public class TransaksiSetoran {
    String idTrx;
    int noRek;
    String namaNasabah;
    String kodeSampah;
    double berat;
    int rupiah;
    int poin;

    TransaksiSetoran(String idTrx, int noRek, String namaNasabah,
                     String kodeSampah, double berat, int rupiah, int poin) {
        this.idTrx = idTrx;
        this.noRek = noRek;
        this.namaNasabah = namaNasabah;
        this.kodeSampah = kodeSampah;
        this.berat = berat;
        this.rupiah = rupiah;
        this.poin = poin;
    }

    void tampil() {
        System.out.println(idTrx + " | Rek " + noRek + " (" + namaNasabah + ") | " + kodeSampah + " " + berat + " kg | Rp " + rupiah + " | " + poin + " poin");
    }
}