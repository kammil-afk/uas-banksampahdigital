# BankSampah Digital

Aplikasi konsol Java berbasis menu teks untuk mencatat setoran sampah, mengelola tabungan nasabah, menjadwalkan rotasi petugas angkut secara bergiliran, serta mencari rute angkut terpendek menuju TPA.

- **Target SDGs:**
  - **SDG 11** — Kota dan Permukiman Berkelanjutan (pengelolaan sampah dan efisiensi rute angkut ke TPA)
  - **SDG 12** — Konsumsi dan Produksi Bertanggung Jawab (pemilahan sampah dan insentif saldo/poin)
- **Pengguna:** Pengelola bank sampah dan Dinas Lingkungan Hidup (DLH)
- **Masalah yang Diselesaikan:** Pencatatan setoran manual, pencarian saldo nasabah yang lambat, pembagian giliran petugas yang tidak teratur, dan pemilihan rute truk menuju TPA yang tidak efisien.

## Spesifikasi Teknis
- **Bahasa & Antarmuka:** Java 17+, aplikasi konsol berbasis menu teks
- **Paket:** `uas.banksampahdigital` (setiap kelas struktur data dan entitas berada di file `.java` terpisah)
- **Pustaka yang Digunakan:** hanya `java.util.Scanner` (input konsol). Tidak menggunakan `java.util.LinkedList`, `Stack`, `ArrayDeque`, atau `TreeMap` bawaan Java untuk struktur data inti.
- **Penyimpanan Data Awal:** diisi langsung di dalam kode (`loadDataAwal()` di `Main.java`) dengan data fiktif tanpa data pribadi asli.

## Pemetaan Struktur Data & Fitur (P09–P15)
| Pertemuan | Struktur Data | Kelas | Operasi Minimum yang Diimplementasikan | Peran di Program |
| :--- | :--- | :--- | :--- | :--- |
| P09 | Rekursi | `JenisSampahLinkedList` | `hitungBerat(Node)` dan `hitungPoin(Node)` (*base case* `node == null`) | Menghitung total berat (kg) dan total poin seluruh sampah terkumpul |
| P10 | Linked List Non-Circular | `JenisSampahLinkedList` | `insertDepan`, `insertBelakang`, `hapus`, `cari`, `tampil` | Data master jenis sampah, harga/kg, poin/kg, dan akumulasi berat |
| P11 | Circular Linked List | `PetugasCircularList` | `insert`, `hapus`, `putar`, `tampil` | Rotasi giliran petugas/truk angkut secara bergiliran (*round robin*) |
| P12 | Stack | `UndoStack` | `push`, `pop`, `peek`, `isEmpty`, `isFull`, `clear` (+ `tampil`) | Riwayat dan *undo* transaksi setoran terakhir (kapasitas 5) |
| P13 | Queue | `AntreanQueue` | `enqueue`, `dequeue`, `isEmpty`, `isFull`, `clear`, `print` | Antrean setoran nasabah berbasis *circular array* (kapasitas 5) |
| P14 | Binary Search Tree (BST) | `NasabahBST` | `insert`, `search`, `inorder`, `preorder`, `postorder`, `min`, `max` | Data master nasabah berdasarkan `noRek` untuk pencarian cepat & daftar terurut |
| P15 | Graf Berbobot | `GrafRute` | Matriks `int[][] adj`, `bfs`, `dijkstra` (+ `tambahJalan`, `tutupJalan`, `tampil`) | Jaringan 9 lokasi & 14 jalan berbobot km untuk mencari rute ke TPA |

### Fitur Pengayaan
1. **Hapus simpul BST dua anak** (`NasabahBST.hapus` / `hapusRekursif`) — mengganti node yang dihapus dengan nilai terkecil dari subtree kanan (*inorder successor*).
2. **Deteksi graf tak terhubung** (`GrafRute.cekTerhubung`) — memeriksa keterjangkauan seluruh lokasi dari simpul `0` (Bank Sampah Pusat) dan menampilkan simpul yang terputus.

## Alur Kerja Terintegrasi
1. Pendaftaran setoran memvalidasi nomor rekening pada **BST (`NasabahBST`)** dan kode sampah pada **Linked List (`JenisSampahLinkedList`)**, lalu memasukkannya ke **Queue (`AntreanQueue`)**.
2. Memproses antrean terdepan (`dequeue`) otomatis menambah saldo & poin nasabah di **BST**, menambah akumulasi berat di **Linked List**, serta menyimpan transaksi ke **Stack (`UndoStack`)**.
3. Jika terjadi salah input, aksi `pop` pada **Stack** mengembalikan saldo, poin nasabah, dan berat jenis sampah ke kondisi sebelumnya.
4. Menu rekap menjumlahkan total berat dan poin seluruh jenis sampah secara **rekursif**.
5. Penugasan pengangkutan memutar giliran di **Circular Linked List (`PetugasCircularList`)**, lalu **Graf (`GrafRute`)** menentukan rute angkut menggunakan BFS atau Dijkstra.

