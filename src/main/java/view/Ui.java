package view;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.*;
import util.Pesan;
/** Tema warna dan komponen tampilan yang dipakai semua form. */
public class Ui {
    static final Color NAVY = new Color(0x1E293B), BIRU = new Color(0x2563EB), HIJAU = new Color(0x15803D),
        MERAH = new Color(0xDC2626), ORANYE = new Color(0xC2410C), LATAR = new Color(0xF1F5F9), GARIS = new Color(0xCBD5E1);
    public static void tema() {
        Font f = new Font("Segoe UI", Font.PLAIN, 13);
        for (String k : new String[]{"Label", "Button", "TextField", "PasswordField", "ComboBox", "Table", "TableHeader", "OptionPane"})
            UIManager.put(k + ".font", f);
        UIManager.put("Panel.background", LATAR);
        UIManager.put("OptionPane.background", LATAR);
    }
    static DefaultTableModel model(String... kolom) {
        return new DefaultTableModel(kolom, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
    }
    static JButton tombol(String teks, Pesan.Aksi a) {
        JButton b = new JButton(teks);
        b.setUI(new BasicButtonUI());
        b.setBackground(teks.matches("Hapus|Batalkan|Kosongkan") ? MERAH : teks.matches("Simpan.*|Tambah|Selesai.*") ? HIJAU
            : teks.equals("Ubah") ? ORANYE : BIRU);
        b.setForeground(Color.WHITE);
        b.setFont(b.getFont().deriveFont(Font.BOLD));
        b.setBorder(new EmptyBorder(9, 16, 9, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> Pesan.coba(a));
        return b;
    }
    static JPanel judul(String teks, String sub) {
        JLabel t = new JLabel(teks), s = new JLabel(sub);
        t.setFont(new Font("Segoe UI", Font.BOLD, 22)); t.setForeground(Color.WHITE);
        s.setForeground(GARIS);
        JPanel p = new JPanel(new GridLayout(2, 1));
        p.setBackground(NAVY); p.setBorder(new EmptyBorder(14, 20, 14, 20));
        p.add(t); p.add(s);
        return p;
    }
    static JPanel atas(String judul, String sub, JComponent isi) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(judul(judul, sub), BorderLayout.NORTH); p.add(isi);
        return p;
    }
    static JScrollPane tabel(JTable t) {
        t.setRowHeight(28); t.setShowVerticalLines(false); t.setGridColor(GARIS);
        t.setSelectionBackground(new Color(0xBFDBFE)); t.setSelectionForeground(NAVY);
        DefaultTableCellRenderer kepala = new DefaultTableCellRenderer();
        kepala.setBackground(BIRU); kepala.setForeground(Color.WHITE); kepala.setBorder(new EmptyBorder(7, 8, 7, 8));
        t.getTableHeader().setDefaultRenderer(kepala);
        JScrollPane s = new JScrollPane(t);
        s.getViewport().setBackground(Color.WHITE);
        return s;
    }
    static JPanel baris(Object... isi) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        for (Object o : isi) p.add(o instanceof Component c ? c : new JLabel(o.toString()));
        return p;
    }
    static JPanel tumpuk(JComponent... isi) {
        JPanel p = new JPanel(new GridLayout(0, 1, 0, 6));
        for (JComponent c : isi) p.add(c);
        p.setBorder(new EmptyBorder(8, 10, 8, 10));
        return p;
    }
}
