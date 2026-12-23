package dao;
import java.sql.*;
import java.util.List;
import model.*;
public class ItemDao extends BaseDao<ItemServis> {
    public static ItemServis buat(String jenis, int id, String kode, String nama, int stok, int harga) {
        return switch (jenis) {
            case "Sparepart" -> new Sparepart(id, kode, nama, stok, harga);
            default -> new Jasa(id, kode, nama, stok, harga);
        };
    }
    @Override protected ItemServis baca(ResultSet r) throws SQLException {
        return buat(r.getString("jenis"), r.getInt("id"), r.getString("kode"), r.getString("nama"), r.getInt("stok"), r.getInt("harga"));
    }
    @Override public void simpan(ItemServis i) throws SQLException {
        jalankan("INSERT INTO item_servis(kode,nama,stok,harga,jenis) VALUES(?,?,?,?,?)", i.getKode(), i.getNama(), i.getStok(), i.getHarga(), i.getJenis());
    }
    @Override public void ubah(ItemServis i) throws SQLException {
        jalankan("UPDATE item_servis SET kode=?,nama=?,stok=?,harga=?,jenis=? WHERE id=?", i.getKode(), i.getNama(), i.getStok(), i.getHarga(), i.getJenis(), i.getId());
    }
    @Override public void hapus(int id) throws SQLException { jalankan("DELETE FROM item_servis WHERE id=?", id); }
    @Override public List<ItemServis> cariSemua() throws SQLException { return cari(""); }
    public List<ItemServis> cari(String kata) throws SQLException { return cari(kata, "%"); }
    public List<ItemServis> cari(String kata, String jenis) throws SQLException {
        return ambil("SELECT * FROM item_servis WHERE (nama LIKE ? OR kode LIKE ?) AND jenis LIKE ? ORDER BY kode", "%" + kata + "%", "%" + kata + "%", jenis);
    }
}
