package model;
public abstract class Pelanggan extends Data {
    private String noHp, info;
    protected Pelanggan() { }
    protected Pelanggan(int id, String kode, String nama, String noHp, String info) {
        super(id, kode, nama); setNoHp(noHp); setInfo(info);
    }
    public String getNoHp() { return noHp; }
    public String getInfo() { return info; }
    public void setNoHp(String s) {
        if (!wajib(s, "No HP").matches("\\d{8,15}")) throw new IllegalArgumentException("No HP harus 8-15 digit");
        noHp = s.trim();
    }
    public void setInfo(String s) { info = wajib(s, "Plat/No Member"); }
    public abstract int getBatasServis();
    public abstract int getLamaAmbil();
    public abstract double getDiskon();
}
