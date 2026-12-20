package uas.banksampahdigital;

public class UndoStack {
    TransaksiSetoran[] data;
    int top = -1;
    int max;

    UndoStack(int max) {
        this.max = max;
        data = new TransaksiSetoran[max];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == max - 1;
    }

    public boolean push(TransaksiSetoran trx) {
        if (isFull()) {
            return false;
        }
        top++;
        data[top] = trx;
        return true;
    }

    public TransaksiSetoran pop() {
        if (isEmpty()) {
            return null;
        }
        TransaksiSetoran keluar = data[top];
        top--;
        return keluar;
    }

    public TransaksiSetoran peek() {
        if (isEmpty()) {
            return null;
        }
        return data[top];
    }

    public void clear() {
        top = -1;
    }

    public void tampil() {
        if (isEmpty()) {
            System.out.println("Riwayat undo kosong.");
            return;
        }
        for (int i = top; i >= 0; i--) {
            data[i].tampil();
        }
    }
}