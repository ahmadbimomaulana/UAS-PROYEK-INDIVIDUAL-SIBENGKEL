package view;
import dao.ItemDao;
import java.sql.SQLException;
import java.util.List;
import model.ItemServis;
class ItemForm extends MasterForm<ItemServis> {
    ItemForm() { super("Data Item Servis", new ItemDao(), new String[]{"Jasa", "Sparepart"}, "Kode", "Nama", "Stok", "Harga"); }
    @Override protected ItemServis buat(String j, int id, String[] s) { return ItemDao.buat(j, id, s[0], s[1], Integer.parseInt(s[2]), Integer.parseInt(s[3])); }
    @Override protected Object[] nilai(ItemServis i) { return new Object[]{i.getKode(), i.getNama(), i.getStok(), i.getHarga(), i.getJenis()}; }
    @Override protected List<ItemServis> cari(String k, String j) throws SQLException { return new ItemDao().cari(k, j); }
}
