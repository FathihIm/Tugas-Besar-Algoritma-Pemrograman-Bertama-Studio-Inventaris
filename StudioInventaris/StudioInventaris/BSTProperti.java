import java.util.ArrayList;
import java.util.List;

public class BSTProperti {

    private static class Node {
        Properti data;
        Node left;
        Node right;

        Node(Properti data) {
            this.data = data;
        }
    }

    public static class SearchBSTResult {
        public final Properti data;
        public final List<Integer> jejakAdegan;

        public SearchBSTResult(Properti data, List<Integer> jejakAdegan) {
            this.data = data;
            this.jejakAdegan = jejakAdegan;
        }
    }

    private Node root;
    private int jumlahNode = 0;

    public boolean insert(Properti data) {
        if (root == null) {
            root = new Node(data);
            jumlahNode++;
            return true;
        }

        Node curr = root;
        int key = data.getNomorAdegan();

        while (true) {
            if (key == curr.data.getNomorAdegan()) {
                return false; // Tolak duplikat nomor adegan agar BST tetap unik
            } else if (key < curr.data.getNomorAdegan()) {
                if (curr.left == null) {
                    curr.left = new Node(data);
                    jumlahNode++;
                    return true;
                }
                curr = curr.left;
            } else {
                if (curr.right == null) {
                    curr.right = new Node(data);
                    jumlahNode++;
                    return true;
                }
                curr = curr.right;
            }
        }
    }

    public boolean contains(int nomorAdegan) {
        return cariNode(nomorAdegan) != null;
    }

    private Node cariNode(int nomorAdegan) {
        Node curr = root;
        while (curr != null) {
            if (nomorAdegan == curr.data.getNomorAdegan()) {
                return curr;
            } else if (nomorAdegan < curr.data.getNomorAdegan()) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return null;
    }

    public SearchBSTResult search(int nomorAdegan) {
        List<Integer> jejak = new ArrayList<>();
        Node curr = root;

        while (curr != null) {
            jejak.add(curr.data.getNomorAdegan());
            if (nomorAdegan == curr.data.getNomorAdegan()) {
                return new SearchBSTResult(curr.data, jejak);
            } else if (nomorAdegan < curr.data.getNomorAdegan()) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return new SearchBSTResult(null, jejak);
    }

    public List<Properti> inorder() {
        List<Properti> hasil = new ArrayList<>();
        inorderRekursif(root, hasil);
        return hasil;
    }

    private void inorderRekursif(Node node, List<Properti> hasil) {
        if (node == null) {
            return;
        }
        inorderRekursif(node.left, hasil);
        hasil.add(node.data);
        inorderRekursif(node.right, hasil);
    }

    // Predecessor: adegan tepat sebelum nomorAdegan di urutan inorder
    public Properti predecessor(int nomorAdegan) {
        Node target = cariNode(nomorAdegan);
        if (target == null) {
            return null;
        }

        // Kasus 1: punya left subtree -> cari node paling kanan di left subtree
        if (target.left != null) {
            Node curr = target.left;
            while (curr.right != null) {
                curr = curr.right;
            }
            return curr.data;
        }

        // Kasus 2: tidak punya left subtree -> cari ancestor terakhir yang lebih kecil
        Node pred = null;
        Node curr = root;
        while (curr != null) {
            if (nomorAdegan > curr.data.getNomorAdegan()) {
                pred = curr;
                curr = curr.right;
            } else if (nomorAdegan < curr.data.getNomorAdegan()) {
                curr = curr.left;
            } else {
                break;
            }
        }
        return pred != null ? pred.data : null;
    }

    // Successor: adegan tepat setelah nomorAdegan di urutan inorder
    public Properti successor(int nomorAdegan) {
        Node target = cariNode(nomorAdegan);
        if (target == null) {
            return null;
        }

        // Kasus 1: punya right subtree -> cari node paling kiri di right subtree
        if (target.right != null) {
            Node curr = target.right;
            while (curr.left != null) {
                curr = curr.left;
            }
            return curr.data;
        }

        // Kasus 2: tidak punya right subtree -> cari ancestor terakhir yang lebih besar
        Node succ = null;
        Node curr = root;
        while (curr != null) {
            if (nomorAdegan < curr.data.getNomorAdegan()) {
                succ = curr;
                curr = curr.left;
            } else if (nomorAdegan > curr.data.getNomorAdegan()) {
                curr = curr.right;
            } else {
                break;
            }
        }
        return succ != null ? succ.data : null;
    }

    public int getJumlahNode() {
        return jumlahNode;
    }

    public int getTinggi() {
        return hitungTinggi(root);
    }

    private int hitungTinggi(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(hitungTinggi(node.left), hitungTinggi(node.right));
    }

    public void tampilkanVisualPohon() {
        if (root == null) {
            System.out.println("Pohon BST masih kosong.");
            return;
        }
        cetakPohon(root, "", true, "ROOT");
    }

    private void cetakPohon(Node node, String prefix, boolean isTail, String label) {
        if (node == null) {
            return;
        }
        System.out.println(prefix + (isTail ? "\\-- " : "|-- ")
                + "[" + label + "] Adg " + node.data.getNomorAdegan()
                + " (" + node.data.getKodeAset() + ")");

        String nextPrefix = prefix + (isTail ? "    " : "|   ");
        if (node.left != null && node.right != null) {
            cetakPohon(node.left, nextPrefix, false, "L");
            cetakPohon(node.right, nextPrefix, true, "R");
        } else if (node.left != null) {
            cetakPohon(node.left, nextPrefix, true, "L");
        } else if (node.right != null) {
            cetakPohon(node.right, nextPrefix, true, "R");
        }
    }
}
