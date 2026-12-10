package view;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;

import service.PembayaranService;

public class PembayaranFrame extends JFrame {

    private JLabel lblIdPesanan;
    private JLabel lblNamaPelanggan;
    private JLabel lblJenisPesanan;
    private JLabel lblTotalHarga;

    private JComboBox<String> cmbMetodePembayaran;
    private JButton btnProses;

    private final int idPesanan;
    private final String namaPelanggan;
    private final String jenisPesanan;
    private final BigDecimal totalHarga;

    private final PembayaranService pembayaranService;

    public PembayaranFrame(
            int idPesanan,
            String namaPelanggan,
            String jenisPesanan,
            BigDecimal totalHarga,
            PembayaranService pembayaranService) {

        this.idPesanan = idPesanan;
        this.namaPelanggan = namaPelanggan;
        this.jenisPesanan = jenisPesanan;
        this.totalHarga = totalHarga;
        this.pembayaranService = pembayaranService;

        setTitle("SI-MALA | Pembayaran");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBackground(new Color(243, 247, 250));
        panelUtama.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // Judul
        JLabel lblJudul = new JLabel("Pembayaran Pesanan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));
        lblJudul.setForeground(new Color(0, 83, 116));

        JLabel lblSubjudul = new JLabel(
            "Periksa detail pesanan sebelum melanjutkan pembayaran"
        );

        JPanel panelJudul = new JPanel(
            new GridLayout(2, 1, 0, 8)
        );
        panelJudul.setOpaque(false);
        panelJudul.add(lblJudul);
        panelJudul.add(lblSubjudul);

        panelUtama.add(panelJudul, BorderLayout.NORTH);

        // Panel detail pesanan
        JPanel panelDetail = new JPanel(
            new GridLayout(0, 2, 15, 20)
        );

        panelDetail.setBackground(Color.WHITE);
        panelDetail.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 230, 238)
                ),
                BorderFactory.createEmptyBorder(
                    25, 25, 25, 25
                )
            )
        );

        lblIdPesanan = new JLabel(
            String.valueOf(idPesanan)
        );

        lblNamaPelanggan = new JLabel(namaPelanggan);
        lblJenisPesanan = new JLabel(jenisPesanan);

        lblTotalHarga = new JLabel(
            "Rp" + totalHarga.toPlainString()
        );

        lblTotalHarga.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        lblTotalHarga.setForeground(
            new Color(0, 83, 116)
        );

        panelDetail.add(new JLabel("ID Pesanan"));
        panelDetail.add(lblIdPesanan);

        panelDetail.add(new JLabel("Nama Pelanggan"));
        panelDetail.add(lblNamaPelanggan);

        panelDetail.add(new JLabel("Jenis Pesanan"));
        panelDetail.add(lblJenisPesanan);

        panelDetail.add(new JLabel("Total Pembayaran"));
        panelDetail.add(lblTotalHarga);

        panelDetail.add(new JLabel("Metode Pembayaran"));

        cmbMetodePembayaran = new JComboBox<>(
            new String[]{
                "Tunai",
                "Transfer"
            }
        );

        panelDetail.add(cmbMetodePembayaran);

        panelUtama.add(panelDetail, BorderLayout.CENTER);

        // Panel tombol
        JPanel panelBawah = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );
        panelBawah.setOpaque(false);

        JButton btnKembali = new JButton("Kembali");

        btnProses = new JButton("Proses Pembayaran");

        btnProses.setBackground(new Color(0, 83, 116));
        btnProses.setForeground(Color.BLACK);
        btnProses.setFocusPainted(false);

        panelBawah.add(btnKembali);
        panelBawah.add(btnProses);

        panelUtama.add(panelBawah, BorderLayout.SOUTH);

        add(panelUtama);

        // Event kembali
        btnKembali.addActionListener(e -> dispose());

        // Event proses pembayaran
        btnProses.addActionListener(e -> prosesPembayaran());
    }

    private void prosesPembayaran() {

        String metodePembayaran =
            (String) cmbMetodePembayaran.getSelectedItem();

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "ID Pesanan: " + idPesanan
            + "\nPelanggan: " + namaPelanggan
            + "\nTotal: Rp" + totalHarga.toPlainString()
            + "\nMetode: " + metodePembayaran
            + "\n\nLanjutkan pembayaran?",
            "Konfirmasi Pembayaran",
            JOptionPane.YES_NO_OPTION
        );

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        // Mencegah klik pembayaran berulang
        btnProses.setEnabled(false);

        try {

            pembayaranService.prosesPembayaran(
                idPesanan,
                metodePembayaran,
                totalHarga
            );

            JOptionPane.showMessageDialog(
                this,
                "Pembayaran berhasil disimpan!\n"
                + "ID Pesanan: " + idPesanan
                + "\nMetode: " + metodePembayaran
                + "\nStatus: Lunas",
                "Pembayaran Berhasil",
                JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } catch (SQLException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                "Pembayaran gagal diproses!\n" + e.getMessage(),
                "Kesalahan Pembayaran",
                JOptionPane.ERROR_MESSAGE
            );

            btnProses.setEnabled(true);
        }
    }
}
