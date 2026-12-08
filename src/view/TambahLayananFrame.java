
package view;

import model.Layanan;
import repository.LayananConnectRepository;
import service.LayananService;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;

public class TambahLayananFrame extends JFrame {

    private JTextField txtJenisLayanan;
    private JTextField txtHarga;
    private JTextField txtEstimasi;
    private JComboBox<String> cmbSatuan;
    private JLabel lblPesan;

    private final LayananService layananService;
    private final Runnable refreshTabel;

    private final Color WARNA_BACKGROUND = new Color(243, 247, 250);
    private final Color WARNA_BIRU = new Color(0, 83, 116);
    private final Color WARNA_ABU = new Color(120, 120, 120);

    private final Font FONT_LABEL = new Font("Arial", Font.PLAIN, 16);
    private final Font FONT_INPUT = new Font("Arial", Font.PLAIN, 15);

    public TambahLayananFrame() {
        this(null);
    }

    public TambahLayananFrame(Runnable refreshTabel) {
        this.layananService = new LayananService(
                new LayananConnectRepository()
        );

        this.refreshTabel = refreshTabel;

        setTitle("SI-MALA | Tambah Layanan");
        setSize(850, 600);
        setMinimumSize(new Dimension(750, 550));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(0, 25));
        panelUtama.setBackground(WARNA_BACKGROUND);
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(30, 25, 25, 25)
        );

        // Judul
        JLabel lblJudul = new JLabel("Tambah Layanan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 30));
        lblJudul.setForeground(WARNA_BIRU);

        JLabel lblSubjudul = new JLabel(
                "Masukkan data layanan laundry"
        );
        lblSubjudul.setFont(new Font("Arial", Font.PLAIN, 17));

        JPanel panelJudul = new JPanel(
                new GridLayout(2, 1, 0, 8)
        );
        panelJudul.setOpaque(false);
        panelJudul.add(lblJudul);
        panelJudul.add(lblSubjudul);

        panelUtama.add(panelJudul, BorderLayout.NORTH);

        // Form
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(
                BorderFactory.createEmptyBorder(35, 30, 35, 30)
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 5, 15, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        txtJenisLayanan = new JTextField();
        txtHarga = new JTextField();
        txtEstimasi = new JTextField();

        cmbSatuan = new JComboBox<>(
                new String[]{"kg", "pcs"}
        );

        aturInput(txtJenisLayanan);
        aturInput(txtHarga);
        aturInput(txtEstimasi);
        aturInput(cmbSatuan);

        tambahBarisForm(
                panelForm, gbc, 0,
                "Jenis Layanan", txtJenisLayanan
        );

        tambahBarisForm(
                panelForm, gbc, 1,
                "Harga per Layanan (Rp)", txtHarga
        );

        tambahBarisForm(
                panelForm, gbc, 2,
                "Estimasi Hari", txtEstimasi
        );

        tambahBarisForm(
                panelForm, gbc, 3,
                "Satuan", cmbSatuan
        );

        panelUtama.add(panelForm, BorderLayout.CENTER);

        // Panel bawah
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setOpaque(false);

        lblPesan = new JLabel(" ");
        lblPesan.setFont(new Font("Arial", Font.PLAIN, 13));
        lblPesan.setForeground(Color.RED);

        panelBawah.add(lblPesan, BorderLayout.WEST);

        // Tombol
        JButton btnBatal = new JButton("Batal");
        JButton btnSimpan = new JButton("Simpan Layanan");

        warnaiTombol(btnBatal, WARNA_ABU);
        warnaiTombol(btnSimpan, WARNA_BIRU);

        btnBatal.setPreferredSize(new Dimension(110, 40));

        btnSimpan.setPreferredSize(new Dimension(170, 40));

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 0)
        );

        panelTombol.setOpaque(false);
        panelTombol.add(btnBatal);
        panelTombol.add(btnSimpan);

        panelBawah.add(panelTombol, BorderLayout.EAST);

        panelUtama.add(panelBawah, BorderLayout.SOUTH);

        add(panelUtama);

        // Event tombol
        btnBatal.addActionListener(e -> dispose());
        btnSimpan.addActionListener(e -> simpanLayanan());
    }

    // Mengatur warna tombol
    private void warnaiTombol(JButton tombol, Color warna) {
        tombol.setFont(new Font("Arial", Font.BOLD, 14));
        tombol.setBackground(warna);
        tombol.setForeground(Color.WHITE);
        tombol.setOpaque(true);
        tombol.setContentAreaFilled(true);
        tombol.setBorderPainted(false);
        tombol.setFocusPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Menambahkan baris pada form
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

    // Mengatur input
    private void aturInput(JComponent komponen) {
        komponen.setFont(FONT_INPUT);
        komponen.setPreferredSize(
                new Dimension(350, 40)
        );
    }

    // Menyimpan layanan
    private void simpanLayanan() {
        String jenisLayanan = txtJenisLayanan.getText().trim();
        String hargaText = txtHarga.getText().trim();
        String estimasiText = txtEstimasi.getText().trim();
        String satuan = cmbSatuan.getSelectedItem().toString();

        try {
            if (jenisLayanan.isEmpty()
                    || hargaText.isEmpty()
                    || estimasiText.isEmpty()) {

                throw new IllegalArgumentException(
                        "Semua data harus diisi!"
                );
            }

            BigDecimal harga;

            try {
                harga = new BigDecimal(hargaText);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "Harga harus berupa angka!"
                );
            }

            int estimasi;

            try {
                estimasi = Integer.parseInt(estimasiText);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "Estimasi hari harus berupa angka bulat!"
                );
            }

            Layanan layanan = new Layanan(
                    0,
                    jenisLayanan,
                    harga,
                    estimasi,
                    satuan
            );

            boolean berhasil = layananService.save(layanan);

            if (berhasil) {
                lblPesan.setForeground(new Color(0, 128, 0));
                lblPesan.setText(
                        "Layanan berhasil ditambahkan!"
                );

                if (refreshTabel != null) {
                    refreshTabel.run();
                    dispose();
                } else {
                    kosongkanForm();
                }

            } else {
                lblPesan.setForeground(Color.RED);
                lblPesan.setText(
                        "Gagal menambahkan layanan!"
                );
            }

        } catch (IllegalArgumentException e) {
            lblPesan.setForeground(Color.RED);
            lblPesan.setText(e.getMessage());

        } catch (SQLException e) {
            lblPesan.setForeground(Color.RED);
            lblPesan.setText(
                    "Gagal menyimpan: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // Mengosongkan form
    private void kosongkanForm() {
        txtJenisLayanan.setText("");
        txtHarga.setText("");
        txtEstimasi.setText("");
        cmbSatuan.setSelectedIndex(0);
    }
}
