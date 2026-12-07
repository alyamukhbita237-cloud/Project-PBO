package view;

import model.Layanan;
import repository.LayananConnectRepository;
import service.LayananService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class KelolaLayananFrame extends JFrame {

    private final LayananService layananService;
    private final DefaultTableModel model;
    private final JTable tabel;
    private final JTextField txtCari;
    private final JLabel lblPesan;

    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public KelolaLayananFrame() {
        layananService = new LayananService(new LayananConnectRepository());

        setTitle("Kelola Layanan - SI-MALA");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel utama = new JPanel(new BorderLayout(15, 15));
        utama.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        utama.setBackground(new Color(245, 248, 251));

        // Judul
        JLabel judul = new JLabel("Kelola Layanan");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(31, 76, 109));

        JLabel deskripsi = new JLabel("Daftar seluruh layanan laundry SI-MALA");
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel panelJudul = new JPanel(new GridLayout(2, 1, 0, 5));
        panelJudul.setOpaque(false);
        panelJudul.add(judul);
        panelJudul.add(deskripsi);

        // Tombol tambah
        JButton btnTambah = new JButton("+ Tambah Layanan");
        btnTambah.setFont(new Font("Arial", Font.BOLD, 14));
        btnTambah.setPreferredSize(new Dimension(190, 38));
        warnaiTombol(btnTambah, new Color(31, 76, 109));
        btnTambah.addActionListener(e -> {
            TambahLayananFrame frame =
                    new TambahLayananFrame(this::tampilkanLayanan);
            frame.setVisible(true);
        });

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setOpaque(false);
        panelAtas.add(panelJudul, BorderLayout.WEST);

        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        panelAksi.setOpaque(false);
        panelAksi.add(btnTambah);
        panelAtas.add(panelAksi, BorderLayout.EAST);

        // Pencarian
        txtCari = new JTextField();
        txtCari.setFont(new Font("Arial", Font.PLAIN, 14));
        txtCari.setPreferredSize(new Dimension(300, 38));

        JButton btnCari = new JButton("Cari");
        btnCari.setFont(new Font("Arial", Font.BOLD, 14));
        btnCari.setPreferredSize(new Dimension(110, 40));
        warnaiTombol(btnCari, new Color(31, 76, 109));
        btnCari.addActionListener(e -> muatData(txtCari.getText()));
        txtCari.addActionListener(e -> muatData(txtCari.getText()));

        JPanel panelCari = new JPanel(new BorderLayout(10, 0));
        panelCari.setOpaque(false);
        panelCari.add(new JLabel("Cari ID / Jenis Layanan: "), BorderLayout.WEST);
        panelCari.add(txtCari, BorderLayout.CENTER);
        panelCari.add(btnCari, BorderLayout.EAST);

        // Tabel
        String[] kolom = {
            "ID Layanan",
            "Jenis Layanan",
            "Harga per Layanan",
            "Estimasi Hari",
            "Satuan"
        };

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(35);
        tabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tabel.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scroll = new JScrollPane(tabel);
        lblPesan = new JLabel(" ");
        lblPesan.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel panelTengah = new JPanel(new BorderLayout(0, 15));
        panelTengah.setOpaque(false);
        panelTengah.add(panelCari, BorderLayout.NORTH);
        panelTengah.add(scroll, BorderLayout.CENTER);
        panelTengah.add(lblPesan, BorderLayout.SOUTH);

        utama.add(panelAtas, BorderLayout.NORTH);
        utama.add(panelTengah, BorderLayout.CENTER);
        add(utama);

        // Muat data saat halaman dibuka
        tampilkanLayanan();
    }

    private void warnaiTombol(JButton tombol, Color warnaBackground) {
        tombol.setBackground(warnaBackground);
        tombol.setForeground(Color.WHITE);
        tombol.setOpaque(true);
        tombol.setContentAreaFilled(true);
        tombol.setBorderPainted(false);
        tombol.setFocusPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void tampilkanLayanan() {
        muatData(txtCari.getText());
    }

    private void muatData(String keyword) {
        model.setRowCount(0);

        try {
            List<Layanan> daftar = layananService.search(keyword);
            for (Layanan layanan : daftar) {
                model.addRow(new Object[]{
                    layanan.getIdLayanan(),
                    layanan.getJenisLayanan(),
                    rupiah.format(layanan.getHargaPerLayanan()),
                    layanan.getEstimasiHari() + " hari",
                    layanan.getSatuan()
                });
            }

            lblPesan.setForeground(new Color(0, 128, 0));
            lblPesan.setText(daftar.size() + " layanan ditampilkan.");
        } catch (SQLException e) {
            lblPesan.setForeground(Color.RED);
            lblPesan.setText("Gagal memuat layanan: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Main untuk menjalankan halaman secara langsung
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KelolaLayananFrame().setVisible(true);
        });
    }
}