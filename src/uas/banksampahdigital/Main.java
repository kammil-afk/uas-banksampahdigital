package uas.banksampahdigital;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static JenisSampahLinkedList listSampah = new JenisSampahLinkedList();
    static NasabahBST bstNasabah = new NasabahBST();
    static PetugasCircularList cllPetugas = new PetugasCircularList();
    static AntreanQueue antrean = new AntreanQueue(5);
    static UndoStack undo = new UndoStack(5);
    static GrafRute graf;
    static int noTrx = 1;

    public static void main(String[] args) {
        loadDataAwal();

        int menu = -1;
        while (menu != 0) {
            System.out.println();
            System.out.println("=== BANK SAMPAH DIGITAL ===");
            System.out.println("1. Data Jenis Sampah");
            System.out.println("2. Data Nasabah");
            System.out.println("3. Antrean Setoran");
            System.out.println("4. Undo Transaksi");
            System.out.println("5. Rekap Total Sampah");
            System.out.println("6. Rotasi Petugas");
            System.out.println("7. Rute Angkut ke TPA");
            System.out.println("0. Keluar");
            menu = inputAngka("Pilih: ");

            switch (menu) {
                case 1:
                    menuSampah();
                    break;
                case 2:
                    menuNasabah();
                    break;
                case 3:
                    menuAntrean();
                    break;
                case 4:
                    menuUndo();
                    break;
                case 5:
                    menuRekap();
                    break;
                case 6:
                    menuPetugas();
                    break;
                case 7:
                    menuRute();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Menu tidak ada.");
            }
        }
    }

    static void loadDataAwal() {
        listSampah.insertBelakang(new JenisSampah("S01", "Plastik PET", 3500, 10, 12.5));
        listSampah.insertBelakang(new JenisSampah("S02", "Kardus Bekas", 2000, 6, 18.0));
        listSampah.insertBelakang(new JenisSampah("S03", "Kaleng Aluminium", 12000, 25, 4.5));
        listSampah.insertBelakang(new JenisSampah("S04", "Kertas HVS", 2500, 8, 9.0));
        listSampah.insertBelakang(new JenisSampah("S05", "Botol Kaca", 1000, 4, 15.0));
        listSampah.insertBelakang(new JenisSampah("S06", "Besi Tua", 5000, 12, 7.0));
        listSampah.insertBelakang(new JenisSampah("S07", "Plastik Kresek", 1500, 5, 6.5));
        listSampah.insertBelakang(new JenisSampah("S08", "Minyak Jelantah", 6000, 15, 3.5));

        // urutan rekening dibuat acak biar BST tidak miring ke kanan
        bstNasabah.insert(new Nasabah(1050, "Budi Santoso", "Blok A1", 45000, 90));
        bstNasabah.insert(new Nasabah(1025, "Siti Aminah", "Blok B2", 32000, 64));
        bstNasabah.insert(new Nasabah(1075, "Andi Pratama", "Blok C3", 58000, 116));
        bstNasabah.insert(new Nasabah(1012, "Dewi Lestari", "Blok A4", 21000, 42));
        bstNasabah.insert(new Nasabah(1038, "Rizky Hidayat", "Blok B5", 67000, 134));
        bstNasabah.insert(new Nasabah(1062, "Nurul Fadilah", "Blok C1", 49000, 98));
        bstNasabah.insert(new Nasabah(1088, "Hendra Wijaya", "Blok D2", 36000, 72));
        bstNasabah.insert(new Nasabah(1005, "Fitriani Putri", "Blok A2", 15000, 30));
        bstNasabah.insert(new Nasabah(1018, "Agus Salim", "Blok B1", 53000, 106));
        bstNasabah.insert(new Nasabah(1031, "Ratna Sari", "Blok C4", 28000, 56));
        bstNasabah.insert(new Nasabah(1044, "Dedi Kurniawan", "Blok D1", 41000, 82));
        bstNasabah.insert(new Nasabah(1056, "Maya Puspita", "Blok A3", 62000, 124));
        bstNasabah.insert(new Nasabah(1069, "Fajar Nugroho", "Blok B4", 39000, 78));
        bstNasabah.insert(new Nasabah(1081, "Laila Rahma", "Blok C2", 74000, 148));
        bstNasabah.insert(new Nasabah(1095, "Eko Saputra", "Blok D3", 26000, 52));
        bstNasabah.insert(new Nasabah(1008, "Intan Permata", "Blok A5", 33000, 66));
        bstNasabah.insert(new Nasabah(1029, "Bagus Setiawan", "Blok B3", 47000, 94));
        bstNasabah.insert(new Nasabah(1047, "Wulan Dari", "Blok C5", 55000, 110));
        bstNasabah.insert(new Nasabah(1072, "Taufik Ismail", "Blok D4", 42000, 84));
        bstNasabah.insert(new Nasabah(1090, "Rina Marlina", "Blok D5", 31000, 62));

        cllPetugas.insert(new Petugas("P01", "Slamet Riyadi", "T01"));
        cllPetugas.insert(new Petugas("P02", "Bambang Irawan", "T02"));
        cllPetugas.insert(new Petugas("P03", "Yusuf Mansur", "T03"));
        cllPetugas.insert(new Petugas("P04", "Arif Budiman", "T04"));

        String[] tempat = {
            "Bank Sampah Pusat",
            "TPS Melati",
            "TPS Kenanga",
            "TPS Dahlia",
            "TPS Mawar",
            "TPS Cendana",
            "TPS Flamboyan",
            "Simpang Teratai",
            "TPA Sejahtera"
        };
        graf = new GrafRute(tempat);
        graf.tambahJalan(0, 1, 3);
        graf.tambahJalan(0, 2, 5);
        graf.tambahJalan(0, 3, 2);
        graf.tambahJalan(1, 2, 2);
        graf.tambahJalan(1, 4, 6);
        graf.tambahJalan(2, 4, 3);
        graf.tambahJalan(2, 5, 4);
        graf.tambahJalan(3, 5, 5);
        graf.tambahJalan(3, 6, 4);
        graf.tambahJalan(4, 7, 4);
        graf.tambahJalan(5, 7, 2);
        graf.tambahJalan(5, 6, 3);
        graf.tambahJalan(6, 8, 7);
        graf.tambahJalan(7, 8, 3);

        System.out.println("Data awal siap: 20 nasabah, 8 jenis sampah, 4 petugas, 9 lokasi.");
    }

    static void menuSampah() {
        System.out.println();
        System.out.println("--- Jenis Sampah ---");
        System.out.println("1. Tambah Depan");
        System.out.println("2. Tambah Belakang");
        System.out.println("3. Hapus");
        System.out.println("4. Cari");
        System.out.println("5. Lihat Semua");
        int pilih = inputAngka("Pilih: ");

        if (pilih == 1 || pilih == 2) {
            System.out.print("Kode: ");
            String kode = sc.nextLine().trim();
            System.out.print("Nama: ");
            String nama = sc.nextLine().trim();
            int harga = inputAngka("Harga/kg: ");
            int poin = inputAngka("Poin/kg: ");
            JenisSampah js = new JenisSampah(kode, nama, harga, poin, 0);
            boolean ok;
            if (pilih == 1) {
                ok = listSampah.insertDepan(js);
            } else {
                ok = listSampah.insertBelakang(js);
            }
            if (ok) {
                System.out.println("Data ditambah.");
            } else {
                System.out.println("Kode sudah dipakai.");
            }
        } else if (pilih == 3) {
            System.out.print("Kode yang dihapus: ");
            String kode = sc.nextLine().trim();
            if (listSampah.hapus(kode)) {
                System.out.println("Berhasil dihapus.");
            } else {
                System.out.println("Kode tidak ketemu.");
            }
        } else if (pilih == 4) {
            System.out.print("Kode yang dicari: ");
            String kode = sc.nextLine().trim();
            JenisSampah ketemu = listSampah.cari(kode);
            if (ketemu != null) {
                ketemu.tampil();
            } else {
                System.out.println("Kode tidak ketemu.");
            }
        } else if (pilih == 5) {
            listSampah.tampil();
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    static void menuNasabah() {
        System.out.println();
        System.out.println("--- Data Nasabah ---");
        System.out.println("1. Tambah Nasabah");
        System.out.println("2. Cari Rekening");
        System.out.println("3. Tampil Inorder");
        System.out.println("4. Tampil Preorder");
        System.out.println("5. Tampil Postorder");
        System.out.println("6. Rekening Min dan Max");
        System.out.println("7. Hapus Nasabah");
        int pilih = inputAngka("Pilih: ");

        if (pilih == 1) {
            int rek = inputAngka("No. Rekening: ");
            System.out.print("Nama: ");
            String nama = sc.nextLine().trim();
            System.out.print("Blok: ");
            String blok = sc.nextLine().trim();
            int saldo = inputAngka("Saldo awal: ");
            int poin = inputAngka("Poin awal: ");
            if (bstNasabah.insert(new Nasabah(rek, nama, blok, saldo, poin))) {
                System.out.println("Nasabah ditambah.");
            } else {
                System.out.println("No. Rekening sudah terdaftar.");
            }
        } else if (pilih == 2) {
            int rek = inputAngka("No. Rekening: ");
            Nasabah n = bstNasabah.search(rek);
            if (n != null) {
                n.info();
            } else {
                System.out.println("Rekening tidak ketemu.");
            }
        } else if (pilih == 3) {
            bstNasabah.inorder();
        } else if (pilih == 4) {
            bstNasabah.preorder();
        } else if (pilih == 5) {
            bstNasabah.postorder();
        } else if (pilih == 6) {
            Nasabah kecil = bstNasabah.min();
            Nasabah besar = bstNasabah.max();
            if (kecil == null) {
                System.out.println("Data nasabah kosong.");
            } else {
                System.out.print("Min: ");
                kecil.info();
                System.out.print("Max: ");
                besar.info();
            }
        } else if (pilih == 7) {
            int rek = inputAngka("No. Rekening yang dihapus: ");
            if (bstNasabah.hapus(rek)) {
                System.out.println("Nasabah dihapus.");
            } else {
                System.out.println("Rekening tidak ketemu.");
            }
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    static void menuAntrean() {
        System.out.println();
        System.out.println("--- Antrean Setoran ---");
        System.out.println("1. Tambah Antrean");
        System.out.println("2. Proses Antrean Terdepan");
        System.out.println("3. Lihat Antrean");
        System.out.println("4. Kosongkan Antrean");
        int pilih = inputAngka("Pilih: ");

        if (pilih == 1) {
            if (antrean.isFull()) {
                System.out.println("Antrean penuh (maks 5). Proses dulu yang di depan.");
                return;
            }
            int rek = inputAngka("No. Rekening: ");
            Nasabah n = bstNasabah.search(rek);
            if (n == null) {
                System.out.println("Rekening tidak ketemu.");
                return;
            }
            listSampah.tampil();
            System.out.print("Kode sampah: ");
            String kode = sc.nextLine().trim();
            JenisSampah js = listSampah.cari(kode);
            if (js == null) {
                System.out.println("Jenis sampah tidak ketemu.");
                return;
            }
            double berat = inputDesimal("Berat (kg): ");
            if (berat <= 0) {
                System.out.println("Berat harus lebih dari 0.");
                return;
            }
            String id = "TRX" + noTrx;
            noTrx++;
            int rupiah = (int) Math.round(berat * js.hargaPerKg);
            int poin = (int) Math.round(berat * js.poinPerKg);
            TransaksiSetoran trx = new TransaksiSetoran(id, n.noRek, n.nama, js.kode, berat, rupiah, poin);
            antrean.enqueue(trx);
            System.out.print("Masuk antrean -> ");
            trx.tampil();
        } else if (pilih == 2) {
            TransaksiSetoran trx = antrean.dequeue();
            if (trx == null) {
                System.out.println("Antrean masih kosong.");
                return;
            }
            Nasabah n = bstNasabah.search(trx.noRek);
            JenisSampah js = listSampah.cari(trx.kodeSampah);
            if (n == null || js == null) {
                System.out.println("Gagal proses, data nasabah atau sampah sudah tidak ada.");
                return;
            }
            n.saldo = n.saldo + trx.rupiah;
            n.poin = n.poin + trx.poin;
            js.totalBerat = Math.round((js.totalBerat + trx.berat) * 100.0) / 100.0;
            System.out.print("Diproses -> ");
            trx.tampil();
            System.out.println("Saldo " + n.nama + " sekarang: Rp " + n.saldo + " (Poin " + n.poin + ")");
            if (!undo.push(trx)) {
                System.out.println("Catatan: riwayat undo sudah penuh, transaksi tidak masuk riwayat.");
            }
        } else if (pilih == 3) {
            antrean.print();
        } else if (pilih == 4) {
            antrean.clear();
            System.out.println("Antrean dikosongkan.");
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    static void menuUndo() {
        System.out.println();
        System.out.println("--- Undo Transaksi ---");
        System.out.println("1. Lihat Transaksi Terakhir");
        System.out.println("2. Batalkan Transaksi Terakhir");
        System.out.println("3. Lihat Semua Riwayat");
        System.out.println("4. Kosongkan Riwayat");
        int pilih = inputAngka("Pilih: ");

        if (pilih == 1) {
            TransaksiSetoran atas = undo.peek();
            if (atas == null) {
                System.out.println("Riwayat undo kosong.");
            } else {
                atas.tampil();
            }
        } else if (pilih == 2) {
            TransaksiSetoran trx = undo.pop();
            if (trx == null) {
                System.out.println("Riwayat undo kosong.");
                return;
            }
            Nasabah n = bstNasabah.search(trx.noRek);
            JenisSampah js = listSampah.cari(trx.kodeSampah);
            if (n != null) {
                n.saldo = n.saldo - trx.rupiah;
                n.poin = n.poin - trx.poin;
            }
            if (js != null) {
                js.totalBerat = Math.round((js.totalBerat - trx.berat) * 100.0) / 100.0;
            }
            System.out.print("Dibatalkan -> ");
            trx.tampil();
        } else if (pilih == 3) {
            undo.tampil();
        } else if (pilih == 4) {
            undo.clear();
            System.out.println("Riwayat undo dikosongkan.");
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    static void menuRekap() {
        System.out.println();
        System.out.println("--- Rekap Total Sampah ---");
        System.out.println("Total berat: " + listSampah.hitungTotalBerat() + " kg");
        System.out.println("Total poin : " + listSampah.hitungTotalPoin() + " poin");
    }

    static void menuPetugas() {
        System.out.println();
        System.out.println("--- Rotasi Petugas ---");
        System.out.println("1. Lihat Petugas");
        System.out.println("2. Tugaskan & Putar Giliran");
        System.out.println("3. Tambah Petugas");
        System.out.println("4. Hapus Petugas");
        int pilih = inputAngka("Pilih: ");

        if (pilih == 1) {
            cllPetugas.tampil();
        } else if (pilih == 2) {
            Petugas p = cllPetugas.putar();
            if (p == null) {
                System.out.println("Belum ada petugas.");
            } else {
                System.out.println("Bertugas: " + p.id + " - " + p.nama + " (Truk " + p.truk + ")");
            }
        } else if (pilih == 3) {
            System.out.print("ID Petugas: ");
            String id = sc.nextLine().trim();
            System.out.print("Nama: ");
            String nama = sc.nextLine().trim();
            System.out.print("Kode Truk: ");
            String truk = sc.nextLine().trim();
            if (cllPetugas.insert(new Petugas(id, nama, truk))) {
                System.out.println("Petugas ditambah.");
            } else {
                System.out.println("ID sudah dipakai.");
            }
        } else if (pilih == 4) {
            System.out.print("ID yang dihapus: ");
            String id = sc.nextLine().trim();
            if (cllPetugas.hapus(id)) {
                System.out.println("Petugas dihapus.");
            } else {
                System.out.println("ID tidak ketemu.");
            }
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    static void menuRute() {
        System.out.println();
        System.out.println("--- Rute Angkut ke TPA ---");
        System.out.println("1. Lihat Peta");
        System.out.println("2. Cek Lokasi Terhubung");
        System.out.println("3. Jalur BFS");
        System.out.println("4. Rute Terpendek Dijkstra");
        System.out.println("5. Tutup Jalan");
        int pilih = inputAngka("Pilih: ");

        if (pilih == 1) {
            graf.tampil();
        } else if (pilih == 2) {
            graf.cekTerhubung();
        } else if (pilih == 3) {
            int awal = inputAngka("Dari lokasi (0-8): ");
            int tujuan = inputAngka("Ke lokasi (0-8): ");
            graf.bfs(awal, tujuan);
        } else if (pilih == 4) {
            int awal = inputAngka("Dari lokasi (0-8): ");
            int tujuan = inputAngka("Ke lokasi (0-8): ");
            graf.dijkstra(awal, tujuan);
        } else if (pilih == 5) {
            int a = inputAngka("Titik A (0-8): ");
            int b = inputAngka("Titik B (0-8): ");
            if (graf.tutupJalan(a, b)) {
                System.out.println("Jalan ditutup.");
            } else {
                System.out.println("Jalan tidak ada.");
            }
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    static int inputAngka(String teks) {
        while (true) {
            System.out.print(teks);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Masukkan angka ya.");
            }
        }
    }

    static double inputDesimal(String teks) {
        while (true) {
            System.out.print(teks);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (Exception e) {
                System.out.println("Masukkan angka desimal (misal 2.5).");
            }
        }
    }
}