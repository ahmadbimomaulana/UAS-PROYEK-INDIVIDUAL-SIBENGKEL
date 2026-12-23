package service;
import dao.ServisDao;
import java.sql.*;
import java.time.LocalDate;
import model.*;
import util.Koneksi;
public class ServisService {
    private final ServisDao dao = new ServisDao();
    private interface Kerja { void jalankan(Connection c) throws SQLException; }
    private void transaksi(Kerja k) throws SQLException {
        try (Connection c = Koneksi.buka()) {
            c.setAutoCommit(false);
            try { k.jalankan(c); c.commit(); }
            catch (SQLException | RuntimeException e) { c.rollback(); throw e; }
        }
    }
    public void simpan(Servis v) throws SQLException {
        if (v.getDetail().isEmpty()) throw new IllegalStateException("Detail servis masih kosong");
        int batas = v.getPelanggan().getBatasServis();
        if (v.getTotalItem() > batas) throw new IllegalStateException("Melebihi batas " + v.getPelanggan().getJenis() + ": " + batas + " item");
        transaksi(c -> dao.simpan(c, v));
    }
    public double selesai(String no) throws SQLException {
        Servis v = dao.cari(no);
        LocalDate hariIni = LocalDate.now();
        transaksi(c -> {
            tutup(c, v, "SELESAI");
            for (DetailServis d : v.getDetail()) {
                d.ambil(hariIni, v.hariTelat(hariIni));
                dao.ubah(c, "UPDATE detail_servis SET denda=?,tgl_ambil=? WHERE servis_id=? AND item_id=?", d.getDenda(), java.sql.Date.valueOf(hariIni), v.getId(), d.getItem().getId());
            }
        });
        return v.getTotalBiaya() + v.getTotalDenda();
    }
    public void batal(String no) throws SQLException {
        Servis v = dao.cari(no);
        transaksi(c -> tutup(c, v, "BATAL"));
    }
    private void tutup(Connection c, Servis v, String status) throws SQLException {
        if (dao.ubah(c, "UPDATE servis SET status=? WHERE id=? AND status='PROSES'", status, v.getId()) == 0)
            throw new IllegalStateException("Servis sudah " + v.getStatus());
        // Selesai maupun batal: stok yang dipinjam saat servis disimpan dikembalikan.
        for (DetailServis d : v.getDetail())
            if (d.getItem().pakaiStok()) dao.ubah(c, "UPDATE item_servis SET stok=stok+? WHERE id=?", d.getJumlah(), d.getItem().getId());
    }
}
