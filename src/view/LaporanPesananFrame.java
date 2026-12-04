
package view;

import config.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class LaporanPesananFrame extends JFrame {

    private JTable tabel;
    private DefaultTableModel model;

    private JLabel lblTotalPesanan;
    private JLabel lblPesananSelesai;
    private JLabel lblPesananDiproses;
    private JLabel lblPendapatan;

    private JTextField txtTanggalMulai;
    private JTextField txtTanggalAkhir;

    private JComboBox<String> cmbJenis;
    private JComboBox<String> cmbStatus;

    private final Color biru = new Color(0, 83, 116);
    private final Color latar = new Color(243, 247, 250);

    private final NumberFormat formatRupiah =
        NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public LaporanPesananFrame() {
        setTitle("SI-MALA | Laporan Pesanan");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        buatTampilan();
        tampilkanLaporan();
    }

    private void buatTampilan() {
        JPanel utama = new JPanel(new BorderLayout(15, 15));
        utama.setBackground(latar);
        utama.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel judul = new JLabel("Laporan Pesanan");
        judul.setFont(new Font("Arial", Font.BOLD, 25));
        judul.setForeground(biru);

        JLabel subjudul = new JLabel(
            "Rekapitulasi dan riwayat transaksi laundry"
        );
        subjudul.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel panelJudul = new JPanel(new GridLayout(2, 1, 0, 5));
        panelJudul.setOpaque(false);
        panelJudul.add(judul);
        panelJudul.add(subjudul);

        utama.add(panelJudul, BorderLayout.NORTH);

        JPanel konten = new JPanel(new BorderLayout(15, 15));
        konten.setOpaque(false);

        JPanel ringkasan = new JPanel(new GridLayout(1, 4, 12, 0));
        ringkasan.setOpaque(false);

        lblTotalPesanan = tambahKartu(ringkasan, "Total Pesanan");
        lblPesananSelesai = tambahKartu(ringkasan, "Pesanan Selesai");
        lblPesananDiproses = tambahKartu(ringkasan, "Sedang Diproses");
        lblPendapatan = tambahKartu(ringkasan, "Total Pendapatan");

        konten.add(ringkasan, BorderLayout.NORTH);

        JPanel bagianTabel = new JPanel(new BorderLayout(10, 12));
        bagianTabel.setBackground(Color.WHITE);
        bagianTabel.setBorder(
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        );

        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        filter.setOpaque(false);

        txtTanggalMulai = new JTextField(9);
        txtTanggalAkhir = new JTextField(9);

        cmbJenis = new JComboBox<>(
            new String[]{"Semua", "Walk-in", "Antar-Jemput"}
        );

        cmbStatus = new JComboBox<>(
            new String[]{
                "Semua", "Menunggu", "Diproses",
                "Diantar", "Selesai"
            }
        );

        JButton btnTampilkan = new JButton("Tampilkan");
        btnTampilkan.addActionListener(e -> tampilkanLaporan());

        JButton btnCetak = new JButton("Cetak");
        btnCetak.addActionListener(e -> cetakLaporan());

        filter.add(new JLabel("Mulai (YYYY-MM-DD):"));
        filter.add(txtTanggalMulai);
        filter.add(new JLabel("Sampai:"));
        filter.add(txtTanggalAkhir);
        filter.add(cmbJenis);
        filter.add(cmbStatus);
        filter.add(btnTampilkan);
        filter.add(btnCetak);

        bagianTabel.add(filter, BorderLayout.NORTH);

        model = new DefaultTableModel(
            new String[]{
                "ID Pesanan", "Nama Pelanggan", "Tanggal",
                "Jenis Pesanan", "Status", "Total Harga"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(30);
        tabel.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scroll = new JScrollPane(tabel);
        bagianTabel.add(scroll, BorderLayout.CENTER);

        konten.add(bagianTabel, BorderLayout.CENTER);

        utama.add(konten, BorderLayout.CENTER);

        add(utama);
    }

    private JLabel tambahKartu(JPanel panel, String judul) {
        JPanel kartu = new JPanel(new BorderLayout(5, 12));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(
            BorderFactory.createEmptyBorder(18, 15, 18, 15)
        );

        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel nilai = new JLabel("0");
        nilai.setFont(new Font("Arial", Font.BOLD, 22));
        nilai.setForeground(biru);

        kartu.add(labelJudul, BorderLayout.NORTH);
        kartu.add(nilai, BorderLayout.CENTER);

        panel.add(kartu);

        return nilai;
    }

    private void tampilkanLaporan() {
        model.setRowCount(0);

        String mulai = txtTanggalMulai.getText().trim();
        String akhir = txtTanggalAkhir.getText().trim();

        String jenis = cmbJenis.getSelectedItem().toString();
        String status = cmbStatus.getSelectedItem().toString();

        StringBuilder sql = new StringBuilder("""
            SELECT p.id_pesanan,
                   u.nama_user,
                   p.tgl_masuk,
                   p.jenis_pesanan,
                   p.status_pesanan,
                   p.total_harga
            FROM pesanan p
            JOIN users u ON p.id_user = u.id_user
            WHERE 1=1
        """);

        if (!mulai.isEmpty()) {
            sql.append(" AND p.tgl_masuk >= ? ");
        }

        if (!akhir.isEmpty()) {
            sql.append(" AND p.tgl_masuk <= ? ");
        }

        if (!jenis.equals("Semua")) {
            sql.append(" AND p.jenis_pesanan = ? ");
        }

        if (!status.equals("Semua")) {
            sql.append(" AND p.status_pesanan = ? ");
        }

        sql.append(" ORDER BY p.tgl_masuk DESC ");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int index = 1;

            if (!mulai.isEmpty()) {
                ps.setDate(index++, Date.valueOf(mulai));
            }

            if (!akhir.isEmpty()) {
                ps.setDate(index++, Date.valueOf(akhir));
            }

            if (!jenis.equals("Semua")) {
                ps.setString(index++, jenis);
            }

            if (!status.equals("Semua")) {
                ps.setString(index++, status);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_pesanan"),
                        rs.getString("nama_user"),
                        rs.getDate("tgl_masuk"),
                        rs.getString("jenis_pesanan"),
                        rs.getString("status_pesanan"),
                        formatRupiah.format(
                            rs.getBigDecimal("total_harga")
                        )
                    });
                }
            }

            hitungRingkasan(conn, mulai, akhir);

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                this,
                "Format tanggal harus YYYY-MM-DD.\nContoh: 2026-12-04"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal mengambil laporan: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }

    private void hitungRingkasan(
        Connection conn, String mulai, String akhir
    ) throws SQLException {

        StringBuilder sql = new StringBuilder("""
            SELECT
                COUNT(*) AS total,
                COUNT(*) FILTER (
                    WHERE LOWER(status_pesanan) = 'selesai'
                ) AS selesai,
                COUNT(*) FILTER (
                    WHERE LOWER(status_pesanan) <> 'selesai'
                ) AS diproses,
                COALESCE(
                    SUM(total_harga) FILTER (
                        WHERE LOWER(status_pesanan) = 'selesai'
                    ), 0
                ) AS pendapatan
            FROM pesanan
            WHERE 1=1
        """);

        if (!mulai.isEmpty()) {
            sql.append(" AND tgl_masuk >= ? ");
        }

        if (!akhir.isEmpty()) {
            sql.append(" AND tgl_masuk <= ? ");
        }

        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int index = 1;

            if (!mulai.isEmpty()) {
                ps.setDate(index++, Date.valueOf(mulai));
            }

            if (!akhir.isEmpty()) {
                ps.setDate(index++, Date.valueOf(akhir));
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    lblTotalPesanan.setText(
                        rs.getString("total")
                    );

                    lblPesananSelesai.setText(
                        rs.getString("selesai")
                    );

                    lblPesananDiproses.setText(
                        rs.getString("diproses")
                    );

                    lblPendapatan.setText(
                        formatRupiah.format(
                            rs.getBigDecimal("pendapatan")
                        )
                    );
                }
            }
        }
    }

    private void cetakLaporan() {
        try {
            boolean berhasil = tabel.print();
            if (berhasil) {
                JOptionPane.showMessageDialog(
                    this, "Laporan berhasil dicetak."
                );
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal mencetak laporan: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new LaporanPesananFrame().setVisible(true)
        );
    }
}
