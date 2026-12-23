package model;
public abstract class ItemServis extends Data {
    private int stok, harga;
    protected ItemServis() { }
    protected ItemServis(int id, String kode, String nama, int stok, int harga) {
        super(id, kode, nama); setStok(stok); setHarga(harga);
    }
    public int getStok() { return stok; }
    public int getHarga() { return harga; }
    public void setStok(int n) { stok = tidakNegatif(n, "Stok"); }
    public void setHarga(int n) { harga = tidakNegatif(n, "Harga"); }
    public double hitungBiaya(int jumlah) { return (double) harga * jumlah; }
    /** true bila transaksi mengurangi stok. */
    public abstract boolean pakaiStok();
    /** Denda inap karena motor terlambat diambil. */
    public abstract double hitungDenda(int hari, int jumlah);
}
