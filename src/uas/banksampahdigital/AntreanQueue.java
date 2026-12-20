package uas.banksampahdigital;

public class AntreanQueue {
    TransaksiSetoran[] data;
    int front = 0;
    int rear = -1;
    int jumlah = 0;
    int max;

    AntreanQueue(int max) {
        this.max = max;
        data = new TransaksiSetoran[max];
    }

    public boolean isEmpty() {
        return jumlah == 0;
    }

    public boolean isFull() {
        return jumlah == max;
    }

    public boolean enqueue(TransaksiSetoran trx) {
        if (isFull()) {
            return false;
        }
        rear = (rear + 1) % max;
        data[rear] = trx;
        jumlah++;
        return true;
    }

    public TransaksiSetoran dequeue() {
        if (isEmpty()) {
            return null;
        }
        TransaksiSetoran keluar = data[front];
        front = (front + 1) % max;
        jumlah--;
        return keluar;
    }

    public void clear() {
        front = 0;
        rear = -1;
        jumlah = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Antrean masih kosong.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            int idx = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[idx].tampil();
        }
    }
}