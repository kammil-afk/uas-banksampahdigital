package uas.banksampahdigital;

public class PetugasCircularList {
    class Node {
        Petugas data;
        Node next;

        Node(Petugas data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;
    Node aktif;

    public boolean insert(Petugas data) {
        if (cekId(data.id)) {
            return false;
        }
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
            tail = baru;
            tail.next = head;
            aktif = head;
        } else {
            tail.next = baru;
            tail = baru;
            tail.next = head; // nyambung balik ke head
        }
        return true;
    }

    boolean cekId(String id) {
        if (head == null) {
            return false;
        }
        Node temp = head;
        do {
            if (temp.data.id.equalsIgnoreCase(id)) {
                return true;
            }
            temp = temp.next;
        } while (temp != head);
        return false;
    }

    public boolean hapus(String id) {
        if (head == null) {
            return false;
        }
        if (head == tail && head.data.id.equalsIgnoreCase(id)) {
            head = null;
            tail = null;
            aktif = null;
            return true;
        }
        Node prev = tail;
        Node temp = head;
        do {
            if (temp.data.id.equalsIgnoreCase(id)) {
                prev.next = temp.next;
                if (temp == head) {
                    head = temp.next;
                }
                if (temp == tail) {
                    tail = prev;
                }
                if (temp == aktif) {
                    aktif = temp.next;
                }
                tail.next = head;
                return true;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
        return false;
    }

    public Petugas putar() {
        if (aktif == null) {
            return null;
        }
        Petugas jalan = aktif.data;
        aktif = aktif.next;
        return jalan;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("Belum ada petugas.");
            return;
        }
        Node temp = head;
        int no = 1;
        do {
            System.out.print(no + ". " + temp.data.id + " - " + temp.data.nama + " (Truk " + temp.data.truk + ")");
            if (temp == aktif) {
                System.out.print(" [giliran berikutnya]");
            }
            System.out.println();
            temp = temp.next;
            no++;
        } while (temp != head);
    }
}