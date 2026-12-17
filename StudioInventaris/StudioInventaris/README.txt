SISTEM INVENTARIS PROPERTI & KOSTUM STUDIO FILM / TEATER
Project Algoritma dan Pemrograman (Java, JDK 8+)

CARA COMPILE & JALANKAN:
1. Ekstrak folder StudioInventaris.
2. Buka terminal/CMD di dalam folder StudioInventaris.
3. Jalankan perintah:
       javac *.java
       java Main

DAFTAR FILE:
- Properti.java             : Model data aset properti/kostum & format tampilan
- DataDummy.java            : 22 data dummy inventaris + peta 7 lokasi syuting
- SortingAlgorithms.java    : Merge Sort & Quick Sort manual (dengan metrik)
- SearchingAlgorithms.java  : Linear Search & Binary Search (dengan jejak iterasi)
- BSTProperti.java          : BST berdasarkan nomor adegan (Search, Inorder, Predecessor, Successor)
- GreedyOptimizer.java      : Greedy 0/1 Knapsack (rasio prioritas/bobot) untuk muatan van
- HuffmanCoding.java        : Pohon Huffman, tabel kode, encoding, verifikasi decoding, statistik
- GraphDistribusi.java      : Adjacency List, BFS, dan Dijkstra rute antar-lokasi syuting
- Main.java                 : Program utama berbasis menu konsol

SKENARIO UJI COBA CEPAT:
- Sorting  : Bandingkan Merge Sort vs Quick Sort (kriteria Bobot, Ascending)
- Searching: Bandingkan Linear Search vs Binary Search untuk PRP-013 atau Adegan 117
- BST      : Cek Adegan 122 (root), 101 (tanpa predecessor), 156 (tanpa successor), & visualisasi
- Greedy   : Masukkan kapasitas van 30 kg (dari total 106,3 kg)
- Huffman  : Uji opsi 2 (PRP-007) untuk pohon lengkap atau opsi 1 untuk seluruh cue sheet
- Graph    : Rute Dijkstra dari 0 (Gudang Studio Utama) ke 5 (Pelabuhan Dermaga) -> 9,5 km
