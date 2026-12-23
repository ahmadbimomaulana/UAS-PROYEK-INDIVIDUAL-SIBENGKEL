package model;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
public class Servis {
    private int id;
    private String no;
    private LocalDate tanggal = LocalDate.now();
    private Pelanggan pelanggan;   // aggregation
    private Petugas petugas;       // association
    private String status = "PROSES";
    private final List<DetailServis> detail = new ArrayList<>(); // composition
    public Servis() { }
    public Servis(String no, Pelanggan pelanggan, Petugas petugas) {
        if (no == null || no.isBlank() || pelanggan == null) throw new IllegalArgumentException("Nomor dan pelanggan wajib diisi");
        this.no = no.trim(); this.pelanggan = pelanggan; this.petugas = petugas;
    }
    public void tambah(ItemServis item, int jumlah) {
        detail.add(new DetailServis(item, jumlah, item.hitungBiaya(jumlah) * (1 - pelanggan.getDiskon())));
    }
    public void muat(int id, LocalDate tanggal, String status) { this.id = id; this.tanggal = tanggal; this.status = status; }
    public int hariTelat(LocalDate ambil) {
        return (int) Math.max(0, ChronoUnit.DAYS.between(tanggal.plusDays(pelanggan.getLamaAmbil()), ambil));
    }
    public int getId() { return id; }
    public String getNo() { return no; }
    public LocalDate getTanggal() { return tanggal; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Petugas getPetugas() { return petugas; }
    public String getStatus() { return status; }
    public List<DetailServis> getDetail() { return detail; }
    public int getTotalItem() { return detail.stream().mapToInt(DetailServis::getJumlah).sum(); }
    public double getTotalBiaya() { return detail.stream().mapToDouble(DetailServis::getBiaya).sum(); }
    public double getTotalDenda() { return detail.stream().mapToDouble(DetailServis::getDenda).sum(); }
}
