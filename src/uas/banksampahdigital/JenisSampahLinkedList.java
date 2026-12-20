package uas.banksampahdigital;

public class JenisSampahLinkedList {
    class Node {
        JenisSampah data;
        Node next;

        Node(JenisSampah data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    public boolean insertDepan(JenisSampah data) {
        if (cari(data.kode) != null) {
            return false;
        }
        Node baru = new Node(data);
        baru.next = head;
        head = baru;
        return true;
    }

    public boolean insertBelakang(JenisSampah data) {
        if (cari(data.kode) != null) {
            return false;
        }
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
            return true;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = baru;
        return true;
    }

    public JenisSampah cari(String kode) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.kode.equalsIgnoreCase(kode)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public boolean hapus(String kode) {
        if (head == null) {
            return false;
        }
        if (head.data.kode.equalsIgnoreCase(kode)) {
            head = head.next;
            return true;
        }
        Node prev = head;
        Node temp = head.next;
        while (temp != null) {
            if (temp.data.kode.equalsIgnoreCase(kode)) {
                prev.next = temp.next;
                return true;
            }
            prev = temp;
            temp = temp.next;
        }
        return false;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("Belum ada data jenis sampah.");
            return;
        }
        Node temp = head;
        int no = 1;
        while (temp != null) {
            System.out.print(no + ". ");
            temp.data.tampil();
            temp = temp.next;
            no++;
        }
    }

    public double hitungTotalBerat() {
        return hitungBerat(head);
    }

    double hitungBerat(Node node) {
        // base case kalau sudah sampai ujung list
        if (node == null) {
            return 0;
        }
        return node.data.totalBerat + hitungBerat(node.next);
    }

    public int hitungTotalPoin() {
        return hitungPoin(head);
    }

    int hitungPoin(Node node) {
        if (node == null) {
            return 0;
        }
        int poin = (int) Math.round(node.data.totalBerat * node.data.poinPerKg);
        return poin + hitungPoin(node.next);
    }
}