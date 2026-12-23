import view.LoginForm;
public class Main {
    public static void main(String[] args) {
        view.Ui.tema();
        javax.swing.SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
