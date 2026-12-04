import javax.swing.SwingUtilities;
import view.KelolaUserFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KelolaUserFrame().setVisible(true));
    }
}