package model;
import java.time.LocalDate;
public class DetailServis {
    private ItemServis item;
    private int jumlah;
    private double biaya, denda;
    private LocalDate tglAmbil;
    public DetailServis() { }
    public DetailServis(ItemServis item, int jumlah, double biaya) {
        if (item == null || jumlah <= 0) throw new IllegalArgumentException("Pilih item dan jumlah lebih dari 0");
        this.item = item; this.jumlah = jumlah; this.biaya = biaya;
    }
    public ItemServis getItem() { return item; }
    public int getJumlah() { return jumlah; }
    public double getBiaya() { return biaya; }
    public double getDenda() { return denda; }
    public LocalDate getTglAmbil() { return tglAmbil; }
    public void ambil(LocalDate tgl, int hariTelat) { tglAmbil = tgl; denda = item.hitungDenda(hariTelat, jumlah); }
}
