package dao;
import java.sql.*;
import java.util.*;
import model.*;
import util.Koneksi;
/** Penyimpanan memakai Connection dari service agar berada dalam satu transaksi. */
public class ServisDao {
    public void simpan(Connection c, Servis v) throws SQLException {
        try (PreparedStatement s = c.prepareStatement("INSERT INTO servis(no_servis,tanggal,pelanggan_id,petugas_id,status) VALUES(?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
            BaseDao.isi(s, v.getNo(), java.sql.Date.valueOf(v.getTanggal()), v.getPelanggan().getId(), v.getPetugas().getId(), v.getStatus());
            s.executeUpdate();
            try (ResultSet k = s.getGeneratedKeys()) { k.next(); v.muat(k.getInt(1), v.getTanggal(), v.getStatus()); }
        }
        for (DetailServis d : v.getDetail()) {
            ubah(c, "INSERT INTO detail_servis(servis_id,item_id,jumlah,biaya) VALUES(?,?,?,?)", v.getId(), d.getItem().getId(), d.getJumlah(), d.getBiaya());
            if (d.getItem().pakaiStok() && ubah(c, "UPDATE item_servis SET stok=stok-? WHERE id=? AND stok>=?", d.getJumlah(), d.getItem().getId(), d.getJumlah()) == 0)
                throw new IllegalStateException("Stok tidak cukup: " + d.getItem().getNama());
        }
    }
    public int ubah(Connection c, String sql, Object... a) throws SQLException {
        try (PreparedStatement s = c.prepareStatement(sql)) { BaseDao.isi(s, a); return s.executeUpdate(); }
    }
    public Servis cari(String no) throws SQLException {
        String sql = "SELECT v.id vid,v.tanggal,v.status,p.*,t.id tid,t.username,t.nama petugas,d.jumlah,d.biaya,d.tgl_ambil,"
            + "i.id iid,i.kode ikode,i.nama inama,i.jenis ijenis,i.stok,i.harga FROM servis v JOIN pelanggan p ON p.id=v.pelanggan_id "
            + "JOIN petugas t ON t.id=v.petugas_id JOIN detail_servis d ON d.servis_id=v.id JOIN item_servis i ON i.id=d.item_id WHERE v.no_servis=?";
        try (Connection c = Koneksi.buka(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, no);
            try (ResultSet r = s.executeQuery()) {
                Servis v = null;
                while (r.next()) {
                    if (v == null) {
                        v = new Servis(no, new PelangganDao().baca(r), new Petugas(r.getInt("tid"), r.getString("username"), "", r.getString("petugas")));
                        v.muat(r.getInt("vid"), r.getDate("tanggal").toLocalDate(), r.getString("status"));
                    }
                    ItemServis i = ItemDao.buat(r.getString("ijenis"), r.getInt("iid"), r.getString("ikode"), r.getString("inama"), r.getInt("stok"), r.getInt("harga"));
                    DetailServis d = new DetailServis(i, r.getInt("jumlah"), r.getDouble("biaya"));
                    java.sql.Date ambil = r.getDate("tgl_ambil");
                    if (ambil != null) d.ambil(ambil.toLocalDate(), v.hariTelat(ambil.toLocalDate()));
                    v.getDetail().add(d);
                }
                if (v == null) throw new SQLException("Nomor servis tidak ditemukan");
                return v;
            }
        }
    }
    private List<Object[]> tabel(String sql, Object... a) throws SQLException {
        try (Connection c = Koneksi.buka(); PreparedStatement s = c.prepareStatement(sql)) {
            BaseDao.isi(s, a);
            try (ResultSet r = s.executeQuery()) {
                List<Object[]> list = new ArrayList<>();
                while (r.next()) {
                    Object[] b = new Object[r.getMetaData().getColumnCount()];
                    for (int i = 0; i < b.length; i++) b[i] = r.getObject(i + 1);
                    list.add(b);
                }
                return list;
            }
        }
    }
    public List<Object[]> daftar() throws SQLException {
        return tabel("SELECT v.no_servis,v.tanggal,p.nama,v.status FROM servis v JOIN pelanggan p ON p.id=v.pelanggan_id ORDER BY v.id DESC");
    }
    public List<Object[]> rekap(java.sql.Date awal, java.sql.Date akhir) throws SQLException {
        return tabel("SELECT p.nama,COUNT(DISTINCT v.id),SUM(d.jumlah),SUM(d.biaya),SUM(d.denda) FROM servis v "
            + "JOIN pelanggan p ON p.id=v.pelanggan_id JOIN detail_servis d ON d.servis_id=v.id "
            + "WHERE v.tanggal BETWEEN ? AND ? AND v.status<>'BATAL' GROUP BY p.id,p.nama ORDER BY p.nama", awal, akhir);
    }
}
