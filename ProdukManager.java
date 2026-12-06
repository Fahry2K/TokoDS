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
        // TODO: tampilkan isi TreeSet kategori (otomatis urut & unik)
    }

    // TODO: urutkan daftar dengan Collections.sort + Comparator buatan sendiri
    // (class biasa yang implements Comparator<Produk>, TANPA lambda)
    public void urutkanHarga() { }
    public void urutkanNama() { }
    public void urutkanStok() { }
}
