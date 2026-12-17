import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Properti> inventaris;
    private static BSTProperti bstAdegan;
    private static GraphDistribusi graphLokasi;

    public static void main(String[] args) {
        inventaris = DataDummy.buatDaftarProperti();
        bstAdegan = new BSTProperti();
        for (Properti p : inventaris) {
            bstAdegan.insert(p);
        }
        graphLokasi = DataDummy.buatGraphLokasi();

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenuUtama();
            int pilihan = bacaInt("Pilih menu (0-7): ");
            switch (pilihan) {
                case 1:
                    menuInventaris();
                    break;
                case 2:
                    menuSorting();
                    break;
                case 3:
                    menuSearching();
                    break;
                case 4:
                    menuBST();
                    break;
                case 5:
                    menuGreedy();
                    break;
                case 6:
                    menuHuffman();
                    break;
                case 7:
                    menuGraph();
                    break;
                case 0:
                    System.out.println("\nTerima kasih. Sistem Inventaris Studio ditutup.");
                    berjalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia. Masukkan angka 0 sampai 7.");
            }
        }
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n============================================================");
        System.out.println("  SISTEM INVENTARIS PROPERTI & KOSTUM STUDIO FILM / TEATER");
        System.out.println("  Total Aset Terdaftar: " + inventaris.size() + " item");
        System.out.println("============================================================");
        System.out.println("  1. Kelola & Tampilkan Data Inventaris");
        System.out.println("  2. Sorting Properti (Merge Sort & Quick Sort)");
        System.out.println("  3. Searching Properti (Linear Search & Binary Search)");
        System.out.println("  4. Binary Search Tree (BST) - Berdasarkan Nomor Adegan");
        System.out.println("  5. Greedy Algorithm - Optimasi Muatan Van Logistik");
        System.out.println("  6. Huffman Coding - Kompresi Data Cue Sheet / Catatan");
        System.out.println("  7. Graph Distribusi - Rute Antar-Lokasi Syuting (Tambahan)");
        System.out.println("  0. Keluar");
        System.out.println("============================================================");
    }

    // ==================== MENU 1: INVENTARIS ====================
    private static void menuInventaris() {
        System.out.println("\n--- MENU INVENTARIS ---");
        System.out.println("  1. Tampilkan Semua Properti & Kostum");
        System.out.println("  2. Lihat Detail & Catatan Satu Aset");
        System.out.println("  3. Tambah Data Properti Baru");
        System.out.println("  0. Kembali");
        int pilih = bacaInt("Pilih submenu: ");

        switch (pilih) {
            case 1:
                System.out.println("\n=== DAFTAR INVENTARIS LENGKAP (" + inventaris.size() + " ASET) ===");
                Properti.cetakHeaderTabel();
                for (Properti p : inventaris) {
                    p.cetakBarisTabel();
                }
                Properti.cetakGarisTabel();
                tungguEnter();
                break;
            case 2:
                String kode = bacaString("Masukkan Kode Aset (misal PRP-001): ");
                SearchingAlgorithms.SearchResult res = SearchingAlgorithms.linearSearchByKode(inventaris, kode);
                if (res.hasil.isEmpty()) {
                    System.out.println("Aset dengan kode " + kode + " tidak ditemukan.");
                } else {
                    System.out.println("\n--- DETAIL ASET ---");
                    res.hasil.get(0).cetakDetail();
                }
                tungguEnter();
                break;
            case 3:
                tambahPropertiBaru();
                tungguEnter();
                break;
            case 0:
                break;
            default:
                System.out.println("Submenu tidak valid.");
        }
    }

    private static void tambahPropertiBaru() {
        System.out.println("\n--- TAMBAH DATA PROPERTI BARU ---");
        String kode = bacaString("Kode Aset (contoh PRP-023): ").toUpperCase();
        if (kode.isEmpty()) {
            System.out.println("Kode aset tidak boleh kosong.");
            return;
        }
        if (!SearchingAlgorithms.linearSearchByKode(inventaris, kode).hasil.isEmpty()) {
            System.out.println("Kode aset " + kode + " sudah digunakan.");
            return;
        }

        String nama = bacaString("Nama Properti / Kostum: ");
        if (nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }
        String kategori = bacaString("Kategori (Kostum/Properti/Aksesori/Set): ");
        int adegan = bacaInt("Nomor Adegan (harus unik): ");
        if (bstAdegan.contains(adegan)) {
            System.out.println("Nomor adegan " + adegan + " sudah terdaftar di BST.");
            return;
        }
        double bobot = bacaDouble("Bobot (kg, > 0): ");
        if (bobot <= 0) {
            System.out.println("Bobot harus lebih besar dari 0.");
            return;
        }
        int biaya = bacaInt("Biaya Sewa/Produksi (Rp, angka tanpa titik): ");
        if (biaya < 0) {
            System.out.println("Biaya tidak boleh negatif.");
            return;
        }
        int prioritas = bacaInt("Prioritas (1-10): ");
        if (prioritas < 1 || prioritas > 10) {
            System.out.println("Prioritas harus antara 1 sampai 10.");
            return;
        }
        String kondisi = bacaString("Kondisi (Baik/Rapuh/Perlu Cek): ");
        String catatan = bacaString("Catatan Maintenance: ");

        Properti baru = new Properti(kode, nama, kategori, adegan, bobot, biaya, prioritas, kondisi, catatan);
        inventaris.add(baru);
        bstAdegan.insert(baru);
        System.out.println("Berhasil menambahkan " + baru.getKodeAset() + " ke inventaris dan BST.");
    }

    // ==================== MENU 2: SORTING ====================
    private static void menuSorting() {
        System.out.println("\n--- MENU SORTING (IMPLEMENTASI MANUAL) ---");
        System.out.println("Pilih Algoritma:");
        System.out.println("  1. Merge Sort");
        System.out.println("  2. Quick Sort");
        int pilihAlgo = bacaInt("Pilih algoritma (1-2): ");
        if (pilihAlgo != 1 && pilihAlgo != 2) {
            System.out.println("Pilihan algoritma tidak valid.");
            return;
        }

        System.out.println("Pilih Kriteria Pengurutan:");
        System.out.println("  1. Nomor Adegan");
        System.out.println("  2. Bobot (kg)");
        System.out.println("  3. Biaya Sewa");
        System.out.println("  4. Prioritas");
        System.out.println("  5. Nama Properti");
        System.out.println("  6. Kode Aset");
        int pilihKriteria = bacaInt("Pilih kriteria (1-6): ");

        String kriteria;
        switch (pilihKriteria) {
            case 1: kriteria = "adegan"; break;
            case 2: kriteria = "bobot"; break;
            case 3: kriteria = "biaya"; break;
            case 4: kriteria = "prioritas"; break;
            case 5: kriteria = "nama"; break;
            case 6: kriteria = "kode"; break;
            default:
                System.out.println("Kriteria tidak valid.");
                return;
        }

        System.out.println("Urutan: 1. Ascending (A-Z / Kecil-Besar) | 2. Descending (Z-A / Besar-Kecil)");
        int pilihArah = bacaInt("Pilih urutan (1-2): ");
        if (pilihArah != 1 && pilihArah != 2) {
            System.out.println("Pilihan urutan tidak valid.");
            return;
        }
        boolean ascending = (pilihArah == 1);

        SortingAlgorithms.SortResult hasil = (pilihAlgo == 1)
                ? SortingAlgorithms.mergeSort(inventaris, kriteria, ascending)
                : SortingAlgorithms.quickSort(inventaris, kriteria, ascending);

        System.out.println("\n=== HASIL " + hasil.namaAlgoritma.toUpperCase()
                + " | Kriteria: " + kriteria.toUpperCase()
                + " | " + (ascending ? "ASC" : "DESC") + " ===");
        Properti.cetakHeaderTabel();
        for (Properti p : hasil.data) {
            p.cetakBarisTabel();
        }
        Properti.cetakGarisTabel();
        System.out.printf("Metrik -> Perbandingan: %d | Perpindahan: %d | Waktu: %d ns (%.4f ms)%n",
                hasil.perbandingan, hasil.perpindahan, hasil.waktuNano, hasil.waktuNano / 1_000_000.0);
        tungguEnter();
    }

    // ==================== MENU 3: SEARCHING ====================
    private static void menuSearching() {
        System.out.println("\n--- MENU SEARCHING ---");
        System.out.println("  1. Linear Search - Cari berdasarkan Nama (bisa sebagian kata)");
        System.out.println("  2. Linear Search - Cari berdasarkan Kode Aset");
        System.out.println("  3. Binary Search - Cari berdasarkan Kode Aset");
        System.out.println("  4. Binary Search - Cari berdasarkan Nomor Adegan");
        System.out.println("  0. Kembali");
        int pilih = bacaInt("Pilih metode pencarian: ");

        SearchingAlgorithms.SearchResult res = null;
        switch (pilih) {
            case 1:
                String nama = bacaString("Masukkan kata kunci nama: ");
                if (nama.isEmpty()) {
                    System.out.println("Kata kunci tidak boleh kosong.");
                    return;
                }
                res = SearchingAlgorithms.linearSearchByNama(inventaris, nama);
                break;
            case 2:
                String kodeL = bacaString("Masukkan Kode Aset (misal PRP-013): ");
                res = SearchingAlgorithms.linearSearchByKode(inventaris, kodeL);
                break;
            case 3:
                String kodeB = bacaString("Masukkan Kode Aset (misal PRP-013): ");
                System.out.println("(Data salinan diurutkan otomatis dengan Merge Sort sebelum Binary Search.)");
                res = SearchingAlgorithms.binarySearchByKode(inventaris, kodeB);
                break;
            case 4:
                int adegan = bacaInt("Masukkan Nomor Adegan (misal 117): ");
                System.out.println("(Data salinan diurutkan otomatis dengan Merge Sort sebelum Binary Search.)");
                res = SearchingAlgorithms.binarySearchByAdegan(inventaris, adegan);
                break;
            case 0:
                return;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }

        System.out.println("\n--- JEJAK PENCARIAN (" + res.jumlahLangkah + " langkah) ---");
        for (String log : res.jejak) {
            System.out.println("  " + log);
        }

        if (res.hasil.isEmpty()) {
            System.out.println("\nData tidak ditemukan.");
        } else {
            System.out.println("\nDitemukan " + res.hasil.size() + " data:");
            Properti.cetakHeaderTabel();
            for (Properti p : res.hasil) {
                p.cetakBarisTabel();
            }
            Properti.cetakGarisTabel();
        }
        tungguEnter();
    }

    // ==================== MENU 4: BST ====================
    private static void menuBST() {
        System.out.println("\n--- MENU BINARY SEARCH TREE (KEY: NOMOR ADEGAN) ---");
        System.out.println("Info Pohon -> Jumlah Node: " + bstAdegan.getJumlahNode()
                + " | Tinggi: " + bstAdegan.getTinggi());
        System.out.println("  1. Inorder Traversal (Urutan Adegan Terkecil -> Terbesar)");
        System.out.println("  2. Search Nomor Adegan");
        System.out.println("  3. Cari Predecessor (Properti Adegan Tepat Sebelumnya)");
        System.out.println("  4. Cari Successor (Properti Adegan Tepat Sesudahnya)");
        System.out.println("  5. Visualisasi Struktur Pohon BST");
        System.out.println("  0. Kembali");
        int pilih = bacaInt("Pilih fitur BST: ");

        switch (pilih) {
            case 1:
                System.out.println("\n=== INORDER TRAVERSAL BST ===");
                Properti.cetakHeaderTabel();
                for (Properti p : bstAdegan.inorder()) {
                    p.cetakBarisTabel();
                }
                Properti.cetakGarisTabel();
                tungguEnter();
                break;
            case 2:
                int cari = bacaInt("Masukkan Nomor Adegan yang dicari: ");
                BSTProperti.SearchBSTResult hasil = bstAdegan.search(cari);
                System.out.println("Jejak node yang dikunjungi: " + hasil.jejakAdegan);
                if (hasil.data != null) {
                    System.out.println("\nAset ditemukan:");
                    hasil.data.cetakDetail();
                } else {
                    System.out.println("Nomor adegan " + cari + " tidak ada di dalam BST.");
                }
                tungguEnter();
                break;
            case 3:
                int adgPred = bacaInt("Masukkan Nomor Adegan acuan: ");
                if (!bstAdegan.contains(adgPred)) {
                    System.out.println("Nomor adegan " + adgPred + " tidak ada di dalam BST.");
                } else {
                    Properti pred = bstAdegan.predecessor(adgPred);
                    if (pred != null) {
                        System.out.println("\nPredecessor dari Adegan " + adgPred + " adalah:");
                        pred.cetakDetail();
                    } else {
                        System.out.println("Adegan " + adgPred + " adalah adegan paling awal (tidak punya predecessor).");
                    }
                }
                tungguEnter();
                break;
            case 4:
                int adgSucc = bacaInt("Masukkan Nomor Adegan acuan: ");
                if (!bstAdegan.contains(adgSucc)) {
                    System.out.println("Nomor adegan " + adgSucc + " tidak ada di dalam BST.");
                } else {
                    Properti succ = bstAdegan.successor(adgSucc);
                    if (succ != null) {
                        System.out.println("\nSuccessor dari Adegan " + adgSucc + " adalah:");
                        succ.cetakDetail();
                    } else {
                        System.out.println("Adegan " + adgSucc + " adalah adegan paling akhir (tidak punya successor).");
                    }
                }
                tungguEnter();
                break;
            case 5:
                System.out.println("\n--- VISUALISASI STRUKTUR BST ---");
                bstAdegan.tampilkanVisualPohon();
                tungguEnter();
                break;
            case 0:
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
    }

    // ==================== MENU 5: GREEDY ====================
    private static void menuGreedy() {
        System.out.println("\n--- GREEDY ALGORITHM: OPTIMASI MUATAN VAN LOGISTIK ---");
        System.out.println("Strategi: Greedy 0/1 Knapsack berdasarkan rasio (Prioritas / Bobot) tertinggi.");
        double totalSemuaBerat = 0;
        for (Properti p : inventaris) {
            totalSemuaBerat += p.getBobotKg();
        }
        System.out.printf("Total bobot seluruh inventaris saat ini: %.1f kg%n", totalSemuaBerat);

        double kapasitas = bacaDouble("Masukkan kapasitas maksimal van (kg, contoh 30): ");
        if (kapasitas <= 0) {
            System.out.println("Kapasitas van harus lebih dari 0 kg.");
            return;
        }

        GreedyOptimizer.HasilGreedy hasil = GreedyOptimizer.optimasiMuatanVan(inventaris, kapasitas);

        System.out.println("\n--- PROSES SELEKSI GREEDY ---");
        for (String log : hasil.logLangkah) {
            System.out.println("  " + log);
        }

        System.out.println("\n--- RINGKASAN MUATAN VAN ---");
        System.out.printf("  Kapasitas Maksimal  : %.1f kg%n", hasil.kapasitasMax);
        System.out.printf("  Total Bobot Terisi  : %.1f kg%n", hasil.totalBobot);
        System.out.printf("  Sisa Kapasitas      : %.1f kg%n", hasil.sisaKapasitas);
        System.out.println("  Jumlah Aset Dimuat  : " + hasil.terpilih.size() + " dari " + inventaris.size() + " aset");
        System.out.println("  Total Skor Prioritas: " + hasil.totalPrioritas);
        System.out.println("  Total Nilai Sewa    : " + Properti.formatRupiah(hasil.totalBiaya));
        tungguEnter();
    }

    // ==================== MENU 6: HUFFMAN CODING ====================
    private static void menuHuffman() {
        System.out.println("\n--- HUFFMAN CODING: KOMPRESI DATA CUE SHEET / CATATAN ---");
        System.out.println("  1. Kompresi Seluruh Cue Sheet Inventaris (" + inventaris.size() + " aset)");
        System.out.println("  2. Kompresi Data & Catatan Satu Properti");
        System.out.println("  3. Kompresi Teks Bebas (Demo Manual)");
        System.out.println("  0. Kembali");
        int pilih = bacaInt("Pilih sumber teks: ");

        String teks;
        switch (pilih) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < inventaris.size(); i++) {
                    sb.append(inventaris.get(i).toCueSheetLine());
                    if (i < inventaris.size() - 1) {
                        sb.append('\n');
                    }
                }
                teks = sb.toString();
                System.out.println("\nCue sheet gabungan disiapkan (" + teks.length() + " karakter).");
                break;
            case 2:
                String kode = bacaString("Masukkan Kode Aset (misal PRP-007): ");
                SearchingAlgorithms.SearchResult res = SearchingAlgorithms.linearSearchByKode(inventaris, kode);
                if (res.hasil.isEmpty()) {
                    System.out.println("Aset tidak ditemukan.");
                    return;
                }
                teks = res.hasil.get(0).toCueSheetLine();
                System.out.println("\nTeks asli: " + teks);
                break;
            case 3:
                teks = bacaString("Masukkan teks untuk dikompresi: ");
                if (teks.isEmpty()) {
                    System.out.println("Teks tidak boleh kosong.");
                    return;
                }
                break;
            case 0:
                return;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }

        HuffmanCoding.HasilHuffman hasil = HuffmanCoding.kompres(teks);
        HuffmanCoding.cetakLaporan(hasil);
        tungguEnter();
    }

    // ==================== MENU 7: GRAPH ====================
    private static void menuGraph() {
        System.out.println("\n--- MENU GRAPH DISTRIBUSI LOKASI SYUTING ---");
        System.out.println("  1. Tampilkan Peta Jaringan Rute (Adjacency List)");
        System.out.println("  2. Cari Rute Terpendek (Dijkstra)");
        System.out.println("  3. Traversal BFS dari Lokasi Tertentu");
        System.out.println("  0. Kembali");
        int pilih = bacaInt("Pilih submenu: ");

        switch (pilih) {
            case 1:
                graphLokasi.tampilkanAdjacencyList();
                tungguEnter();
                break;
            case 2:
                System.out.println("\nDaftar Lokasi:");
                graphLokasi.tampilkanDaftarLokasi();
                int asal = bacaInt("Pilih indeks lokasi asal: ");
                int tujuan = bacaInt("Pilih indeks lokasi tujuan: ");
                graphLokasi.cariRuteTerpendek(asal, tujuan);
                tungguEnter();
                break;
            case 3:
                System.out.println("\nDaftar Lokasi:");
                graphLokasi.tampilkanDaftarLokasi();
                int mulai = bacaInt("Pilih indeks lokasi awal BFS: ");
                graphLokasi.bfs(mulai);
                tungguEnter();
                break;
            case 0:
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
    }

    // ==================== HELPER INPUT ====================
    private static String bacaString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat.");
            }
        }
    }

    private static double bacaDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka (contoh: 30 atau 25.5).");
            }
        }
    }

    private static void tungguEnter() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        scanner.nextLine();
    }
}
