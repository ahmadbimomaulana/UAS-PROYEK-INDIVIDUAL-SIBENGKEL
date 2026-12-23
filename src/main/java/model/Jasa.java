package model;
public class Jasa extends ItemServis {
    public Jasa() { }
    public Jasa(int id, String kode, String nama, int stok, int harga) { super(id, kode, nama, stok, harga); }
    @Override public String getJenis() { return "Jasa"; }
    @Override public boolean pakaiStok() { return false; }
    @Override public double hitungDenda(int hari, int jumlah) { return 5000.0 * hari * jumlah; }
}
