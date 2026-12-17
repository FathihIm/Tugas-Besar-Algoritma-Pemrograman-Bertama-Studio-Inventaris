import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class GraphDistribusi {

    private static class Edge {
        final int tujuan;
        final double jarakKm;

        Edge(int tujuan, double jarakKm) {
            this.tujuan = tujuan;
            this.jarakKm = jarakKm;
        }
    }

    private static class NodeJarak implements Comparable<NodeJarak> {
        final int indeks;
        final double jarak;

        NodeJarak(int indeks, double jarak) {
            this.indeks = indeks;
            this.jarak = jarak;
        }

        @Override
        public int compareTo(NodeJarak other) {
            return Double.compare(this.jarak, other.jarak);
        }
    }

    private final List<String> namaLokasi = new ArrayList<>();
    private final List<List<Edge>> adjList = new ArrayList<>();

    public void tambahLokasi(String nama) {
        namaLokasi.add(nama);
        adjList.add(new ArrayList<Edge>());
    }

    public void tambahJalur(int asal, int tujuan, double jarakKm) {
        adjList.get(asal).add(new Edge(tujuan, jarakKm));
        adjList.get(tujuan).add(new Edge(asal, jarakKm));
    }

    public List<String> getDaftarLokasi() {
        return namaLokasi;
    }

    public void tampilkanDaftarLokasi() {
        for (int i = 0; i < namaLokasi.size(); i++) {
            System.out.println("  [" + i + "] " + namaLokasi.get(i));
        }
    }

    public void tampilkanAdjacencyList() {
        System.out.println("\n--- PETA JARINGAN RUTE DISTRIBUSI LOKASI SYUTING ---");
        for (int i = 0; i < namaLokasi.size(); i++) {
            System.out.print("  [" + i + "] " + namaLokasi.get(i) + " -> ");
            List<Edge> edges = adjList.get(i);
            for (int j = 0; j < edges.size(); j++) {
                Edge e = edges.get(j);
                System.out.printf("%s (%.1f km)", namaLokasi.get(e.tujuan), e.jarakKm);
                if (j < edges.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    public void bfs(int indeksMulai) {
        if (indeksMulai < 0 || indeksMulai >= namaLokasi.size()) {
            System.out.println("Indeks lokasi tidak valid.");
            return;
        }
        boolean[] visited = new boolean[namaLokasi.size()];
        int[] hop = new int[namaLokasi.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[indeksMulai] = true;
        hop[indeksMulai] = 0;
        queue.add(indeksMulai);

        System.out.println("\n--- TRAVERSAL BFS DARI: " + namaLokasi.get(indeksMulai) + " ---");
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            System.out.println("  - " + namaLokasi.get(curr) + " (jarak " + hop[curr] + " transit)");
            for (Edge e : adjList.get(curr)) {
                if (!visited[e.tujuan]) {
                    visited[e.tujuan] = true;
                    hop[e.tujuan] = hop[curr] + 1;
                    queue.add(e.tujuan);
                }
            }
        }
    }

    public void cariRuteTerpendek(int asal, int tujuan) {
        int n = namaLokasi.size();
        if (asal < 0 || asal >= n || tujuan < 0 || tujuan >= n) {
            System.out.println("Indeks lokasi asal/tujuan tidak valid.");
            return;
        }

        double[] dist = new double[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Double.POSITIVE_INFINITY;
            prev[i] = -1;
        }
        dist[asal] = 0.0;

        PriorityQueue<NodeJarak> pq = new PriorityQueue<>();
        pq.add(new NodeJarak(asal, 0.0));

        while (!pq.isEmpty()) {
            NodeJarak current = pq.poll();
            int u = current.indeks;
            if (visited[u]) {
                continue;
            }
            visited[u] = true;
            if (u == tujuan) {
                break;
            }

            for (Edge e : adjList.get(u)) {
                if (!visited[e.tujuan] && dist[u] + e.jarakKm < dist[e.tujuan]) {
                    dist[e.tujuan] = dist[u] + e.jarakKm;
                    prev[e.tujuan] = u;
                    pq.add(new NodeJarak(e.tujuan, dist[e.tujuan]));
                }
            }
        }

        System.out.println("\n--- RUTE TERPENDEK (DIJKSTRA) ---");
        if (Double.isInfinite(dist[tujuan])) {
            System.out.println("Tidak ada jalur yang menghubungkan kedua lokasi.");
            return;
        }

        List<Integer> jalur = new ArrayList<>();
        for (int v = tujuan; v != -1; v = prev[v]) {
            jalur.add(v);
        }
        // Balik urutan jalur secara manual
        for (int i = 0, j = jalur.size() - 1; i < j; i++, j--) {
            int tmp = jalur.get(i);
            jalur.set(i, jalur.get(j));
            jalur.set(j, tmp);
        }

        System.out.print("  Jalur       : ");
        for (int i = 0; i < jalur.size(); i++) {
            System.out.print(namaLokasi.get(jalur.get(i)));
            if (i < jalur.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.printf("%n  Total Jarak : %.1f km%n", dist[tujuan]);
    }
}
