# Sistem Inventaris Properti & Kostum Studio Film / Teater

Project Algoritma dan Pemrograman — program konsol berbasis menu menggunakan **Java (JDK 8+)**.

Program ini mengelola inventaris properti, kostum, aksesori, dan set untuk produksi film/teater, sekaligus menerapkan algoritma yang dipelajari di mata kuliah: Sorting, Searching, Binary Search Tree, Greedy, Huffman Coding, dan Graph (rute distribusi antar-lokasi syuting).

## Anggota Kelompok

| Nama | NIM |
|------|-----|
| Muh. Farrell Fawwaz A | 202510370110283 |
|Rafian Dwijaya Putra  | 202510370110309 |
| Muhammad Rajendra Alfaruq | 202510370110314 |
| Fathih Imola Satria | 202510370110319 |

Kelas: Algoritma Pemrograman C/G 2026-2027

Video presentasi & demo: (link YouTube)

## Fitur dan Algoritma

| No | Menu | Algoritma / Struktur Data | Keterangan |
|----|------|---------------------------|------------|
| 1 | Kelola Data Inventaris | ArrayList | Tampilkan semua aset, lihat detail & catatan, tambah data baru |
| 2 | Sorting | **Merge Sort** dan **Quick Sort** (manual) | Urut berdasarkan nomor adegan, bobot, biaya sewa, prioritas, nama, atau kode; ascending/descending; menampilkan jumlah perbandingan, perpindahan, dan waktu |
| 3 | Searching | **Linear Search** dan **Binary Search** | Cari berdasarkan nama (sebagian kata), kode aset, atau nomor adegan; menampilkan jejak iterasi. Binary Search mengurutkan data dengan Merge Sort terlebih dahulu |
| 4 | Binary Search Tree | BST berdasarkan nomor adegan | **Search**, **Inorder**, **Predecessor**, **Successor**, serta visualisasi pohon |
| 5 | Greedy Algorithm | Greedy 0/1 Knapsack | Memilih aset untuk muatan van berdasarkan rasio prioritas per bobot tertinggi dengan batas kapasitas (kg) |
| 6 | Huffman Coding | Pohon Huffman | Hitung frekuensi, bentuk pohon, tabel kode, encoding, verifikasi decoding, dan statistik kompresi |
| 7 | Graph Distribusi | Adjacency List, BFS, Dijkstra | Rute antar-lokasi syuting dan jalur terpendek |

Catatan: algoritma sorting dibuat sendiri tanpa fungsi sorting bawaan Java (`Collections.sort`, `Arrays.sort`, dan sejenisnya). `PriorityQueue` hanya dipakai sebagai antrian prioritas pada Huffman dan Dijkstra.

## Data

- **22 data aset** dummy (kode `PRP-001` sampai `PRP-022`) dibuat sendiri, sehingga tidak ada sumber dataset eksternal.
- Setiap aset memiliki kode, nama, kategori, nomor adegan, bobot (kg), biaya sewa, prioritas, kondisi, dan catatan.
- **7 lokasi syuting** dengan 11 jalur (jarak dalam km) untuk menu Graph.

## Struktur File

```
.
├── README.md
├── Screenshots/              # Screenshot hasil pengujian
└── StudioInventaris/
    ├── Main.java                 # Program utama & menu konsol
    ├── Properti.java             # Model data aset & format tampilan
    ├── DataDummy.java            # 22 data inventaris + peta 7 lokasi syuting
    ├── SortingAlgorithms.java    # Merge Sort & Quick Sort manual (dengan metrik)
    ├── SearchingAlgorithms.java  # Linear Search & Binary Search (dengan jejak iterasi)
    ├── BSTProperti.java          # BST: Search, Inorder, Predecessor, Successor
    ├── GreedyOptimizer.java      # Greedy Knapsack untuk muatan van
    ├── HuffmanCoding.java        # Pohon Huffman, encoding, decoding, statistik
    ├── GraphDistribusi.java      # Adjacency List, BFS, Dijkstra
    └── README.txt
```

## Cara Menjalankan

Prasyarat: JDK 8 atau lebih baru.

```bash
cd StudioInventaris
javac *.java
java Main
```

## Menu Utama

```
1. Kelola & Tampilkan Data Inventaris
2. Sorting Properti (Merge Sort & Quick Sort)
3. Searching Properti (Linear Search & Binary Search)
4. Binary Search Tree (BST) - Berdasarkan Nomor Adegan
5. Greedy Algorithm - Optimasi Muatan Van Logistik
6. Huffman Coding - Kompresi Data Cue Sheet / Catatan
7. Graph Distribusi - Rute Antar-Lokasi Syuting
0. Keluar
```

## Skenario Uji Coba Cepat

| Menu | Skenario | Hasil yang diharapkan |
|------|----------|-----------------------|
| Sorting | Bandingkan Merge Sort vs Quick Sort (kriteria Bobot, Ascending) | Data terurut sama; metrik perbandingan, perpindahan, dan waktu ditampilkan |
| Searching | Cari `PRP-013` dengan Linear dan Binary Search | Aset ditemukan; jumlah langkah Binary lebih sedikit |
| BST | Adegan 122 (root), 101 (tanpa predecessor), 156 (tanpa successor), dan visualisasi | Predecessor/successor sesuai urutan inorder; `null` ditangani dengan pesan |
| Greedy | Kapasitas van 30 kg (total inventaris 106,3 kg) | Muatan terpilih 27,2 kg dengan total prioritas 109 |
| Huffman | Opsi 2 dengan `PRP-007`, atau opsi 1 untuk seluruh cue sheet | Tabel kode, hasil encoding, dan verifikasi decoding VALID |
| Graph | Dijkstra dari 0 (Gudang Studio Utama) ke 5 (Pelabuhan Dermaga) | Total jarak 9,5 km |

## Kompleksitas Singkat

| Algoritma | Waktu |
|-----------|-------|
| Merge Sort | O(n log n) |
| Quick Sort | rata-rata O(n log n), terburuk O(n²) |
| Linear Search | O(n) |
| Binary Search | O(log n) (setelah data terurut) |
| BST Search / Predecessor / Successor | rata-rata O(log n), terburuk O(n) |
| Greedy Knapsack | O(n²) karena insertion sort manual pada rasio |
| Huffman Coding | O(n log n) |
| Dijkstra | O((V + E) log V) |

## Screenshot

Screenshot hasil pengujian disimpan di folder `Screenshots/`.

| No | Menu | Screenshot |
|----|------|------------|
| 1 | Menu utama | ![Menu](Screenshots/Menu.png) |
| 2 | Data inventaris | ![Data](Screenshots/Data.png) |
| 3 | Merge Sort (Ascending) | ![Merge Sort](Screenshots/MergeSortASC.png) |
| 4 | Quick Sort (Descending) | ![Quick Sort](Screenshots/QuickSortDSC.png) |
| 5 | Linear Search | ![Linear Search](Screenshots/LinearSearch.png) |
| 6 | Binary Search | ![Binary Search](Screenshots/BinarySearch.png) |
| 7 | BST: Search | ![Search BST](Screenshots/SearchBST.png) |
| 8 | BST: Traversal (Inorder, Predecessor, Successor) | ![Traversal BST](Screenshots/TraversalBST.png) |
| 9 | BST: Visualisasi pohon | ![Visualisasi BST](Screenshots/VIsualisasiBST.png) |
| 10 | Greedy: muatan van | ![Greedy](Screenshots/Greedy.png) |
| 11 | Huffman Coding | ![Huffman Coding](Screenshots/HuffmanCoding.png) |
| 12 | Graph | ![Graph](Screenshots/Graph.png) |
