// Dikerjakan: Anggota 1 (Ketua)
public class Produk {
    private int kode;
    private String nama;
    private String kategori;
    private double harga;
    private int stok;

    public Produk(int kode, String nama, String kategori, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    public int getKode() { return kode; }
    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    public void setNama(String nama) { this.nama = nama; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setStok(int stok) { this.stok = stok; }

    public String toString() {
        return kode + " | " + nama + " | " + kategori + " | Rp" + harga + " | stok: " + stok;
    }
}