## Struktur File
```text
src/uas/banksampahdigital/
├── AntreanQueue.java
├── GrafRute.java
├── JenisSampah.java
├── JenisSampahLinkedList.java
├── Main.java
├── Nasabah.java
├── NasabahBST.java
├── Petugas.java
├── PetugasCircularList.java
├── TransaksiSetoran.java
└── UndoStack.java
```

## Data Awal & Peta Graf
Dimuat otomatis oleh `loadDataAwal()` di `Main.java`:
- **20 nasabah** (urutan `noRek` acak mulai dari `1050, 1025, 1075, ...` agar BST bercabang; rentang `1005`–`1095`)
- **8 jenis sampah** (`S01`–`S08`) dengan total awal **76.0 kg** dan **648 poin**
- **4 petugas/truk angkut** (`P01`–`P04`, truk `T01`–`T04`)
- **Graf 9 simpul & 14 sisi tak berarah berbobot (km):**
  - Simpul: `0` Bank Sampah Pusat, `1` TPS Melati, `2` TPS Kenanga, `3` TPS Dahlia, `4` TPS Mawar, `5` TPS Cendana, `6` TPS Flamboyan, `7` Simpang Teratai, `8` TPA Sejahtera
  - Sisi (km): `(0-1: 3)`, `(0-2: 5)`, `(0-3: 2)`, `(1-2: 2)`, `(1-4: 6)`, `(2-4: 3)`, `(2-5: 4)`, `(3-5: 5)`, `(3-6: 4)`, `(4-7: 4)`, `(5-7: 2)`, `(5-6: 3)`, `(6-8: 7)`, `(7-8: 3)`

## Cara Menjalankan (JDK 17+)

### NetBeans
1. Buka proyek melalui **File > Open Project...**
2. Pastikan **Java Platform** proyek menggunakan **JDK 17** atau lebih baru.
3. Klik kanan `src/uas/banksampahdigital/Main.java` → **Run File** (`Shift + F6`), atau tekan **F6**.

### Terminal / Command Prompt (Windows)
Dari folder utama proyek (sejajar folder `src`):
```bat
mkdir bin
javac -d bin src\uas\banksampahdigital\*.java
java -cp bin uas.banksampahdigital.Main
```

## Menu Aplikasi
1. **Data Jenis Sampah** — Tambah depan, tambah belakang, hapus, cari, lihat semua
2. **Data Nasabah** — Tambah nasabah, cari rekening, inorder, preorder, postorder, min & max, hapus nasabah
3. **Antrean Setoran** — Tambah antrean, proses terdepan, lihat antrean, kosongkan antrean
4. **Undo Transaksi** — Lihat transaksi terakhir, batalkan transaksi terakhir, lihat semua riwayat, kosongkan riwayat
5. **Rekap Total Sampah** — Total berat dan total poin (rekursif)
6. **Rotasi Petugas** — Lihat petugas, tugaskan & putar giliran, tambah petugas, hapus petugas
7. **Rute Angkut ke TPA** — Lihat peta, cek lokasi terhubung, jalur BFS, rute terpendek Dijkstra, tutup jalan
0. **Keluar**

## Skenario Uji & Penanganan Kasus Batas
- **Kondisi kosong:** `dequeue` saat antrean kosong, `pop`/`peek` saat riwayat undo kosong, atau tampil saat data kosong menampilkan pesan peringatan tanpa error.
- **Kondisi penuh:** memasukkan lebih dari 5 transaksi ke `AntreanQueue` memunculkan pesan antrean penuh; jika `UndoStack` penuh (5/5), program memberi catatan peringatan tanpa menghentikan transaksi.
- **Data tidak ditemukan:** pencarian atau penghapusan kode sampah, nomor rekening, ID petugas, maupun ruas jalan yang tidak ada ditangani dengan pesan informatif.
- **Input tidak valid:** `inputAngka()` dan `inputDesimal()` menangani kesalahan format input (termasuk koma `,` pada angka desimal).
- **Perbandingan rute (`0` → `8`):**
  - **BFS:** `Bank Sampah Pusat -> TPS Dahlia -> TPS Flamboyan -> TPA Sejahtera` (**13 km**)
  - **Dijkstra:** `Bank Sampah Pusat -> TPS Dahlia -> TPS Cendana -> Simpang Teratai -> TPA Sejahtera` (**12 km**)
- **Graf tak terhubung:** setelah menutup jalan `(6, 8)` dan `(7, 8)`, menu cek konektivitas mendeteksi `8 - TPA Sejahtera` tidak terjangkau, dan pencarian BFS/Dijkstra menampilkan pesan rute tidak tersedia.
