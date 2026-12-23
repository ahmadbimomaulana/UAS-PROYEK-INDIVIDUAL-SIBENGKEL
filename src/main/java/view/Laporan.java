package view;
import dao.ServisDao;
import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import model.*;
class Laporan {
    static void bukti(String no) throws SQLException {
        Servis v = new ServisDao().cari(no);
        StringBuilder s = new StringBuilder("BUKTI SERVIS MOTOR\n\n");
        s.append("No        : ").append(v.getNo()).append("\nTanggal   : ").append(v.getTanggal())
         .append("\nPelanggan : ").append(v.getPelanggan().getNama()).append(" (").append(v.getPelanggan().getJenis()).append(')')
         .append("\nPetugas   : ").append(v.getPetugas().getNama()).append("\nStatus    : ").append(v.getStatus()).append("\n\n");
        for (DetailServis d : v.getDetail())
            s.append(String.format("%-28s x%-3d Rp%,12.0f%n", d.getItem().getNama(), d.getJumlah(), d.getBiaya()));
        s.append(String.format("%nBiaya : Rp%,.0f%nDenda : Rp%,.0f%nTOTAL : Rp%,.0f%n", v.getTotalBiaya(), v.getTotalDenda(), v.getTotalBiaya() + v.getTotalDenda()));
        preview("Bukti " + no, s.toString());
    }
    static void rekap(String awal, String akhir) throws SQLException {
        java.sql.Date a, b;
        try { a = java.sql.Date.valueOf(awal.trim()); b = java.sql.Date.valueOf(akhir.trim()); }
        catch (IllegalArgumentException e) { throw new IllegalArgumentException("Format tanggal: yyyy-mm-dd"); }
        if (a.after(b)) throw new IllegalArgumentException("Tanggal awal melewati tanggal akhir");
        StringBuilder s = new StringBuilder("REKAP SERVIS " + a + " s.d. " + b + "\n\n");
        s.append(String.format("%-22s %6s %5s %12s %10s%n", "Pelanggan", "Servis", "Item", "Biaya", "Denda"));
        for (Object[] r : new ServisDao().rekap(a, b))
            s.append(String.format("%-22s %6s %5s %,12.0f %,10.0f%n", r[0], r[1], r[2], ((Number) r[3]).doubleValue(), ((Number) r[4]).doubleValue()));
        preview("Rekap Periode", s.toString());
    }
    private static void preview(String judul, String isi) {
        JTextArea t = new JTextArea(isi); t.setEditable(false); t.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        JDialog d = new JDialog((Frame) null, judul, true);
        d.add(new JScrollPane(t));
        d.add(Ui.tombol("Cetak / Simpan PDF", () -> t.print()), BorderLayout.SOUTH);
        d.setSize(600, 500); d.setLocationRelativeTo(null); d.setVisible(true);
    }
}
