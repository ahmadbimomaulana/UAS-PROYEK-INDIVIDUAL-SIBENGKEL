package model;
public class Reguler extends Pelanggan {
    public Reguler() { }
    public Reguler(int id, String kode, String nama, String noHp, String info) { super(id, kode, nama, noHp, info); }
    @Override public String getJenis() { return "Reguler"; }
    @Override public int getBatasServis() { return 3; }
    @Override public int getLamaAmbil() { return 3; }
    @Override public double getDiskon() { return 0; }
}
