import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {

    public static class HuffmanNode implements Comparable<HuffmanNode> {
        final char karakter;
        final int frekuensi;
        final int urutan;
        final HuffmanNode left;
        final HuffmanNode right;

        HuffmanNode(char karakter, int frekuensi, int urutan) {
            this.karakter = karakter;
            this.frekuensi = frekuensi;
            this.urutan = urutan;
            this.left = null;
            this.right = null;
        }

        HuffmanNode(int frekuensi, HuffmanNode left, HuffmanNode right, int urutan) {
            this.karakter = '\0';
            this.frekuensi = frekuensi;
            this.urutan = urutan;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(HuffmanNode other) {
            int cmp = Integer.compare(this.frekuensi, other.frekuensi);
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(this.urutan, other.urutan);
        }
    }

    public static class HasilHuffman {
        public final String teksAsli;
        public final String encoded;
        public final String decoded;
        public final Map<Character, Integer> frekuensi;
        public final Map<Character, String> kodeMap;
        public final int bitAsli;
        public final int bitHuffman;
        public final double persenPenghematan;
        public final boolean validDecode;
        public final HuffmanNode root;

        public HasilHuffman(String teksAsli, String encoded, String decoded,
                            Map<Character, Integer> frekuensi, Map<Character, String> kodeMap,
                            HuffmanNode root) {
            this.teksAsli = teksAsli;
            this.encoded = encoded;
            this.decoded = decoded;
            this.frekuensi = frekuensi;
            this.kodeMap = kodeMap;
            this.root = root;
            this.bitAsli = teksAsli.length() * 8; // Asumsi encoding standar ASCII 8-bit
            this.bitHuffman = encoded.length();
            this.persenPenghematan = bitAsli > 0
                    ? (1.0 - ((double) bitHuffman / bitAsli)) * 100.0
                    : 0.0;
            this.validDecode = teksAsli.equals(decoded);
        }
    }

    public static HasilHuffman kompres(String teks) {
        if (teks == null || teks.isEmpty()) {
            throw new IllegalArgumentException("Teks tidak boleh kosong.");
        }

        Map<Character, Integer> frekuensi = new LinkedHashMap<>();
        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);
            Integer count = frekuensi.get(c);
            frekuensi.put(c, count == null ? 1 : count + 1);
        }

        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        int urutan = 0;
        for (Map.Entry<Character, Integer> entry : frekuensi.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue(), urutan++));
        }

        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            pq.add(new HuffmanNode(left.frekuensi + right.frekuensi, left, right, urutan++));
        }

        HuffmanNode root = pq.poll();
        Map<Character, String> kodeMap = new LinkedHashMap<>();
        bangunKode(root, "", kodeMap);

        StringBuilder encoded = new StringBuilder();
        for (int i = 0; i < teks.length(); i++) {
            encoded.append(kodeMap.get(teks.charAt(i)));
        }

        String decoded = decode(encoded.toString(), root);
        return new HasilHuffman(teks, encoded.toString(), decoded, frekuensi, kodeMap, root);
    }

    private static void bangunKode(HuffmanNode node, String prefix, Map<Character, String> kodeMap) {
        if (node == null) {
            return;
        }
        if (node.isLeaf()) {
            // Tangani kasus khusus jika teks hanya memiliki 1 karakter unik
            kodeMap.put(node.karakter, prefix.isEmpty() ? "0" : prefix);
            return;
        }
        bangunKode(node.left, prefix + "0", kodeMap);
        bangunKode(node.right, prefix + "1", kodeMap);
    }

    public static String decode(String bitString, HuffmanNode root) {
        if (root == null || bitString.isEmpty()) {
            return "";
        }
        StringBuilder hasil = new StringBuilder();
        if (root.isLeaf()) {
            for (int i = 0; i < bitString.length(); i++) {
                if (bitString.charAt(i) == '0') {
                    hasil.append(root.karakter);
                }
            }
            return hasil.toString();
        }

        HuffmanNode curr = root;
        for (int i = 0; i < bitString.length(); i++) {
            char bit = bitString.charAt(i);
            if (bit == '0') {
                curr = curr.left;
            } else if (bit == '1') {
                curr = curr.right;
            } else {
                throw new IllegalArgumentException("Bit tidak valid: " + bit);
            }

            if (curr.isLeaf()) {
                hasil.append(curr.karakter);
                curr = root;
            }
        }
        return hasil.toString();
    }

    private static String formatKarakter(char c) {
        if (c == ' ') {
            return "[SPASI]";
        } else if (c == '\n') {
            return "[ENTER]";
        } else if (c == '\t') {
            return "[TAB]";
        }
        return "'" + c + "'";
    }

    // Insertion sort manual untuk menampilkan tabel frekuensi dari yang terbesar
    private static List<Character> urutkanKarakterByFrekuensi(Map<Character, Integer> freq) {
        List<Character> keys = new ArrayList<>(freq.keySet());
        for (int i = 1; i < keys.size(); i++) {
            char k = keys.get(i);
            int f = freq.get(k);
            int j = i - 1;
            while (j >= 0 && freq.get(keys.get(j)) < f) {
                keys.set(j + 1, keys.get(j));
                j--;
            }
            keys.set(j + 1, k);
        }
        return keys;
    }

    public static void cetakLaporan(HasilHuffman hasil) {
        System.out.println("\n--- TABEL FREKUENSI & KODE HUFFMAN ---");
        System.out.printf("%-10s | %-10s | %-18s | %-6s%n", "Karakter", "Frekuensi", "Kode Biner", "Panjang");
        System.out.println("--------------------------------------------------------");
        for (char c : urutkanKarakterByFrekuensi(hasil.frekuensi)) {
            String kode = hasil.kodeMap.get(c);
            System.out.printf("%-10s | %-10d | %-18s | %-6d%n",
                    formatKarakter(c), hasil.frekuensi.get(c), kode, kode.length());
        }

        if (hasil.kodeMap.size() <= 20) {
            System.out.println("\n--- STRUKTUR POHON HUFFMAN ---");
            cetakPohon(hasil.root, "", true, "ROOT");
        } else {
            System.out.println("\n(Visualisasi pohon diringkas karena jumlah karakter unik > 20: "
                    + hasil.kodeMap.size() + " simbol.)");
        }

        System.out.println("\n--- HASIL ENCODING ---");
        if (hasil.encoded.length() <= 240) {
            System.out.println(hasil.encoded);
        } else {
            System.out.println(hasil.encoded.substring(0, 240) + "... ("
                    + hasil.encoded.length() + " bit total)");
        }

        System.out.println("\n--- STATISTIK KOMPRESI ---");
        System.out.println("  Jumlah Karakter Asli : " + hasil.teksAsli.length() + " karakter (" + hasil.kodeMap.size() + " unik)");
        System.out.println("  Ukuran Asli (ASCII)  : " + hasil.bitAsli + " bit (8 bit/karakter)");
        System.out.println("  Ukuran Huffman       : " + hasil.bitHuffman + " bit (payload murni tanpa header tabel)");
        System.out.printf("  Penghematan Ruang    : %.2f%%%n", hasil.persenPenghematan);
        System.out.println("  Verifikasi Decoding  : " + (hasil.validDecode ? "VALID (100% cocok dengan teks asli)" : "TIDAK COCOK"));
    }

    private static void cetakPohon(HuffmanNode node, String prefix, boolean isTail, String cabang) {
        if (node == null) {
            return;
        }
        String info = node.isLeaf()
                ? formatKarakter(node.karakter) + " (" + node.frekuensi + ")"
                : "* (" + node.frekuensi + ")";
        System.out.println(prefix + (isTail ? "\\-- " : "|-- ") + "[" + cabang + "] " + info);

        String nextPrefix = prefix + (isTail ? "    " : "|   ");
        if (node.left != null && node.right != null) {
            cetakPohon(node.left, nextPrefix, false, "0");
            cetakPohon(node.right, nextPrefix, true, "1");
        } else if (node.left != null) {
            cetakPohon(node.left, nextPrefix, true, "0");
        } else if (node.right != null) {
            cetakPohon(node.right, nextPrefix, true, "1");
        }
    }
}
