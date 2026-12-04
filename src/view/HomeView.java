
package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomeView extends JFrame {

    private final Color warnaUtama = new Color(0, 83, 116);
    private final Color warnaBackground = new Color(243, 247, 250);
    private final Color warnaPutih = Color.WHITE;
    private final Color warnaBorder = new Color(213, 224, 231);

    public HomeView() {

        setTitle("SI-MALA | Home");
        setSize(1100, 650);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelUtama = new JPanel(new BorderLayout(0, 0));
        panelUtama.setBackground(warnaBackground);
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(30, 35, 25, 35));

        // =========================
        // HEADER
        // =========================

        JPanel panelHeader = new JPanel();
        panelHeader.setLayout(new BoxLayout(panelHeader, BoxLayout.Y_AXIS));
        panelHeader.setBackground(warnaBackground);

        JLabel lblLogo = new JLabel("SI-MALA");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 32));
        lblLogo.setForeground(warnaUtama);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubLogo = new JLabel(
                "Sistem Informasi Manajemen Laundry");
        lblSubLogo.setFont(new Font("Arial", Font.PLAIN, 15));
        lblSubLogo.setForeground(new Color(75, 85, 99));
        lblSubLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelHeader.add(lblLogo);
        panelHeader.add(Box.createVerticalStrut(5));
        panelHeader.add(lblSubLogo);

        // =========================
        // JUDUL
        // =========================

        JPanel panelJudul = new JPanel();
        panelJudul.setLayout(new BoxLayout(panelJudul, BoxLayout.Y_AXIS));
        panelJudul.setBackground(warnaBackground);
        panelJudul.setBorder(
                BorderFactory.createEmptyBorder(35, 0, 22, 0));

        JLabel lblSelamatDatang = new JLabel("Selamat Datang!");
        lblSelamatDatang.setFont(new Font("Arial", Font.BOLD, 27));
        lblSelamatDatang.setForeground(warnaUtama);

        JLabel lblPetunjuk = new JLabel(
                "Silakan pilih menu untuk mengelola sistem laundry.");
        lblPetunjuk.setFont(new Font("Arial", Font.PLAIN, 15));
        lblPetunjuk.setForeground(new Color(55, 65, 81));

        panelJudul.add(lblSelamatDatang);
        panelJudul.add(Box.createVerticalStrut(8));
        panelJudul.add(lblPetunjuk);

        // =========================
        // MENU CARD
        // =========================

        JPanel panelMenu = new JPanel(new GridLayout(2, 2, 20, 18));
        panelMenu.setBackground(warnaBackground);

        JPanel cardUser = buatCard(
                "01",
                "USER",
                "Kelola data pengguna",
                () -> bukaFrame(new KelolaUserFrame()));

        JPanel cardPesanan = buatCard(
                "02",
                "PESANAN",
                "Kelola data pesanan pelanggan",
                () -> bukaFrame(new TambahPesananFrame()));

        JPanel cardLayanan = buatCard(
                "03",
                "LAYANAN",
                "Kelola layanan laundry",
                () -> bukaFrame(new TambahLayananFrame()));

        JPanel cardPembayaran = buatCard(
                "04",
                "LAPORAN PESANAN",
                "Lihat laporan pesanan laundry anda",
                () -> bukaFrame(new LaporanPesananFrame()));

        panelMenu.add(cardUser);
        panelMenu.add(cardPesanan);
        panelMenu.add(cardLayanan);
        panelMenu.add(cardPembayaran);

        // =========================
        // KONTEN TENGAH
        // =========================

        JPanel panelKonten = new JPanel(new BorderLayout());
        panelKonten.setBackground(warnaBackground);

        panelKonten.add(panelJudul, BorderLayout.NORTH);
        panelKonten.add(panelMenu, BorderLayout.CENTER);

        // =========================
        // FOOTER
        // =========================

        JPanel panelFooter = new JPanel(new BorderLayout());
        panelFooter.setBackground(warnaBackground);
        panelFooter.setBorder(
                BorderFactory.createEmptyBorder(22, 0, 0, 0));

        JLabel lblFooter = new JLabel(
                "SI-MALA | Sistem Informasi Manajemen Laundry");
        lblFooter.setFont(new Font("Arial", Font.PLAIN, 12));
        lblFooter.setForeground(Color.GRAY);

        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.setFont(new Font("Arial", Font.BOLD, 13));
        btnKeluar.setForeground(warnaPutih);
        btnKeluar.setBackground(warnaUtama);
        btnKeluar.setFocusPainted(false);
        btnKeluar.setBorderPainted(false);
        btnKeluar.setPreferredSize(new Dimension(95, 34));
        btnKeluar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnKeluar.addActionListener(e -> {
            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Apakah kamu yakin ingin keluar?",
                    "Konfirmasi Keluar",
                    JOptionPane.YES_NO_OPTION);

            if (konfirmasi == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        panelFooter.add(lblFooter, BorderLayout.WEST);
        panelFooter.add(btnKeluar, BorderLayout.EAST);

        // =========================
        // GABUNGKAN SEMUA
        // =========================

        panelUtama.add(panelHeader, BorderLayout.NORTH);
        panelUtama.add(panelKonten, BorderLayout.CENTER);
        panelUtama.add(panelFooter, BorderLayout.SOUTH);

        add(panelUtama);
    }

    // =========================
    // METHOD MEMBUAT CARD
    // =========================

    private JPanel buatCard(
            String nomor,
            String judul,
            String deskripsi,
            Runnable aksi) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(warnaPutih);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(warnaBorder),
                        BorderFactory.createEmptyBorder(18, 15, 15, 15)));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Nomor menu
        JLabel lblNomor = new JLabel(nomor);
        lblNomor.setFont(new Font("Arial", Font.BOLD, 25));
        lblNomor.setForeground(warnaUtama);
        lblNomor.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Judul menu
        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 19));
        lblJudul.setForeground(warnaUtama);
        lblJudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Deskripsi
        JLabel lblDeskripsi = new JLabel(deskripsi);
        lblDeskripsi.setFont(new Font("Arial", Font.PLAIN, 14));
        lblDeskripsi.setForeground(new Color(85, 85, 85));
        lblDeskripsi.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Tombol buka menu
        JLabel lblBuka = new JLabel("Buka Menu  →");
        lblBuka.setFont(new Font("Arial", Font.BOLD, 13));
        lblBuka.setForeground(warnaUtama);
        lblBuka.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel isi card
        JPanel panelIsi = new JPanel();
        panelIsi.setLayout(
                new BoxLayout(panelIsi, BoxLayout.Y_AXIS));
        panelIsi.setBackground(warnaPutih);

        panelIsi.add(lblNomor);
        panelIsi.add(Box.createVerticalStrut(10));
        panelIsi.add(lblJudul);
        panelIsi.add(Box.createVerticalStrut(9));
        panelIsi.add(lblDeskripsi);
        panelIsi.add(Box.createVerticalStrut(16));
        panelIsi.add(lblBuka);

        card.add(panelIsi, BorderLayout.CENTER);

        // Efek hover
        card.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(235, 245, 250));
                panelIsi.setBackground(new Color(235, 245, 250));
                lblNomor.setForeground(new Color(0, 110, 145));
                lblBuka.setForeground(new Color(0, 110, 145));
                card.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(warnaPutih);
                panelIsi.setBackground(warnaPutih);
                lblNomor.setForeground(warnaUtama);
                lblBuka.setForeground(warnaUtama);
                card.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                aksi.run();
            }
        });

        return card;
    }

    // =========================
    // METHOD MEMBUKA FRAME
    // =========================

    private void bukaFrame(JFrame frame) {
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
