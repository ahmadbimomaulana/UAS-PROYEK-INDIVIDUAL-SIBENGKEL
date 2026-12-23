package view;
import java.awt.BorderLayout;
import javax.swing.*;
import model.Petugas;
class MainMenu extends JFrame {
    MainMenu(Petugas p) {
        setTitle("SIBengkel - Menu Utama"); setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(Ui.judul("Menu Utama", "Selamat datang, " + p.getNama()), BorderLayout.NORTH);
        add(Ui.tumpuk(
            Ui.tombol("Data Pelanggan", () -> new PelangganForm().tampil()),
            Ui.tombol("Data Item Servis", () -> new ItemForm().tampil()),
            Ui.tombol("Transaksi & Laporan", () -> { ServisForm f = new ServisForm(p); f.muat(); f.setVisible(true); })));
        setSize(420, 300); setLocationRelativeTo(null);
    }
}
