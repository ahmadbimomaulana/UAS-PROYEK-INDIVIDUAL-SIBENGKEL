package model;
/** Induk bersama: id, kode, nama beserta validasinya. */
public abstract class Data {
    private int id;
    private String kode, nama;
    protected Data() { }
    protected Data(int id, String kode, String nama) { this.id = id; setKode(kode); setNama(nama); }
    protected static String wajib(String s, String label) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(label + " tidak boleh kosong");
        return s.trim();
    }
    protected static int tidakNegatif(int n, String label) {
        if (n < 0) throw new IllegalArgumentException(label + " tidak boleh negatif");
        return n;
    }
    public int getId() { return id; }
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public void setId(int id) { this.id = id; }
    public void setKode(String kode) { this.kode = wajib(kode, "Kode"); }
    public void setNama(String nama) { this.nama = wajib(nama, "Nama"); }
    public abstract String getJenis();
    @Override public String toString() { return kode + " - " + nama; }
}
