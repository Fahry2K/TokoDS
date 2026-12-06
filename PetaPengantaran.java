// Dikerjakan: Anggota 6 -> MATERI GRAF (adjacency matrix, 6 node hardcode)
// Node 0 = Toko, 1..5 = rumah pelanggan. Bobot = jarak (km). 0 = tidak ada jalan.
public class PetaPengantaran {
    private int n = 6;
    private int[][] matrix = new int[6][6];
    private String[] nama = {"Toko", "Budi", "Siti", "Andi", "Dewi", "Rudi"};

    public PetaPengantaran() {
        tambahJalan(0, 1, 4);
        tambahJalan(0, 2, 2);
        tambahJalan(1, 2, 1);
        tambahJalan(1, 3, 5);
        tambahJalan(2, 3, 8);
        tambahJalan(2, 4, 10);
        tambahJalan(3, 4, 2);
        tambahJalan(3, 5, 6);
        tambahJalan(4, 5, 3);
    }

    private void tambahJalan(int a, int b, int jarak) {
        matrix[a][b] = jarak;
        matrix[b][a] = jarak; // graf tidak berarah
    }

    public String getNama(int i) { return nama[i]; }
    public int getJumlahNode() { return n; }

    public void tampilMatrix() {
        System.out.print("        ");
        for (int j = 0; j < n; j++) System.out.printf("%-6s", nama[j]);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8s", nama[i]);
            for (int j = 0; j < n; j++) System.out.printf("%-6d", matrix[i][j]);
            System.out.println();
        }
    }

    public void bfs(int awal) { /* TODO: pakai queue array sederhana */ }
    public void dfs(int awal) { /* TODO: rekursif + array visited */ }
    public void prim() { /* TODO: mulai dari node 0, cetak sisi + total jarak */ }
    public void kruskal() { /* TODO: urutkan sisi (Sorter.urutkanInt) + cek siklus (union-find sederhana) */ }
}
