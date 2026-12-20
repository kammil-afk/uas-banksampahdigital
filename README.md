# BankSampah Digital

Aplikasi konsol berbasis Java untuk pencatatan setoran sampah, pengelolaan data nasabah, rotasi giliran petugas angkut, serta pencarian rute terpendek menuju TPA. Proyek ini dibuat untuk tugas UAS PjBL mata kuliah Struktur Data.

## Identitas
- **Nama / NIM:** Kammil Muhammad / 2511016310004
- **Program Studi:** Ilmu Komputer, Universitas Lambung Mangkurat

## Target SDGs
- **SDG 11:** Kota dan Permukiman yang Berkelanjutan (pengelolaan sampah dan efisiensi rute angkut)
- **SDG 12:** Konsumsi dan Produksi yang Bertanggung Jawab (pemilahan dan daur ulang sampah lewat saldo/poin)

## Struktur Data yang Digunakan (P09–P15)
Seluruh struktur data inti dibuat sendiri di dalam package `uas.banksampahdigital` tanpa memakai `LinkedList`, `Stack`, `ArrayDeque`, atau `TreeMap` bawaan Java.

| Pertemuan | Struktur Data | Kelas | Fungsi di Aplikasi |
| :--- | :--- | :--- | :--- |
| P09 | Rekursi | `JenisSampahLinkedList` | Menghitung total berat (`hitungTotalBerat()`) dan total poin (`hitungTotalPoin()`) secara rekursif |
| P10 | Linked List Non-Circular | `JenisSampahLinkedList` | Menyimpan master jenis sampah (`insertDepan`, `insertBelakang`, `hapus`, `cari`, `tampil`) |
| P11 | Circular Linked List | `PetugasCircularList` | Mengatur rotasi giliran petugas/truk (`insert`, `hapus`, `putar`, `tampil`) |
| P12 | Stack | `UndoStack` | Membatalkan transaksi setoran terakhir, kapasitas 5 (`push`, `pop`, `peek`, `isEmpty`, `isFull`, `clear`) |
| P13 | Queue | `AntreanQueue` | Antrean setoran nasabah, kapasitas 5 (`enqueue`, `dequeue`, `isEmpty`, `isFull`, `clear`, `print`) |
| P14 | Binary Search Tree (BST) | `NasabahBST` | Menyimpan data nasabah berdasarkan No. Rekening (`insert`, `search`, `inorder`, `preorder`, `postorder`, `min`, `max`) |
| P15 | Graf Berbobot | `GrafRute` | Jaringan 9 lokasi & 14 jalan berbobot km dengan matriks `int[][]` (`bfs`, `dijkstra`, `tutupJalan`, `tampil`) |

### Fitur Pengayaan
- **Hapus simpul BST dua anak** (`NasabahBST.hapus`) dengan mengganti node menggunakan nilai terkecil dari subtree kanan.
- **Deteksi graf tak terhubung** (`GrafRute.cekTerhubung`) untuk menampilkan lokasi yang terputus saat ada ruas jalan ditutup.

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

## Data Awal
Data fiktif dimuat otomatis oleh method `loadDataAwal()` di `Main.java`:
- **20 nasabah** (urutan No. Rekening diacak agar BST tetap bercabang)
- **8 jenis sampah** (`S01`–`S08`, total awal **76.0 kg** dan **648 poin**)
- **4 petugas/truk** (`P01`–`P04`)
- **9 lokasi & 14 jalan berbobot (km)** dari Bank Sampah Pusat (`0`) hingga TPA Sejahtera (`8`)

## Cara Menjalankan (JDK 17+)

### Lewat NetBeans
1. Clone atau unduh repository ini, lalu buka proyek di NetBeans (**File > Open Project...**).
2. Pastikan project memakai **JDK 17** atau lebih baru.
3. Klik kanan `Main.java` → **Run File** (`Shift + F6`).

### Lewat CMD (Windows)
Dari folder utama proyek, jalankan:
```bat
mkdir bin
javac -d bin src\uas\banksampahdigital\*.java
java -cp bin uas.banksampahdigital.Main
```

## Daftar Menu
1. **Data Jenis Sampah** — tambah depan/belakang, hapus, cari, lihat semua
2. **Data Nasabah** — tambah, cari rekening, inorder/preorder/postorder, min/max, hapus nasabah
3. **Antrean Setoran** — tambah antrean, proses terdepan, lihat antrean, kosongkan
4. **Undo Transaksi** — lihat transaksi terakhir, batalkan terakhir, lihat riwayat, kosongkan
5. **Rekap Total Sampah** — hitung total berat dan poin secara rekursif
6. **Rotasi Petugas** — lihat petugas, tugaskan & putar giliran, tambah/hapus petugas
7. **Rute Angkut ke TPA** — lihat peta, cek lokasi terhubung, jalur BFS, rute Dijkstra, tutup jalan
0. **Keluar**

## Ringkasan Uji Skenario & Kasus Batas
- **Queue kosong & penuh:** memproses saat kosong menampilkan pesan; menambah lebih dari 5 setoran menampilkan pesan antrean penuh.
- **Undo transaksi:** membatalkan transaksi terakhir mengembalikan saldo/poin nasabah dan berat sampah seperti semula.
- **Rute `0` (Bank Sampah Pusat) → `8` (TPA Sejahtera):**
  - BFS: `Bank Sampah Pusat -> TPS Dahlia -> TPS Flamboyan -> TPA Sejahtera` (**13 km**)
  - Dijkstra: `Bank Sampah Pusat -> TPS Dahlia -> TPS Cendana -> Simpang Teratai -> TPA Sejahtera` (**12 km**)
- **Graf tak terhubung:** setelah menutup jalan `(6, 8)` dan `(7, 8)`, `cekTerhubung()` mendeteksi `8 - TPA Sejahtera` tidak terjangkau, dan pencarian BFS/Dijkstra memberi pesan tanpa error.

## Kompleksitas Waktu (Big-O)
| Operasi | Struktur Data | Kompleksitas |
| :--- | :--- | :--- |
| Tambah depan | Linked List | O(1) |
| Tambah belakang / cari / hapus | Linked List | O(n) |
| Tambah / putar giliran | Circular Linked List | O(1) |
| `push`, `pop`, `peek` | Stack | O(1) |
| `enqueue`, `dequeue` | Queue | O(1) |
| `insert`, `search`, `min`, `max`, `hapus` | BST | Rata-rata O(log n), terburuk O(n) |
| Traversal (`inorder`/`preorder`/`postorder`) | BST | O(n) |
| Total berat & poin | Rekursi (Linked List) | O(n) |
| BFS, cek terhubung, Dijkstra | Graf (`int[][]`) | O(V²) |
