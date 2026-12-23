package model;
public class Member extends Pelanggan {
    public Member() { }
    public Member(int id, String kode, String nama, String noHp, String info) { super(id, kode, nama, noHp, info); }
    @Override public String getJenis() { return "Member"; }
    @Override public int getBatasServis() { return 6; }
    @Override public int getLamaAmbil() { return 7; }
    @Override public double getDiskon() { return 0.10; }
}
