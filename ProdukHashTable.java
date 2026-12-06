// Dikerjakan: Anggota 4 -> MATERI HASH (buatan sendiri, TANPA HashMap)
// Kunci = kode produk. Pilih: chaining ATAU linear probing (tentukan di awal, jangan ganti).
public class ProdukHashTable {
    private int ukuran;
    // TODO: siapkan struktur penyimpan (mis. array of linked list untuk chaining,
    //       atau array Produk[] untuk linear probing)

    public ProdukHashTable(int ukuran) {
        this.ukuran = ukuran;
    }

    private int hash(int kode) {
        return kode % ukuran;
    }

    public void put(Produk p) { /* TODO */ }
    public Produk get(int kode) { /* TODO */ return null; }
    public boolean remove(int kode) { /* TODO */ return false; }

    public void tampilTabel() {
        // TODO: tampilkan tiap index dan isinya (supaya collision terlihat saat demo)
    }
}
