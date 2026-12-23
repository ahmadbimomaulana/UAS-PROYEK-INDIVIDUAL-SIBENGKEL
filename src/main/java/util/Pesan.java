package util;
import java.sql.SQLException;
import javax.swing.JOptionPane;
public class Pesan {
    public interface Aksi { void jalankan() throws Exception; }
    public static void coba(Aksi a) {
        try { a.jalankan(); }
        catch (NumberFormatException e) { info("Isian angka tidak valid"); }
        catch (SQLException e) {
            if (e.getErrorCode() == 1062) info("Kode/nomor sudah dipakai");
            else if (e.getErrorCode() == 1451) info("Data dipakai transaksi, tidak bisa dihapus");
            else info("Kesalahan database. Pastikan MySQL aktif.\n" + e.getMessage());
        } catch (Exception e) { info(e.getMessage()); }
    }
    public static void info(String s) { JOptionPane.showMessageDialog(null, s); }
}
