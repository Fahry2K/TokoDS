import java.util.Scanner;

// Dikerjakan: Anggota 1 (hanya A1 yang mengedit Main)
public class Main {
    static Scanner in = new Scanner(System.in);
    static ProdukManager manager = new ProdukManager();
    static ProdukBST bst = new ProdukBST();
    static ProdukHashTable hash = new ProdukHashTable(11);
    static KeranjangBelanja keranjang = new KeranjangBelanja();
    static RiwayatTransaksi riwayat = new RiwayatTransaksi();
    static PetaPengantaran peta = new PetaPengantaran();
    static int idTransaksi = 1;

    static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = in.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
            }
        }
    }

    static double bacaDouble(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = in.nextLine();
            try {
                return Double.parseDouble(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
            }
        }
    }

    public static void main(String[] args) {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n=== SISTEM TOKO ===");
            System.out.println("1. Menu Admin");
            System.out.println("2. Menu Kasir");
            System.out.println("3. Menu Pengantaran (Graf)");
            System.out.println("0. Keluar");
            pilih = bacaInt("Pilih: ");
            if (pilih == 1) menuAdmin();
            else if (pilih == 2) menuKasir();
            else if (pilih == 3) menuPengantaran();
        }
        System.out.println("Terima kasih!");
    }

    static void menuAdmin() {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n--- ADMIN ---");
            System.out.println("1. Tambah produk");
            System.out.println("2. Lihat semua produk");
            System.out.println("3. Urutkan produk (Collections)");
            System.out.println("4. Demo Sorting & Searching");
            System.out.println("5. Lihat BST (traversal, tinggi, min/max)");
            System.out.println("6. Lihat tabel Hash");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ");
            if (pilih == 1) tambahProduk();
            else if (pilih == 2) manager.tampilSemua();
            // TODO A1: sambungkan menu 3-6 ke modul masing-masing
        }
    }

    static void tambahProduk() {
        int kode = bacaInt("Kode: ");
        if (manager.kodeSudahAda(kode)) {
            System.out.println("Kode sudah dipakai!");
            return;
        }
        System.out.print("Nama: ");
        String nama = in.nextLine();
        System.out.print("Kategori: ");
        String kat = in.nextLine();
        double harga = bacaDouble("Harga: ");
        int stok = bacaInt("Stok: ");

        Produk p = new Produk(kode, nama, kat, harga, stok);
        manager.tambah(p);  // ArrayList + TreeSet (A1)
        bst.insert(p);      // BST (A5)
        hash.put(p);        // Hash (A4)
        System.out.println("Produk ditambahkan.");
    }

    static void menuKasir() {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n--- KASIR ---");
            System.out.println("1. Cari produk (kode)");
            System.out.println("2. Tambah ke keranjang");
            System.out.println("3. Lihat keranjang");
            System.out.println("4. Hapus dari keranjang");
            System.out.println("5. Checkout");
            System.out.println("6. Riwayat transaksi");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ");
            if (pilih == 1) {
                Produk p = hash.get(bacaInt("Kode: "));
                if (p == null) System.out.println("Produk tidak ditemukan.");
                else System.out.println(p);
            } else if (pilih == 3) {
                keranjang.tampil();
            }
            // TODO A1 + A3: lengkapi menu 2, 4, 5 (checkout + opsi antar), 6
        }
    }

    static void menuPengantaran() {
        System.out.println("\n--- PETA PENGANTARAN ---");
        peta.tampilMatrix();
        // TODO A1 + A6: menu BFS, DFS, Prim, Kruskal
    }
}
