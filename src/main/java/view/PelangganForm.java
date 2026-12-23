package view;
import dao.PelangganDao;
import java.sql.SQLException;
import java.util.List;
import model.Pelanggan;
class PelangganForm extends MasterForm<Pelanggan> {
    PelangganForm() { super("Data Pelanggan", new PelangganDao(), new String[]{"Reguler", "Member"}, "Kode", "Nama", "No HP", "Plat/No Member"); }
    @Override protected Pelanggan buat(String j, int id, String[] s) { return PelangganDao.buat(j, id, s[0], s[1], s[2], s[3]); }
    @Override protected Object[] nilai(Pelanggan p) { return new Object[]{p.getKode(), p.getNama(), p.getNoHp(), p.getInfo(), p.getJenis()}; }
    @Override protected List<Pelanggan> cari(String k, String j) throws SQLException { return new PelangganDao().cari(k, j); }
}
