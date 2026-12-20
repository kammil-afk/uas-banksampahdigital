package uas.banksampahdigital;

public class NasabahBST {
    class Node {
        Nasabah data;
        Node left;
        Node right;

        Node(Nasabah data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    Node root;

    public boolean insert(Nasabah data) {
        if (search(data.noRek) != null) {
            return false;
        }
        root = tambah(root, data);
        return true;
    }

    Node tambah(Node cur, Nasabah data) {
        if (cur == null) {
            return new Node(data);
        }
        if (data.noRek < cur.data.noRek) {
            cur.left = tambah(cur.left, data);
        } else {
            cur.right = tambah(cur.right, data);
        }
        return cur;
    }

    public Nasabah search(int noRek) {
        Node temp = root;
        while (temp != null) {
            if (noRek == temp.data.noRek) {
                return temp.data;
            }
            if (noRek < temp.data.noRek) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
        return null;
    }

    public Nasabah min() {
        if (root == null) {
            return null;
        }
        Node temp = root;
        while (temp.left != null) {
            temp = temp.left;
        }
        return temp.data;
    }

    public Nasabah max() {
        if (root == null) {
            return null;
        }
        Node temp = root;
        while (temp.right != null) {
            temp = temp.right;
        }
        return temp.data;
    }

    public boolean hapus(int noRek) {
        if (search(noRek) == null) {
            return false;
        }
        root = hapusRekursif(root, noRek);
        return true;
    }

    Node hapusRekursif(Node cur, int noRek) {
        if (cur == null) {
            return null;
        }
        if (noRek < cur.data.noRek) {
            cur.left = hapusRekursif(cur.left, noRek);
        } else if (noRek > cur.data.noRek) {
            cur.right = hapusRekursif(cur.right, noRek);
        } else {
            if (cur.left == null && cur.right == null) {
                return null;
            }
            if (cur.left == null) {
                return cur.right;
            }
            if (cur.right == null) {
                return cur.left;
            }
            // kalau punya 2 anak, ganti dengan nilai terkecil dari subtree kanan
            Node ganti = cur.right;
            while (ganti.left != null) {
                ganti = ganti.left;
            }
            cur.data = ganti.data;
            cur.right = hapusRekursif(cur.right, ganti.data.noRek);
        }
        return cur;
    }

    public void inorder() {
        if (root == null) {
            System.out.println("Data nasabah kosong.");
            return;
        }
        cetakInorder(root);
    }

    void cetakInorder(Node cur) {
        if (cur != null) {
            cetakInorder(cur.left);
            cur.data.info();
            cetakInorder(cur.right);
        }
    }

    public void preorder() {
        if (root == null) {
            System.out.println("Data nasabah kosong.");
            return;
        }
        cetakPreorder(root);
    }

    void cetakPreorder(Node cur) {
        if (cur != null) {
            cur.data.info();
            cetakPreorder(cur.left);
            cetakPreorder(cur.right);
        }
    }

    public void postorder() {
        if (root == null) {
            System.out.println("Data nasabah kosong.");
            return;
        }
        cetakPostorder(root);
    }

    void cetakPostorder(Node cur) {
        if (cur != null) {
            cetakPostorder(cur.left);
            cetakPostorder(cur.right);
            cur.data.info();
        }
    }
}