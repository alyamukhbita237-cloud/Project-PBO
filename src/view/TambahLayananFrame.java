package view;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

import model.Layanan;
import service.LayananService;

public class TambahLayananFrame extends JFrame {

    private JTextField txtJenisLayanan;
    private JTextField txtHarga;

    private JComboBox<String> cmbSatuan;

    private JLabel lblPesan;

    private LayananService layananService;

    private final Color WARNA_BACKGROUND =
            new Color(243, 247, 250);

    private final Color WARNA_BIRU =
            new Color(0, 83, 116);

    private final Color WARNA_PUTIH =
            Color.WHITE;

    private final Font FONT_LABEL =
            new Font("Arial", Font.PLAIN, 16);

    private final Font FONT_INPUT =
            new Font("Arial", Font.PLAIN, 15);

    public TambahLayananFrame() {

        layananService = new LayananService();

        setTitle("SI-MALA | Tambah Layanan");
        setSize(850, 600);
        setMinimumSize(new Dimension(750, 550));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // =========================
        // PANEL UTAMA
        // =========================

        JPanel panelUtama = new JPanel(
                new BorderLayout(0, 25)
        );

        panelUtama.setBackground(WARNA_BACKGROUND);

        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 25, 25, 25
                )
        );

        // =========================
        // JUDUL
        // =========================

        JLabel lblJudul = new JLabel("Tambah Layanan");

        lblJudul.setFont(
                new Font("Arial", Font.BOLD, 30)
        );

        lblJudul.setForeground(WARNA_BIRU);

        JLabel lblSubjudul = new JLabel(
                "Masukkan data layanan laundry"
        );

        lblSubjudul.setFont(
                new Font("Arial", Font.PLAIN, 17)
        );

        JPanel panelJudul = new JPanel(
                new GridLayout(2, 1, 0, 8)
        );

        panelJudul.setOpaque(false);

        panelJudul.add(lblJudul);
        panelJudul.add(lblSubjudul);

        panelUtama.add(
                panelJudul,
                BorderLayout.NORTH
        );

        // =========================
        // FORM LAYANAN
        // =========================

        JPanel panelForm = new JPanel(
                new GridBagLayout()
        );

        panelForm.setBackground(WARNA_PUTIH);

        panelForm.setBorder(
                BorderFactory.createEmptyBorder(
                        35, 30, 35, 30
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(15, 5, 15, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        // Input jenis layanan

        txtJenisLayanan = new JTextField();

        // Input harga

        txtHarga = new JTextField();

        // Pilihan satuan

        cmbSatuan = new JComboBox<>(
                new String[]{
                    "kg",
                    "pcs"
                }
        );

        aturInput(txtJenisLayanan);
        aturInput(txtHarga);
        aturInput(cmbSatuan);

        // Baris 1

        tambahBarisForm(
                panelForm,
                gbc,
                0,
                "Jenis Layanan",
                txtJenisLayanan
        );

        // Baris 2

        tambahBarisForm(
                panelForm,
                gbc,
                1,
                "Harga per Layanan (Rp)",
                txtHarga
        );

        // Baris 3

        tambahBarisForm(
                panelForm,
                gbc,
                2,
                "Satuan",
                cmbSatuan
        );

        panelUtama.add(
                panelForm,
                BorderLayout.CENTER
        );

        // =========================
        // PANEL BAWAH
        // =========================

        JPanel panelBawah = new JPanel(
                new BorderLayout()
        );

        panelBawah.setOpaque(false);

        // Pesan validasi

        lblPesan = new JLabel(" ");

        lblPesan.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        lblPesan.setForeground(Color.RED);

        panelBawah.add(
                lblPesan,
                BorderLayout.WEST
        );

        // Tombol batal

        JButton btnBatal = new JButton("Batal");

        // Tombol simpan

        JButton btnSimpan = new JButton(
                "Simpan Layanan"
        );

        aturTombol(btnBatal);

        btnBatal.setPreferredSize(
                new Dimension(110, 40)
        );

        btnSimpan.setPreferredSize(
                new Dimension(170, 40)
        );

        btnSimpan.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        btnSimpan.setBackground(WARNA_BIRU);
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFocusPainted(false);

        btnSimpan.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        JPanel panelTombol = new JPanel(
                new FlowLayout(
                        FlowLayout.RIGHT, 15, 0
                )
        );

        panelTombol.setOpaque(false);

        panelTombol.add(btnBatal);
        panelTombol.add(btnSimpan);

        panelBawah.add(
                panelTombol,
                BorderLayout.EAST
        );

        panelUtama.add(
                panelBawah,
                BorderLayout.SOUTH
        );

        add(panelUtama);

        // =========================
        // EVENT BUTTON
        // =========================

        btnBatal.addActionListener(e -> dispose());

        btnSimpan.addActionListener(e -> simpanLayanan());
    }

    // =========================
    // METHOD TAMBAH BARIS FORM
    // =========================

    private void tambahBarisForm(
            JPanel panel,
            GridBagConstraints gbc,
            int baris,
            String teks,
            JComponent komponen
    ) {

        JLabel label = new JLabel(teks);

        label.setFont(FONT_LABEL);

        gbc.gridx = 0;
        gbc.gridy = baris;
        gbc.weightx = 0.45;

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.55;

        panel.add(komponen, gbc);
    }

    // =========================
    // METHOD STYLING INPUT
    // =========================

    private void aturInput(JComponent komponen) {

        komponen.setFont(FONT_INPUT);

        komponen.setPreferredSize(
                new Dimension(350, 40)
        );
    }

    // =========================
    // METHOD STYLING TOMBOL
    // =========================

    private void aturTombol(JButton tombol) {

        tombol.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        tombol.setFocusPainted(false);

        tombol.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // =========================
    // METHOD SIMPAN LAYANAN
    // =========================

    private void simpanLayanan() {

        String jenisLayanan =
                txtJenisLayanan.getText().trim();

        String hargaText =
                txtHarga.getText().trim();

        String satuan =
                cmbSatuan.getSelectedItem().toString();

        // Validasi input kosong

        if (jenisLayanan.isEmpty()) {

            lblPesan.setText(
                    "Jenis layanan harus diisi!"
            );

            return;
        }

        if (hargaText.isEmpty()) {

            lblPesan.setText(
                    "Harga layanan harus diisi!"
            );

            return;
        }

        // Validasi harga

        BigDecimal harga;

        try {

            harga = new BigDecimal(hargaText);

            if (harga.compareTo(BigDecimal.ZERO) <= 0) {

                lblPesan.setText(
                        "Harga harus lebih dari 0!"
                );

                return;
            }

        } catch (NumberFormatException e) {

            lblPesan.setText(
                    "Harga harus berupa angka!"
            );

            return;
        }

        // Membuat objek layanan

        Layanan layanan = new Layanan(
                0,
                jenisLayanan,
                harga,
                satuan
        );

        // Menyimpan melalui service

        boolean berhasil =
                layananService.save(layanan);

        if (berhasil) {

            lblPesan.setForeground(
                    new Color(0, 128, 0)
            );

            lblPesan.setText(
                    "Layanan berhasil ditambahkan!"
            );

            txtJenisLayanan.setText("");
            txtHarga.setText("");
            cmbSatuan.setSelectedIndex(0);

        } else {

            lblPesan.setForeground(Color.RED);

            lblPesan.setText(
                    "Gagal menambahkan layanan!"
            );
        }
    }

    // =========================
    // MAIN
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new TambahLayananFrame().setVisible(true);

        });
    }
}
