// Dikerjakan: Anggota 5 -> MATERI BINARY SEARCH TREE (kunci = kode produk)
public class ProdukBST {

    private class TreeNode {
        Produk data;
        TreeNode left;
        TreeNode right;
        TreeNode(Produk data) { this.data = data; }
    }

    private TreeNode root;

    public void insert(Produk p) { /* TODO */ }
    public Produk search(int kode) { /* TODO */ return null; }
    public void delete(int kode) { /* TODO (3 kasus: tanpa anak, 1 anak, 2 anak) */ }

    public void inorder() { /* TODO */ }
    public void preorder() { /* TODO */ }
    public void postorder() { /* TODO */ }

    public int tinggi() { /* TODO */ return 0; }
    public Produk min() { /* TODO */ return null; }
    public Produk max() { /* TODO */ return null; }
}
