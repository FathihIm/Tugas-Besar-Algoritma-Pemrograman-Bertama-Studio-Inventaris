import java.util.ArrayList;
import java.util.List;

public class GreedyOptimizer {

    public static class HasilGreedy {
        public final List<Properti> terpilih = new ArrayList<>();
        public final List<Properti> ditolak = new ArrayList<>();
        public final List<String> logLangkah = new ArrayList<>();
        public double kapasitasMax;
        public double totalBobot;
        public double sisaKapasitas;
        public int totalPrioritas;
        public int totalBiaya;
    }

    // Insertion sort manual (tanpa fungsi sorting bawaan Java)
    private static List<Properti> urutkanByRasioGreedy(List<Properti> sumber) {
        List<Properti> list = new ArrayList<>(sumber);
        for (int i = 1; i < list.size(); i++) {
            Properti kunci = list.get(i);
            int j = i - 1;
            while (j >= 0 && lebihPrioritasGreedy(kunci, list.get(j))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, kunci);
        }
        return list;
    }

    // Tie-breaker: rasio tertinggi -> prioritas tertinggi -> bobot paling ringan
    private static boolean lebihPrioritasGreedy(Properti a, Properti b) {
        int cmpRasio = Double.compare(a.getRasioPrioritas(), b.getRasioPrioritas());
        if (cmpRasio != 0) {
            return cmpRasio > 0;
        }
        int cmpPrio = Integer.compare(a.getPrioritas(), b.getPrioritas());
        if (cmpPrio != 0) {
            return cmpPrio > 0;
        }
        return Double.compare(a.getBobotKg(), b.getBobotKg()) < 0;
    }

    public static HasilGreedy optimasiMuatanVan(List<Properti> data, double kapasitasMaxKg) {
        HasilGreedy hasil = new HasilGreedy();
        hasil.kapasitasMax = kapasitasMaxKg;
        hasil.sisaKapasitas = kapasitasMaxKg;

        List<Properti> kandidat = urutkanByRasioGreedy(data);
        final double EPS = 1e-9;

        for (Properti item : kandidat) {
            if (hasil.totalBobot + item.getBobotKg() <= kapasitasMaxKg + EPS) {
                hasil.terpilih.add(item);
                hasil.totalBobot += item.getBobotKg();
                hasil.totalPrioritas += item.getPrioritas();
                hasil.totalBiaya += item.getBiayaSewa();
                hasil.sisaKapasitas = Math.max(0.0, kapasitasMaxKg - hasil.totalBobot);
                hasil.logLangkah.add(String.format(
                        "[MUAT]  %s | %-29s | %.1f kg | Prio %2d | Rasio %5.2f | Sisa: %.1f kg",
                        item.getKodeAset(), item.getNama(), item.getBobotKg(),
                        item.getPrioritas(), item.getRasioPrioritas(), hasil.sisaKapasitas));
            } else {
                hasil.ditolak.add(item);
                hasil.logLangkah.add(String.format(
                        "[LEWAT] %s | %-29s | %.1f kg | Prio %2d | Rasio %5.2f | Melebihi sisa %.1f kg",
                        item.getKodeAset(), item.getNama(), item.getBobotKg(),
                        item.getPrioritas(), item.getRasioPrioritas(), hasil.sisaKapasitas));
            }
        }
        return hasil;
    }
}
