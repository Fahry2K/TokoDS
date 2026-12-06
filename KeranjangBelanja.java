// Dikerjakan: Anggota 3 -> MATERI SINGLY LINKED LIST (node buatan sendiri)
public class KeranjangBelanja {

    private class ItemNode {
        Produk produk;
        int qty;
        ItemNode next;
        ItemNode(Produk produk, int qty) {
            this.produk = produk;
            this.qty = qty;
            this.next = null;
        }
    }

    private ItemNode head;

    public void tambahItem(Produk p, int qty) {
        // TODO: jika produk sudah ada di keranjang, tambah qty; jika belum, tambah node di akhir
    }

    public boolean hapusItem(int kode) {
        // TODO
        return false;
    }

    public double hitungTotal() {
        // TODO: jumlahkan harga * qty
        return 0;
    }

    public boolean kosong() { return head == null; }

    public void tampil() {
        if (head == null) {
            System.out.println("(keranjang kosong)");
            return;
        }
        ItemNode cur = head;
        while (cur != null) {
            System.out.println(cur.produk.getNama() + " x" + cur.qty
                + " = Rp" + (cur.produk.getHarga() * cur.qty));
            cur = cur.next;
        }
    }

    // Dipakai checkout: kurangi stok semua produk di keranjang, lalu kosongkan
    public String checkoutDanRingkas() {
        // TODO: kurangi stok tiap produk (cek stok cukup dulu), buat String ringkasan, kosongkan keranjang
        return "";
    }
}
