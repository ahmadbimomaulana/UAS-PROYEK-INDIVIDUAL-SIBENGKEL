package dao;
import java.sql.*;
import model.Petugas;
import util.Koneksi;
public class PetugasDao {
    public Petugas login(String user, String pass) throws SQLException {
        try (Connection c = Koneksi.buka(); PreparedStatement s = c.prepareStatement("SELECT * FROM petugas WHERE username=? AND password=?")) {
            BaseDao.isi(s, user, pass);
            try (ResultSet r = s.executeQuery()) {
                return r.next() ? new Petugas(r.getInt("id"), user, pass, r.getString("nama")) : null;
            }
        }
    }
}
