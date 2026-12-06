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
        int kiri = 0;
        int kanan = a.length - 1;

        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;

            if (a[tengah].getKode() == kode) {
                return tengah;
            } else if (a[tengah].getKode() < kode) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return -1;
    }

    public static int sequentialSearchNama(Produk[] a, String nama) {
        for (int i = 0; i < a.length; i++) {
            if (a[i].getNama().equalsIgnoreCase(nama)) return i;
        }
        return -1;
    }
}