package dao;
import java.sql.SQLException;
import java.util.List;
public interface Dao<T> {
    void simpan(T t) throws SQLException;
    void ubah(T t) throws SQLException;
    void hapus(int id) throws SQLException;
    List<T> cariSemua() throws SQLException;
}
