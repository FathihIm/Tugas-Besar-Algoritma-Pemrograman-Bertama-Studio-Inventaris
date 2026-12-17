import java.util.ArrayList;
import java.util.List;

public class SearchingAlgorithms {

    public static class SearchResult {
        public final List<Properti> hasil;
        public final int jumlahLangkah;
        public final List<String> jejak;

        public SearchResult(List<Properti> hasil, int jumlahLangkah, List<String> jejak) {
            this.hasil = hasil;
            this.jumlahLangkah = jumlahLangkah;
            this.jejak = jejak;
        }
    }

    // ==================== 1. LINEAR SEARCH (Nama - partial match) ====================
    public static SearchResult linearSearchByNama(List<Properti> data, String keyword) {
        List<Properti> hasil = new ArrayList<>();
        List<String> jejak = new ArrayList<>();
        String kataKunci = keyword.toLowerCase().trim();
        int langkah = 0;

        for (int i = 0; i < data.size(); i++) {
            langkah++;
            Properti item = data.get(i);
            if (item.getNama().toLowerCase().contains(kataKunci)) {
                hasil.add(item);
                jejak.add("Indeks " + i + ": COCOK -> " + item.getKodeAset() + " (" + item.getNama() + ")");
            }
        }
        return new SearchResult(hasil, langkah, jejak);
    }

    // ==================== 1b. LINEAR SEARCH (Kode Aset) ====================
    public static SearchResult linearSearchByKode(List<Properti> data, String kode) {
        List<Properti> hasil = new ArrayList<>();
        List<String> jejak = new ArrayList<>();
        String target = kode.trim();
        int langkah = 0;

        for (int i = 0; i < data.size(); i++) {
            langkah++;
            Properti item = data.get(i);
            jejak.add("Indeks " + i + ": Cek " + item.getKodeAset());
            if (item.getKodeAset().equalsIgnoreCase(target)) {
                hasil.add(item);
                break;
            }
        }
        return new SearchResult(hasil, langkah, jejak);
    }

    // ==================== 2. BINARY SEARCH (Kode Aset) ====================
    public static SearchResult binarySearchByKode(List<Properti> data, String kode) {
        SortingAlgorithms.SortResult sorted = SortingAlgorithms.mergeSort(data, "kode", true);
        List<Properti> arr = sorted.data;
        List<Properti> hasil = new ArrayList<>();
        List<String> jejak = new ArrayList<>();

        String target = kode.trim();
        int low = 0;
        int high = arr.size() - 1;
        int langkah = 0;

        while (low <= high) {
            langkah++;
            int mid = low + (high - low) / 2;
            Properti tengah = arr.get(mid);
            int cmp = target.compareToIgnoreCase(tengah.getKodeAset());

            jejak.add("Iterasi " + langkah + " [low=" + low + ", mid=" + mid + ", high=" + high
                    + "] -> Bandingkan dengan " + tengah.getKodeAset());

            if (cmp == 0) {
                hasil.add(tengah);
                break;
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new SearchResult(hasil, langkah, jejak);
    }

    // ==================== 2b. BINARY SEARCH (Nomor Adegan) ====================
    public static SearchResult binarySearchByAdegan(List<Properti> data, int nomorAdegan) {
        SortingAlgorithms.SortResult sorted = SortingAlgorithms.mergeSort(data, "adegan", true);
        List<Properti> arr = sorted.data;
        List<Properti> hasil = new ArrayList<>();
        List<String> jejak = new ArrayList<>();

        int low = 0;
        int high = arr.size() - 1;
        int langkah = 0;

        while (low <= high) {
            langkah++;
            int mid = low + (high - low) / 2;
            Properti tengah = arr.get(mid);

            jejak.add("Iterasi " + langkah + " [low=" + low + ", mid=" + mid + ", high=" + high
                    + "] -> Bandingkan dengan Adegan " + tengah.getNomorAdegan());

            if (nomorAdegan == tengah.getNomorAdegan()) {
                hasil.add(tengah);
                break;
            } else if (nomorAdegan < tengah.getNomorAdegan()) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new SearchResult(hasil, langkah, jejak);
    }
}
