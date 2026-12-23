package dao;
import java.sql.*;
import java.util.List;
import model.*;
public class PelangganDao extends BaseDao<Pelanggan> {
    public static Pelanggan buat(String jenis, int id, String kode, String nama, String hp, String info) {
        return switch (jenis) {
            case "Member" -> new Member(id, kode, nama, hp, info);
            default -> new Reguler(id, kode, nama, hp, info);
        };
    }
    @Override protected Pelanggan baca(ResultSet r) throws SQLException {
        return buat(r.getString("jenis"), r.getInt("id"), r.getString("kode"), r.getString("nama"), r.getString("no_hp"), r.getString("info"));
    }
    @Override public void simpan(Pelanggan p) throws SQLException {
        jalankan("INSERT INTO pelanggan(kode,nama,no_hp,info,jenis) VALUES(?,?,?,?,?)", p.getKode(), p.getNama(), p.getNoHp(), p.getInfo(), p.getJenis());
    }
    @Override public void ubah(Pelanggan p) throws SQLException {
        jalankan("UPDATE pelanggan SET kode=?,nama=?,no_hp=?,info=?,jenis=? WHERE id=?", p.getKode(), p.getNama(), p.getNoHp(), p.getInfo(), p.getJenis(), p.getId());
    }
    @Override public void hapus(int id) throws SQLException { jalankan("DELETE FROM pelanggan WHERE id=?", id); }
    @Override public List<Pelanggan> cariSemua() throws SQLException { return cari(""); }
    public List<Pelanggan> cari(String kata) throws SQLException { return cari(kata, "%"); }
    public List<Pelanggan> cari(String kata, String jenis) throws SQLException {
        return ambil("SELECT * FROM pelanggan WHERE (nama LIKE ? OR kode LIKE ?) AND jenis LIKE ? ORDER BY kode", "%" + kata + "%", "%" + kata + "%", jenis);
    }
}
