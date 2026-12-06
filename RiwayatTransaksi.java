// Dikerjakan: Anggota 3 -> MATERI DOUBLY LINKED LIST (node buatan sendiri)
public class RiwayatTransaksi {

    private class TrxNode {
        Transaksi data;
        TrxNode next;
        TrxNode prev;
        TrxNode(Transaksi data) { this.data = data; }
    }

    private TrxNode head;
    private TrxNode tail;
    private int jumlah = 0;

    public void tambahRiwayat(Transaksi t) {
        // TODO: tambah di tail
    }

    public void tampilMaju() {
        // TODO: dari head ke tail (transaksi terlama dulu)
    }

    public void tampilMundur() {
        // TODO: dari tail ke head (transaksi terbaru dulu)
    }

    public int getJumlah() { return jumlah; }
}
