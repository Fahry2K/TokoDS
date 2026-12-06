import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

// Dikerjakan: Anggota 1 -> MATERI COLLECTIONS
public class ProdukManager {
    private ArrayList<Produk> daftar = new ArrayList<Produk>();
    private TreeSet<String> kategori = new TreeSet<String>();

    public void tambah(Produk p) {
        daftar.add(p);
        kategori.add(p.getKategori());
    }

    public ArrayList<Produk> getDaftar() { return daftar; }

    public boolean kodeSudahAda(int kode) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).getKode() == kode) return true;
        }
        return false;
    }

    public void tampilSemua() {
        if (daftar.size() == 0) {
            System.out.println("(belum ada produk)");
            return;
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println(daftar.get(i));
        }
    }

    public void tampilKategori() {
        if (kategori.isEmpty()) {
            System.out.println("(belum ada kategori)");
            return;
        }
        for (String namaKategori : kategori) {
            System.out.println(namaKategori);
        }
    }

    public void urutkanHarga() {
        Collections.sort(daftar, new ComparatorHarga());
    }

    public void urutkanNama() {
        Collections.sort(daftar, new ComparatorNama());
    }

    public void urutkanStok() {
        Collections.sort(daftar, new ComparatorStok());
    }

    private static class ComparatorHarga implements Comparator<Produk> {
        public int compare(Produk a, Produk b) {
            if (a.getHarga() < b.getHarga()) return -1;
            if (a.getHarga() > b.getHarga()) return 1;
            return 0;
        }
    }

    private static class ComparatorNama implements Comparator<Produk> {
        public int compare(Produk a, Produk b) {
            return a.getNama().compareToIgnoreCase(b.getNama());
        }
    }

    private static class ComparatorStok implements Comparator<Produk> {
        public int compare(Produk a, Produk b) {
            if (a.getStok() < b.getStok()) return -1;
            if (a.getStok() > b.getStok()) return 1;
            return 0;
        }
    }
}
