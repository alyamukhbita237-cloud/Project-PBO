import javax.swing.SwingUtilities;
import java.util.List;

import model.MenuItemData;
import view.HomeView;
import view.KelolaUserFrame;
import view.KelolaPesananFrame;
import view.KelolaLayananFrame;
import view.LaporanPesananFrame;
import repository.LaporanRepository;
import repository.LaporanConnectRepository;
import service.LaporanService;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            List<MenuItemData> daftarMenu = List.of(

                    new MenuItemData(
                            "01",
                            "USER",
                            "Kelola data pengguna",
                            () -> bukaFrame(new KelolaUserFrame())),

                    new MenuItemData(
                            "02",
                            "PESANAN",
                            "Kelola data pesanan pelanggan",
                            () -> bukaFrame(new KelolaPesananFrame())),

                    new MenuItemData(
                            "03",
                            "LAYANAN",
                            "Kelola layanan laundry",
                            () -> bukaFrame(new KelolaLayananFrame())),

                    new MenuItemData(
                            "04",
                            "LAPORAN PESANAN",
                            "Lihat laporan pesanan laundry anda",
                            () -> {
                                LaporanRepository repository = new LaporanConnectRepository();
                                LaporanService laporanService = new LaporanService(repository);
                                bukaFrame(new LaporanPesananFrame(laporanService));
                            }));

            new HomeView(daftarMenu).setVisible(true);
        });
    }

    private static void bukaFrame(javax.swing.JFrame frame) {
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
