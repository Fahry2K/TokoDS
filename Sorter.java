// Dikerjakan: Anggota 2 -> MATERI SORTING
// Semua method mengurutkan ARRAY Produk berdasarkan HARGA (naik).
// Tips: boleh tambah versi lain (by nama/kode) setelah yang dasar jalan.
public class Sorter {

    // Fungsi bantu: menukar isi dua posisi di array
    private static void tukar(Produk[] a, int i, int j) {
        Produk temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    // ---------- BUBBLE SORT ----------
    // Bandingkan pasangan bersebelahan, tukar kalau salah urutan.
    public static void bubbleSort(Produk[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaTukar = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j].getHarga() > a[j + 1].getHarga()) {
                    tukar(a, j, j + 1);
                    adaTukar = true;
                }
            }
            if (!adaTukar) break; // sudah urut, berhenti lebih awal
        }
    }

    // ---------- INSERTION SORT ----------
    // Ambil satu elemen, sisipkan ke posisi yang tepat di bagian kiri yang sudah urut.
    public static void insertionSort(Produk[] a) {
        for (int i = 1; i < a.length; i++) {
            Produk kunci = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].getHarga() > kunci.getHarga()) {
                a[j + 1] = a[j]; // geser ke kanan
                j--;
            }
            a[j + 1] = kunci;
        }
    }

    // ---------- SELECTION SORT ----------
    // Cari elemen terkecil di sisa array, taruh di posisi paling depan.
    public static void selectionSort(Produk[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j].getHarga() < a[min].getHarga()) {
                    min = j;
                }
            }
            if (min != i) tukar(a, i, min);
        }
    }

    // ---------- SHELL SORT ----------
    // Insertion sort dengan lompatan (gap) yang makin mengecil.
    public static void shellSort(Produk[] a) {
        int n = a.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Produk temp = a[i];
                int j = i;
                while (j >= gap && a[j - gap].getHarga() > temp.getHarga()) {
                    a[j] = a[j - gap];
                    j -= gap;
                }
                a[j] = temp;
            }
        }
    }

    // ---------- QUICK SORT ----------
    // Pilih pivot, bagi array jadi kiri (<= pivot) dan kanan (> pivot), lalu urutkan rekursif.
    // Panggil dengan: quickSort(a, 0, a.length - 1)
    public static void quickSort(Produk[] a, int low, int high) {
        if (low < high) {
            int p = partisi(a, low, high);
            quickSort(a, low, p - 1);
            quickSort(a, p + 1, high);
        }
    }

    private static int partisi(Produk[] a, int low, int high) {
        double pivot = a[high].getHarga(); // pivot = elemen paling kanan
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j].getHarga() <= pivot) {
                i++;
                tukar(a, i, j);
            }
        }
        tukar(a, i + 1, high); // taruh pivot di posisi finalnya
        return i + 1;
    }

    // Dipakai Graf (Kruskal): urutkan sisi berdasarkan bobot
    // Tiga array diurutkan sekaligus: kalau bobot dipindah, dari & ke ikut dipindah.
    public static void urutkanInt(int[] bobot, int[] dari, int[] ke) {
        for (int i = 1; i < bobot.length; i++) {
            int b = bobot[i];
            int d = dari[i];
            int k = ke[i];
            int j = i - 1;
            while (j >= 0 && bobot[j] > b) {
                bobot[j + 1] = bobot[j];
                dari[j + 1] = dari[j];
                ke[j + 1] = ke[j];
                j--;
            }
            bobot[j + 1] = b;
            dari[j + 1] = d;
            ke[j + 1] = k;
        }
    }
}
