package dao;
import java.sql.*;
import java.util.*;
import util.Koneksi;
public abstract class BaseDao<T> implements Dao<T> {
    protected abstract T baca(ResultSet r) throws SQLException;
    static void isi(PreparedStatement s, Object... a) throws SQLException {
        for (int i = 0; i < a.length; i++) s.setObject(i + 1, a[i]);
    }
    protected void jalankan(String sql, Object... a) throws SQLException {
        try (Connection c = Koneksi.buka(); PreparedStatement s = c.prepareStatement(sql)) { isi(s, a); s.executeUpdate(); }
    }
    protected List<T> ambil(String sql, Object... a) throws SQLException {
        try (Connection c = Koneksi.buka(); PreparedStatement s = c.prepareStatement(sql)) {
            isi(s, a);
            try (ResultSet r = s.executeQuery()) {
                List<T> list = new ArrayList<>();
                while (r.next()) list.add(baca(r));
                return list;
            }
        }
    }
}
