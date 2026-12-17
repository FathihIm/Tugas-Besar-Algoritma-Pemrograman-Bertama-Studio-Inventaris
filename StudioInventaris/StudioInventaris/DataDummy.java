import java.util.ArrayList;
import java.util.List;

public class DataDummy {

    public static List<Properti> buatDaftarProperti() {
        List<Properti> list = new ArrayList<>();

        list.add(new Properti("PRP-001", "Jubah Bangsawan Beludru", "Kostum", 122,
                3.2, 850000, 9, "Baik", "Kancing emas asli cadangan 2 di saku dalam"));
        list.add(new Properti("PRP-002", "Pedang Anggar Antik", "Properti", 111,
                1.8, 1200000, 10, "Baik", "Bilah tumpul aman adegan duel utama"));
        list.add(new Properti("PRP-003", "Mesin Tik Retro 1950", "Properti", 137,
                6.5, 650000, 7, "Perlu Cek", "Pita tinta hitam baru terpasang di gudang"));
        list.add(new Properti("PRP-004", "Gaun Pesta Sutra Merah", "Kostum", 105,
                1.5, 950000, 9, "Baik", "Bungkus plastik anti debu gantung vertikal"));
        list.add(new Properti("PRP-005", "Lentera Minyak Kuningan", "Properti", 117,
                2.0, 400000, 8, "Baik", "Gunakan lampu LED hangat pengganti api"));
        list.add(new Properti("PRP-006", "Koper Kulit Vintage", "Properti", 131,
                4.0, 350000, 6, "Baik", "Sudut kiri lecet wajar efek era klasik"));
        list.add(new Properti("PRP-007", "Mahkota Teater Berlian Palsu", "Aksesori", 146,
                0.6, 750000, 10, "Rapuh", "Simpan dalam kotak beludru berlapis busa"));
        list.add(new Properti("PRP-008", "Topi Fedora Detektif", "Kostum", 101,
                0.4, 200000, 7, "Baik", "Ukuran lingkar kepala 58 cm warna abu"));
        list.add(new Properti("PRP-009", "Cermin Berbingkai Emas", "Set", 107,
                12.0, 1100000, 8, "Rapuh", "Permukaan dilapisi stiker buram anti pantul"));
        list.add(new Properti("PRP-010", "Radio Tabung Kayu Klasik", "Properti", 113,
                5.2, 550000, 6, "Baik", "Kabel power sudah dilepas untuk keamanan"));
        list.add(new Properti("PRP-011", "Jas Militer Tahun 1940", "Kostum", 119,
                2.8, 780000, 8, "Baik", "Termasuk sabuk kulit dan lencana pangkat"));
        list.add(new Properti("PRP-012", "Patung Dada Marmer Tiruan", "Set", 125,
                14.5, 900000, 5, "Rapuh", "Bahan resin berat butuh dua kru angkat"));
        list.add(new Properti("PRP-013", "Gramofon Corong Tembaga", "Properti", 134,
                8.4, 1350000, 9, "Rapuh", "Corong dilepas terpisah saat masuk van"));
        list.add(new Properti("PRP-014", "Seragam Masinis Kereta", "Kostum", 140,
                2.3, 480000, 7, "Baik", "Lengkap topi pet dan peluit logam kecil"));
        list.add(new Properti("PRP-015", "Kursi Goyang Kayu Jati", "Set", 149,
                16.0, 600000, 4, "Baik", "Bungkus kain pelindung pada kaki kursi"));
        list.add(new Properti("PRP-016", "Topeng Opera Porselen", "Aksesori", 103,
                0.5, 620000, 9, "Rapuh", "Rentan retak simpan terpisah dari besi"));
        list.add(new Properti("PRP-017", "Teropong Kuningan Klasik", "Aksesori", 109,
                0.9, 300000, 6, "Baik", "Lensa depan dibersihkan kain mikrofiber"));
        list.add(new Properti("PRP-018", "Mantel Wol Panjang Hitam", "Kostum", 115,
                3.5, 520000, 7, "Baik", "Setrika uap sebelum adegan hujan malam"));
        list.add(new Properti("PRP-019", "Peta Gulung Kulit Sintetis", "Properti", 128,
                0.7, 250000, 8, "Baik", "Diikat tali rami masukkan tabung silinder"));
        list.add(new Properti("PRP-020", "Jam Meja Pendulum Mini", "Properti", 143,
                3.0, 460000, 5, "Perlu Cek", "Jarum jam diset manual pukul 11 malam"));
        list.add(new Properti("PRP-021", "Perisai Kayu Abad Pertengahan", "Properti", 152,
                7.5, 820000, 6, "Baik", "Pegangan belakang diperkuat sekrup baja"));
        list.add(new Properti("PRP-022", "Lukisan Kanvas Potret Tua", "Set", 156,
                9.0, 1400000, 8, "Rapuh", "Bungkus bubble wrap ganda dan sudut karton"));

        return list;
    }

    public static GraphDistribusi buatGraphLokasi() {
        GraphDistribusi graph = new GraphDistribusi();

        graph.tambahLokasi("Gudang Studio Utama");   // 0
        graph.tambahLokasi("Set Kota Lama");         // 1
        graph.tambahLokasi("Gedung Teater Pusat");   // 2
        graph.tambahLokasi("Stasiun Kereta Tua");    // 3
        graph.tambahLokasi("Taman Hutan Kota");      // 4
        graph.tambahLokasi("Pelabuhan Dermaga");     // 5
        graph.tambahLokasi("Hotel Heritage");        // 6

        graph.tambahJalur(0, 1, 4.5);
        graph.tambahJalur(0, 2, 3.0);
        graph.tambahJalur(0, 3, 6.0);
        graph.tambahJalur(1, 3, 2.5);
        graph.tambahJalur(1, 4, 5.0);
        graph.tambahJalur(2, 4, 4.0);
        graph.tambahJalur(2, 6, 5.5);
        graph.tambahJalur(3, 5, 3.5);
        graph.tambahJalur(4, 5, 4.5);
        graph.tambahJalur(4, 6, 2.0);
        graph.tambahJalur(5, 6, 6.0);

        return graph;
    }
}
