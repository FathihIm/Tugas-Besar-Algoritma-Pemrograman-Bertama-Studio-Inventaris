import java.util.ArrayList;
import java.util.List;

public class SortingAlgorithms {

    public static class SortResult {
        public final List<Properti> data;
        public final long perbandingan;
        public final long perpindahan;
        public final long waktuNano;
        public final String namaAlgoritma;

        public SortResult(List<Properti> data, long perbandingan, long perpindahan,
                          long waktuNano, String namaAlgoritma) {
            this.data = data;
            this.perbandingan = perbandingan;
            this.perpindahan = perpindahan;
            this.waktuNano = waktuNano;
            this.namaAlgoritma = namaAlgoritma;
        }
    }

    private static class Metrik {
        long perbandingan = 0;
        long perpindahan = 0;
    }

    public static int compare(Properti a, Properti b, String kriteria) {
        switch (kriteria.toLowerCase()) {
            case "kode":
                return a.getKodeAset().compareToIgnoreCase(b.getKodeAset());
            case "nama":
                return a.getNama().compareToIgnoreCase(b.getNama());
            case "adegan":
                return Integer.compare(a.getNomorAdegan(), b.getNomorAdegan());
            case "bobot":
                return Double.compare(a.getBobotKg(), b.getBobotKg());
            case "biaya":
                return Integer.compare(a.getBiayaSewa(), b.getBiayaSewa());
            case "prioritas":
                return Integer.compare(a.getPrioritas(), b.getPrioritas());
            case "rasio":
                return Double.compare(a.getRasioPrioritas(), b.getRasioPrioritas());
            default:
                return Integer.compare(a.getNomorAdegan(), b.getNomorAdegan());
        }
    }

    private static int compareDenganArah(Properti a, Properti b, String kriteria, boolean ascending) {
        int hasil = compare(a, b, kriteria);
        return ascending ? hasil : -hasil;
    }

    // ==================== 1. MERGE SORT ====================
    public static SortResult mergeSort(List<Properti> sumber, String kriteria, boolean ascending) {
        List<Properti> salinan = new ArrayList<>(sumber);
        Metrik metrik = new Metrik();

        long mulai = System.nanoTime();
        if (salinan.size() > 1) {
            Properti[] temp = new Properti[salinan.size()];
            mergeSortRekursif(salinan, temp, 0, salinan.size() - 1, kriteria, ascending, metrik);
        }
        long selesai = System.nanoTime();

        return new SortResult(salinan, metrik.perbandingan, metrik.perpindahan, selesai - mulai, "Merge Sort");
    }

    private static void mergeSortRekursif(List<Properti> arr, Properti[] temp, int left, int right,
                                          String kriteria, boolean ascending, Metrik metrik) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortRekursif(arr, temp, left, mid, kriteria, ascending, metrik);
        mergeSortRekursif(arr, temp, mid + 1, right, kriteria, ascending, metrik);
        merge(arr, temp, left, mid, right, kriteria, ascending, metrik);
    }

    private static void merge(List<Properti> arr, Properti[] temp, int left, int mid, int right,
                              String kriteria, boolean ascending, Metrik metrik) {
        for (int k = left; k <= right; k++) {
            temp[k] = arr.get(k);
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            metrik.perbandingan++;
            if (compareDenganArah(temp[i], temp[j], kriteria, ascending) <= 0) {
                arr.set(k++, temp[i++]);
            } else {
                arr.set(k++, temp[j++]);
            }
            metrik.perpindahan++;
        }

        while (i <= mid) {
            arr.set(k++, temp[i++]);
            metrik.perpindahan++;
        }

        while (j <= right) {
            arr.set(k++, temp[j++]);
            metrik.perpindahan++;
        }
    }

    // ==================== 2. QUICK SORT ====================
    public static SortResult quickSort(List<Properti> sumber, String kriteria, boolean ascending) {
        List<Properti> salinan = new ArrayList<>(sumber);
        Metrik metrik = new Metrik();

        long mulai = System.nanoTime();
        if (salinan.size() > 1) {
            quickSortRekursif(salinan, 0, salinan.size() - 1, kriteria, ascending, metrik);
        }
        long selesai = System.nanoTime();

        return new SortResult(salinan, metrik.perbandingan, metrik.perpindahan, selesai - mulai, "Quick Sort");
    }

    private static void quickSortRekursif(List<Properti> arr, int low, int high,
                                          String kriteria, boolean ascending, Metrik metrik) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(arr, low, high, kriteria, ascending, metrik);
        quickSortRekursif(arr, low, pivotIndex - 1, kriteria, ascending, metrik);
        quickSortRekursif(arr, pivotIndex + 1, high, kriteria, ascending, metrik);
    }

    private static int partition(List<Properti> arr, int low, int high,
                                 String kriteria, boolean ascending, Metrik metrik) {
        // Pilih elemen tengah sebagai pivot agar stabil pada data yang sudah terurut
        int mid = low + (high - low) / 2;
        swap(arr, mid, high, metrik);
        Properti pivot = arr.get(high);

        int i = low - 1;
        for (int j = low; j < high; j++) {
            metrik.perbandingan++;
            if (compareDenganArah(arr.get(j), pivot, kriteria, ascending) <= 0) {
                i++;
                swap(arr, i, j, metrik);
            }
        }
        swap(arr, i + 1, high, metrik);
        return i + 1;
    }

    private static void swap(List<Properti> arr, int i, int j, Metrik metrik) {
        if (i == j) {
            return;
        }
        Properti sementara = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, sementara);
        metrik.perpindahan++;
    }
}
