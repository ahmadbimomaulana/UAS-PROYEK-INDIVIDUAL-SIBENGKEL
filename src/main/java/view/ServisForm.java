package view;
import dao.*;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.*;
import model.*;
import service.ServisService;
class ServisForm extends JDialog {
    private final ServisService service = new ServisService();
    private final Petugas petugas;
    private final JTextField no = new JTextField(10), jumlah = new JTextField("1", 3),
        awal = new JTextField(LocalDate.now().withDayOfMonth(1).toString(), 8), akhir = new JTextField(LocalDate.now().toString(), 8);
    private final JComboBox<Pelanggan> pelanggan = new JComboBox<>();
    private final JComboBox<ItemServis> item = new JComboBox<>();
    private final javax.swing.table.DefaultTableModel keranjang = Ui.model("Item", "Jumlah", "Biaya"), riwayat = Ui.model("No", "Tanggal", "Pelanggan", "Status");
    private final JTable tabel = new JTable(riwayat);
    private Servis draft;

    ServisForm(Petugas petugas) {
        this.petugas = petugas;
        setTitle("Transaksi Servis"); setModal(true); setSize(950, 700); setLocationRelativeTo(null);
        JPanel atas = Ui.tumpuk(
            Ui.baris("No Servis", no, "Pelanggan", pelanggan),
            Ui.baris("Item", item, "Jumlah", jumlah, Ui.tombol("Tambah", this::tambah), Ui.tombol("Kosongkan", this::bersih), Ui.tombol("Simpan Servis", this::simpan)));
        JPanel tengah = new JPanel(new GridLayout(2, 1));
        tengah.add(kotak("Daftar item (keranjang)", new JTable(keranjang)));
        tengah.add(kotak("Riwayat servis", tabel));
        JPanel bawah = Ui.tumpuk(
            Ui.baris(Ui.tombol("Selesai & Ambil", () -> { util.Pesan.info(String.format("Total bayar Rp%,.0f", service.selesai(terpilih()))); muat(); }),
                Ui.tombol("Batalkan", () -> { service.batal(terpilih()); muat(); }),
                Ui.tombol("Bukti", () -> Laporan.bukti(terpilih()))),
            Ui.baris("Periode", awal, "s.d.", akhir, Ui.tombol("Rekap", () -> Laporan.rekap(awal.getText(), akhir.getText()))));
        add(Ui.atas("Transaksi Servis", "Catat servis, pengambilan, dan laporan", atas), BorderLayout.NORTH); add(tengah); add(bawah, BorderLayout.SOUTH);
    }
    private JScrollPane kotak(String judul, JTable t) {
        JScrollPane s = Ui.tabel(t);
        s.setBorder(BorderFactory.createTitledBorder(judul));
        return s;
    }
    private void tambah() {
        ItemServis i = (ItemServis) item.getSelectedItem();
        int n = Integer.parseInt(jumlah.getText().trim());
        Servis calon = draft != null ? draft
            : new Servis(no.getText(), (Pelanggan) pelanggan.getSelectedItem(), petugas);
        if (calon.getDetail().stream().anyMatch(d -> d.getItem().getId() == i.getId()))
            throw new IllegalStateException("Item sudah ada di daftar");
        calon.tambah(i, n);
        draft = calon;   // disimpan hanya bila item pertama valid
        no.setEnabled(false); pelanggan.setEnabled(false);
        keranjang.addRow(new Object[]{i.getNama(), n, draft.getDetail().get(draft.getDetail().size() - 1).getBiaya()});
    }
    private void simpan() throws SQLException {
        if (draft == null) throw new IllegalStateException("Tambahkan item dahulu");
        service.simpan(draft);
        util.Pesan.info("Servis tersimpan");
        bersih(); muat();
    }
    private void bersih() { draft = null; keranjang.setRowCount(0); no.setText(""); no.setEnabled(true); pelanggan.setEnabled(true); }
    private String terpilih() {
        int r = tabel.getSelectedRow();
        if (r < 0) throw new IllegalStateException("Pilih transaksi dahulu");
        return (String) riwayat.getValueAt(r, 0);
    }
    void muat() throws SQLException {
        pelanggan.removeAllItems(); item.removeAllItems(); riwayat.setRowCount(0);
        for (Pelanggan p : new PelangganDao().cariSemua()) pelanggan.addItem(p);
        for (ItemServis i : new ItemDao().cariSemua()) item.addItem(i);
        for (Object[] r : new ServisDao().daftar()) riwayat.addRow(r);
    }
}
