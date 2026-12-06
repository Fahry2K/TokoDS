// Dikerjakan: Anggota 3
public class Transaksi {
    private int id;
    private double total;
    private String ringkasan; // contoh: "Beras x2, Gula x1"
    private boolean diantar;
    private String tujuan;    // nama pelanggan jika diantar

    public Transaksi(int id, double total, String ringkasan, boolean diantar, String tujuan) {
        this.id = id;
        this.total = total;
        this.ringkasan = ringkasan;
        this.diantar = diantar;
        this.tujuan = tujuan;
    }

    public int getId() { return id; }
    public double getTotal() { return total; }

    public String toString() {
        String s = "Transaksi #" + id + " | " + ringkasan + " | Total: Rp" + total;
        if (diantar) s = s + " | Diantar ke: " + tujuan;
        return s;
    }
}
