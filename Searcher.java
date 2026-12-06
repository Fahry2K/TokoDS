// Dikerjakan: Anggota 2 -> MATERI SEARCHING
public class Searcher {
    // Mengembalikan index, atau -1 jika tidak ketemu
    public static int sequentialSearchKode(Produk[] a, int kode) {
        for (int i = 0; i < a.length; i++) {
            if (a[i].getKode() == kode) return i;
        }
        return -1;
    }

    // Array HARUS sudah urut berdasarkan kode
    public static int binarySearchKode(Produk[] a, int kode) {
        // TODO
        return -1;
    }

    public static int sequentialSearchNama(Produk[] a, String nama) {
        // TODO (pakai equalsIgnoreCase)
        return -1;
    }
}
