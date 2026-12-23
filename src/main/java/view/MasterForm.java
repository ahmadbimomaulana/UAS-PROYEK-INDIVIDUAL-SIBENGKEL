package view;
import dao.Dao;
import java.awt.BorderLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import model.Data;
/** Form CRUD umum; subclass hanya menentukan kolom dan pembuatan objek. */
abstract class MasterForm<T extends Data> extends JDialog {
    private final Dao<T> dao;
    private final JTextField[] f;
    private final JComboBox<String> jenis, filter;
    private final JTextField kata = new JTextField(15);
    private final javax.swing.table.DefaultTableModel model;
    private final JTable tabel;
    private List<T> data = List.of();

    protected abstract T buat(String jenis, int id, String[] isi);
    protected abstract Object[] nilai(T t);
    protected abstract List<T> cari(String kata, String jenis) throws SQLException;

    MasterForm(String judul, Dao<T> dao, String[] pilihan, String... label) {
        this.dao = dao;
        setTitle(judul); setModal(true); setSize(900, 500); setLocationRelativeTo(null);
        jenis = new JComboBox<>(pilihan);
        filter = new JComboBox<>(pilihan); filter.insertItemAt("Semua", 0); filter.setSelectedIndex(0);
        f = new JTextField[label.length];
        JPanel input = new JPanel(new java.awt.GridLayout(2, label.length + 1, 10, 4));
        input.setBorder(BorderFactory.createEmptyBorder(12, 20, 6, 20));
        input.add(new JLabel("Jenis"));
        for (String l : label) input.add(new JLabel(l));
        input.add(jenis);
        for (int i = 0; i < label.length; i++) input.add(f[i] = new JTextField(9));
        String[] kolom = java.util.Arrays.copyOf(label, label.length + 1); kolom[label.length] = "Jenis";
        model = Ui.model(kolom); tabel = new JTable(model);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            int r = tabel.getSelectedRow(); if (r < 0) return;
            for (int i = 0; i < f.length; i++) f[i].setText(String.valueOf(model.getValueAt(r, i)));
            jenis.setSelectedItem(model.getValueAt(r, f.length));
        });
        JPanel aksi = Ui.baris(
            Ui.tombol("Simpan", () -> { dao.simpan(objek(0)); muat(); }),
            Ui.tombol("Ubah", () -> { dao.ubah(objek(terpilih().getId())); muat(); }),
            Ui.tombol("Hapus", () -> {
                int id = terpilih().getId();
                if (JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == 0) { dao.hapus(id); muat(); }
            }),
            "Cari nama/kode", kata, filter, Ui.tombol("Cari", this::muat));
        JPanel isian = new JPanel(new BorderLayout());
        isian.add(input); isian.add(aksi, BorderLayout.SOUTH);
        add(Ui.atas(judul, "Kelola, ubah, dan cari data", isian), BorderLayout.NORTH);
        add(Ui.tabel(tabel));
    }
    private T objek(int id) {
        String[] isi = new String[f.length];
        for (int i = 0; i < f.length; i++) isi[i] = f[i].getText().trim();
        return buat((String) jenis.getSelectedItem(), id, isi);
    }
    private T terpilih() {
        int r = tabel.getSelectedRow();
        if (r < 0) throw new IllegalStateException("Pilih data di tabel dahulu");
        return data.get(r);
    }
    void muat() throws SQLException {
        String j = (String) filter.getSelectedItem();
        data = cari(kata.getText().trim(), j.equals("Semua") ? "%" : j);
        model.setRowCount(0);
        for (T t : data) model.addRow(nilai(t));
    }
    void tampil() { util.Pesan.coba(this::muat); setVisible(true); }
}
