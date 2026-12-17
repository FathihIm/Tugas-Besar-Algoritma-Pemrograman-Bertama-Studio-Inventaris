public class Properti {
    private String kodeAset;
    private String nama;
    private String kategori;
    private int nomorAdegan;
    private double bobotKg;
    private int biayaSewa;
    private int prioritas; // Skala 1 (rendah) - 10 (wajib/kritis)
    private String kondisi;
    private String catatan;

    public Properti(String kodeAset, String nama, String kategori, int nomorAdegan,
                    double bobotKg, int biayaSewa, int prioritas, String kondisi, String catatan) {
        this.kodeAset = kodeAset;
        this.nama = nama;
        this.kategori = kategori;
        this.nomorAdegan = nomorAdegan;
        this.bobotKg = bobotKg;
        this.biayaSewa = biayaSewa;
        this.prioritas = prioritas;
        this.kondisi = kondisi;
        this.catatan = catatan;
    }

    public String getKodeAset() {
        return kodeAset;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getNomorAdegan() {
        return nomorAdegan;
    }

    public double getBobotKg() {
        return bobotKg;
    }

    public int getBiayaSewa() {
        return biayaSewa;
    }

    public int getPrioritas() {
        return prioritas;
    }

    public String getKondisi() {
        return kondisi;
    }

    public String getCatatan() {
        return catatan;
    }

    public double getRasioPrioritas() {
        return bobotKg > 0 ? prioritas / bobotKg : 0.0;
    }

    public String toCueSheetLine() {
        return kodeAset + "|ADG-" + nomorAdegan + "|" + nama + "|" + kondisi + "|" + catatan;
    }

    public static String formatRupiah(int nilai) {
        String angka = String.valueOf(Math.abs(nilai));
        StringBuilder sb = new StringBuilder();
        int hitung = 0;
        for (int i = angka.length() - 1; i >= 0; i--) {
            sb.append(angka.charAt(i));
            hitung++;
            if (hitung % 3 == 0 && i != 0) {
                sb.append('.');
            }
        }
        return (nilai < 0 ? "-Rp " : "Rp ") + sb.reverse().toString();
    }

    public static void cetakGarisTabel() {
        System.out.println("------------------------------------------------------------------------------------------------------------");
    }

    public static void cetakHeaderTabel() {
        cetakGarisTabel();
        System.out.printf("%-8s | %-30s | %-9s | %-6s | %-8s | %-13s | %-5s | %-9s%n",
                "Kode", "Nama Properti / Kostum", "Kategori", "Adegan", "Bobot", "Biaya Sewa", "Prio", "Kondisi");
        cetakGarisTabel();
    }

    public void cetakBarisTabel() {
        System.out.printf("%-8s | %-30s | %-9s | %-6d | %5.1f kg | %-13s | %-5d | %-9s%n",
                kodeAset, nama, kategori, nomorAdegan, bobotKg, formatRupiah(biayaSewa), prioritas, kondisi);
    }

    public void cetakDetail() {
        System.out.println("  Kode Aset     : " + kodeAset);
        System.out.println("  Nama          : " + nama);
        System.out.println("  Kategori      : " + kategori);
        System.out.println("  Nomor Adegan  : " + nomorAdegan);
        System.out.printf("  Bobot         : %.1f kg%n", bobotKg);
        System.out.println("  Biaya Sewa    : " + formatRupiah(biayaSewa));
        System.out.printf("  Prioritas     : %d/10 (Rasio: %.2f prio/kg)%n", prioritas, getRasioPrioritas());
        System.out.println("  Kondisi       : " + kondisi);
        System.out.println("  Catatan       : " + catatan);
    }

    @Override
    public String toString() {
        return kodeAset + " - " + nama + " (Adegan " + nomorAdegan + ", "
                + String.format("%.1f", bobotKg) + " kg, Prio " + prioritas + ")";
    }
}
