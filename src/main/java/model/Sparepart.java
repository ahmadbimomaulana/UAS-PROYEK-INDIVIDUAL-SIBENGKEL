package model;
public class Sparepart extends ItemServis {
    public Sparepart() { }
    public Sparepart(int id, String kode, String nama, int stok, int harga) { super(id, kode, nama, stok, harga); }
    @Override public String getJenis() { return "Sparepart"; }
    @Override public boolean pakaiStok() { return true; }
    @Override public double hitungDenda(int hari, int jumlah) { return 2000.0 * hari * jumlah; }
}
