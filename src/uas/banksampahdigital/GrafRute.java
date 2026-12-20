package uas.banksampahdigital;

public class GrafRute {
    String[] nama;
    int[][] adj;
    int n;

    GrafRute(String[] nama) {
        this.nama = nama;
        this.n = nama.length;
        this.adj = new int[n][n];
    }

    public void tambahJalan(int a, int b, int km) {
        adj[a][b] = km;
        adj[b][a] = km;
    }

    public boolean tutupJalan(int a, int b) {
        if (a < 0 || a >= n || b < 0 || b >= n) {
            return false;
        }
        if (adj[a][b] == 0) {
            return false;
        }
        adj[a][b] = 0;
        adj[b][a] = 0;
        return true;
    }

    public void tampil() {
        System.out.println("Lokasi:");
        for (int i = 0; i < n; i++) {
            System.out.println(i + ". " + nama[i]);
        }
        System.out.println("Jalur yang ada:");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (adj[i][j] > 0) {
                    System.out.println(i + " (" + nama[i] + ") - " + j + " (" + nama[j] + ") : " + adj[i][j] + " km");
                }
            }
        }
    }

    // cek apa semua titik bisa dijangkau dari bank sampah pusat (indeks 0)
    public boolean cekTerhubung() {
        boolean[] sudah = new boolean[n];
        int[] q = new int[n];
        int depan = 0;
        int belakang = 0;

        sudah[0] = true;
        q[belakang++] = 0;
        int hit = 1;

        while (depan < belakang) {
            int cur = q[depan++];
            for (int i = 0; i < n; i++) {
                if (adj[cur][i] > 0 && !sudah[i]) {
                    sudah[i] = true;
                    q[belakang++] = i;
                    hit++;
                }
            }
        }

        if (hit == n) {
            System.out.println("Semua lokasi terhubung (" + hit + "/" + n + ").");
            return true;
        }
        System.out.println("Ada lokasi terputus (" + hit + "/" + n + " terjangkau).");
        for (int i = 0; i < n; i++) {
            if (!sudah[i]) {
                System.out.println("Tidak terjangkau: " + i + " - " + nama[i]);
            }
        }
        return false;
    }

    public void bfs(int awal, int tujuan) {
        if (awal < 0 || awal >= n || tujuan < 0 || tujuan >= n) {
            System.out.println("Indeks lokasi salah.");
            return;
        }
        boolean[] sudah = new boolean[n];
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = -1;
        }

        int[] q = new int[n];
        int depan = 0;
        int belakang = 0;
        sudah[awal] = true;
        q[belakang++] = awal;

        while (depan < belakang) {
            int cur = q[depan++];
            if (cur == tujuan) {
                break;
            }
            for (int i = 0; i < n; i++) {
                if (adj[cur][i] > 0 && !sudah[i]) {
                    sudah[i] = true;
                    parent[i] = cur;
                    q[belakang++] = i;
                }
            }
        }

        if (!sudah[tujuan]) {
            System.out.println("Rute BFS tidak ada karena jalan terputus.");
            return;
        }
        cetakRute("BFS", parent, awal, tujuan);
    }

    public void dijkstra(int awal, int tujuan) {
        if (awal < 0 || awal >= n || tujuan < 0 || tujuan >= n) {
            System.out.println("Indeks lokasi salah.");
            return;
        }
        int inf = 999999;
        int[] dist = new int[n];
        boolean[] fix = new boolean[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            dist[i] = inf;
            parent[i] = -1;
        }
        dist[awal] = 0;

        for (int step = 0; step < n; step++) {
            int u = -1;
            int min = inf;
            for (int i = 0; i < n; i++) {
                if (!fix[i] && dist[i] < min) {
                    min = dist[i];
                    u = i;
                }
            }
            if (u == -1) {
                break;
            }
            fix[u] = true;

            for (int v = 0; v < n; v++) {
                if (adj[u][v] > 0 && !fix[v]) {
                    int baru = dist[u] + adj[u][v];
                    if (baru < dist[v]) {
                        dist[v] = baru;
                        parent[v] = u;
                    }
                }
            }
        }

        if (dist[tujuan] == inf) {
            System.out.println("Rute Dijkstra tidak ada karena jalan terputus.");
            return;
        }
        cetakRute("Dijkstra", parent, awal, tujuan);
    }

    void cetakRute(String namaMetode, int[] parent, int awal, int tujuan) {
        int[] jalur = new int[n];
        int len = 0;
        int cur = tujuan;
        while (cur != -1) {
            jalur[len++] = cur;
            if (cur == awal) {
                break;
            }
            cur = parent[cur];
        }

        int total = 0;
        System.out.print("Rute " + namaMetode + ": ");
        for (int i = len - 1; i >= 0; i--) {
            System.out.print(nama[jalur[i]]);
            if (i > 0) {
                total = total + adj[jalur[i]][jalur[i - 1]];
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("Total jarak: " + total + " km");
    }
}