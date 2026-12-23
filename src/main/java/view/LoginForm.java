package view;
import dao.PetugasDao;
import java.awt.BorderLayout;
import javax.swing.*;
import model.Petugas;
public class LoginForm extends JFrame {
    public LoginForm() {
        setTitle("Login SIBengkel"); setDefaultCloseOperation(EXIT_ON_CLOSE);
        JTextField user = new JTextField(20);
        JPasswordField pass = new JPasswordField(20);
        JButton masuk = Ui.tombol("Login", () -> {
            Petugas p = new PetugasDao().login(user.getText().trim(), new String(pass.getPassword()));
            if (p == null) throw new IllegalArgumentException("Username atau password salah");
            new MainMenu(p).setVisible(true); dispose();
        });
        add(Ui.judul("SIBengkel", "Sistem Informasi Bengkel Servis Motor"), BorderLayout.NORTH);
        add(Ui.tumpuk(new JLabel("Username"), user, new JLabel("Password"), pass, masuk));
        getRootPane().setDefaultButton(masuk);
        pack(); setLocationRelativeTo(null);
    }
}
