import javax.swing.SwingUtilities;
import view.HomeView;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomeView().setVisible(true));
    }
}