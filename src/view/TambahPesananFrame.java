
package view;

import config.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.math.BigDecimal;

public class TambahPesananFrame extends JFrame {

    private JComboBox<PelangganItem> cmbPelanggan;
    private JComboBox<String> cmbJenisPesanan;
    private JComboBox<LayananItem> cmbLayanan;

    private JTextField txtAlamat;
    private JSpinner spnJumlah;

    private JTable tabelDetail;
    private DefaultTableModel model;

    private JLabel lblTotal;

    // Data pelanggan dari database
    private static class PelangganItem {
        int id;
        String nama;

        PelangganItem(int id, String nama) {
            this.id = id;
            this.nama = nama;
        }

        @Override
        public String toString() {
            return nama;
        }
    }

    // Data layanan dari database
    private static class LayananItem {
        int id;
        String nama;
        BigDecimal harga;

        LayananItem(int id, String nama, BigDecimal harga) {
            this.id = id;
            this.nama = nama;
            this.harga = harga;
        }

        @Override
        public String toString() {
            return nama + " - Rp" + harga.toPlainString();
        }
    }

    public TambahPesananFrame() {

        setTitle("SI-MALA | Tambah Pesanan");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBackground(new Color(243, 247, 250));
        panelUtama.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // Judul
        JLabel lblJudul = new JLabel("Tambah Pesanan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));
        lblJudul.setForeground(new Color(0, 83, 116));

        JLabel lblSubjudul = new JLabel(
            "Masukkan data pesanan laundry"
        );

        JPanel panelJudul = new JPanel(
            new GridLayout(2, 1, 0, 5)
        );
        panelJudul.setOpaque(false);
        panelJudul.add(lblJudul);
        panelJudul.add(lblSubjudul);

        panelUtama.add(panelJudul, BorderLayout.NORTH);

        // Form
        JPanel panelForm = new JPanel(
            new GridLayout(0, 2, 15, 12)
        );
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        cmbPelanggan = new JComboBox<>();

        cmbJenisPesanan = new JComboBox<>(
            new String[]{
                "Walk-in",
                "Antar-Jemput"
            }
        );

        txtAlamat = new JTextField();

        cmbLayanan = new JComboBox<>();

        spnJumlah = new JSpinner(
            new SpinnerNumberModel(1, 1, 100, 1)
        );

        panelForm.add(new JLabel("Pelanggan"));
        panelForm.add(cmbPelanggan);

        panelForm.add(new JLabel("Jenis Pesanan"));
        panelForm.add(cmbJenisPesanan);

        panelForm.add(new JLabel("Alamat Antar-Jemput"));
        panelForm.add(txtAlamat);

        panelForm.add(new JLabel("Layanan"));
        panelForm.add(cmbLayanan);

        panelForm.add(new JLabel("Jumlah / Berat (kg)"));
        panelForm.add(spnJumlah);

        // Tombol tambah layanan
        JButton btnTambah = new JButton("Tambah Pesanan");
        btnTambah.setBackground(new Color(0, 83, 116));
        btnTambah.setForeground(Color.BLACK);
        btnTambah.setFocusPainted(false);

        panelForm.add(new JLabel(""));
        panelForm.add(btnTambah);

        // Tabel detail pesanan
        String[] kolom = {
            "ID Layanan",
            "Layanan",
            "Jumlah (kg)",
            "Harga",
            "Subtotal"
        };

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelDetail = new JTable(model);
        tabelDetail.setRowHeight(28);

        // Sembunyikan kolom ID layanan
        tabelDetail.getColumnModel().getColumn(0)
            .setMinWidth(0);
        tabelDetail.getColumnModel().getColumn(0)
            .setMaxWidth(0);
        tabelDetail.getColumnModel().getColumn(0)
            .setWidth(0);

        JScrollPane scrollTabel = new JScrollPane(tabelDetail);

        // Panel tengah
        JPanel panelTengah = new JPanel(
            new BorderLayout(0, 15)
        );
        panelTengah.setOpaque(false);

        panelTengah.add(panelForm, BorderLayout.NORTH);
        panelTengah.add(scrollTabel, BorderLayout.CENTER);

        panelUtama.add(panelTengah, BorderLayout.CENTER);

        // Panel bawah
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setOpaque(false);

        lblTotal = new JLabel("Total: Rp0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 20));
        lblTotal.setForeground(new Color(0, 83, 116));

        JButton btnBatal = new JButton("Batal");
        JButton btnSimpan = new JButton("Tambahkan Metode Pembayaran");

        btnSimpan.setBackground(new Color(0, 83, 116));
        btnSimpan.setForeground(Color.BLACK);
        btnSimpan.setFocusPainted(false);

        JPanel panelTombol = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );
        panelTombol.setOpaque(false);

        panelTombol.add(btnBatal);
        panelTombol.add(btnSimpan);

        panelBawah.add(lblTotal, BorderLayout.WEST);
        panelBawah.add(panelTombol, BorderLayout.EAST);

        panelUtama.add(panelBawah, BorderLayout.SOUTH);

        add(panelUtama);

        // Ambil data dari database
        loadPelanggan();
        loadLayanan();

        // Event tombol tambah layanan
        btnTambah.addActionListener(e -> tambahLayanan());

        // Event tombol batal
        btnBatal.addActionListener(e -> dispose());

        // Event tombol simpan
        btnSimpan.addActionListener(e -> simpanPesanan());

        // Alamat hanya diperlukan untuk antar-jemput
        cmbJenisPesanan.addActionListener(e -> {
            boolean antarJemput =
                "Antar-Jemput".equals(
                    cmbJenisPesanan.getSelectedItem()
                );

            txtAlamat.setEnabled(antarJemput);

            if (!antarJemput) {
                txtAlamat.setText("");
            }
        });

        txtAlamat.setEnabled(false);
    }

    // Mengambil pelanggan dari tabel users
    private void loadPelanggan() {

        String sql = "SELECT id_user, nama_user FROM users WHERE role = 'pelanggan' ORDER BY nama_user";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            cmbPelanggan.removeAllItems();

            while (rs.next()) {
                cmbPelanggan.addItem(
                    new PelangganItem(
                        rs.getInt("id_user"),
                        rs.getString("nama_user")
                    )
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal mengambil data pelanggan:\n"
                + e.getMessage()
            );
        }
    }

    // Mengambil layanan dari tabel layanan
    private void loadLayanan() {

        String sql =
            "SELECT id_layanan, jenis_layanan, " +
            "harga_per_layanan " +
            "FROM layanan " +
            "ORDER BY id_layanan";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            cmbLayanan.removeAllItems();

            while (rs.next()) {
                cmbLayanan.addItem(
                    new LayananItem(
                        rs.getInt("id_layanan"),
                        rs.getString("jenis_layanan"),
                        rs.getBigDecimal("harga_per_layanan")
                    )
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal mengambil data layanan:\n"
                + e.getMessage()
            );
        }
    }

    // Menambahkan layanan ke tabel detail sementara
    private void tambahLayanan() {

        LayananItem layanan =
            (LayananItem) cmbLayanan.getSelectedItem();

        if (layanan == null) {
            JOptionPane.showMessageDialog(
                this,
                "Pilih layanan terlebih dahulu!"
            );
            return;
        }

        int jumlah = (int) spnJumlah.getValue();

        BigDecimal subtotal = layanan.harga.multiply(
            BigDecimal.valueOf(jumlah)
        );

        model.addRow(new Object[]{
            layanan.id,
            layanan.nama,
            jumlah,
            layanan.harga,
            subtotal
        });

        hitungTotal();
    }

    // Menghitung total seluruh layanan
    private BigDecimal hitungTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (int i = 0; i < model.getRowCount(); i++) {

            BigDecimal subtotal =
                (BigDecimal) model.getValueAt(i, 4);

            total = total.add(subtotal);
        }

        lblTotal.setText(
            "Total: Rp" + total.toPlainString()
        );

        return total;
    }

    // Menyimpan pesanan dan detail pesanan
    private void simpanPesanan() {

        PelangganItem pelanggan =
            (PelangganItem) cmbPelanggan.getSelectedItem();

        if (pelanggan == null) {
            JOptionPane.showMessageDialog(
                this,
                "Pilih pelanggan terlebih dahulu!"
            );
            return;
        }

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                this,
                "Tambahkan layanan terlebih dahulu!"
            );
            return;
        }

        String jenisPesanan =
            cmbJenisPesanan.getSelectedItem().toString();

        String alamat = txtAlamat.getText().trim();

        if (jenisPesanan.equals("Antar-Jemput")
                && alamat.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Masukkan alamat antar-jemput!"
            );
            return;
        }

        BigDecimal totalHarga = hitungTotal();

        String sqlPesanan =
            "INSERT INTO pesanan " +
            "(id_user, jenis_pesanan, tgl_masuk, " +
            "alamat_antar_jemput, status_pesanan, " +
            "waktu_update_status, total_harga) " +
            "VALUES (?, ?, CURRENT_DATE, ?, 'Menunggu', " +
            "CURRENT_TIMESTAMP, ?) " +
            "RETURNING id_pesanan";

        String sqlDetail =
            "INSERT INTO detail_pesanan " +
            "(id_pesanan, id_layanan, jumlah, subtotal) " +
            "VALUES (?, ?, ?, ?)";

        Connection conn = null;

        try {

            conn = DatabaseConnection.getConnection();

            if (conn == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Koneksi database gagal!"
                );
                return;
            }

            conn.setAutoCommit(false);

            int idPesanan;

            // Simpan data pesanan
            try (
                PreparedStatement psPesanan =
                    conn.prepareStatement(sqlPesanan)
            ) {

                psPesanan.setInt(1, pelanggan.id);
                psPesanan.setString(2, jenisPesanan);

                if (jenisPesanan.equals("Antar-Jemput")) {
                    psPesanan.setString(3, alamat);
                } else {
                    psPesanan.setNull(3, Types.VARCHAR);
                }

                psPesanan.setBigDecimal(4, totalHarga);

                try (ResultSet rs = psPesanan.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException(
                            "ID pesanan gagal didapatkan!"
                        );
                    }

                    idPesanan = rs.getInt("id_pesanan");
                }
            }

            // Simpan detail pesanan
            try (
                PreparedStatement psDetail =
                    conn.prepareStatement(sqlDetail)
            ) {

                for (int i = 0; i < model.getRowCount(); i++) {

                    int idLayanan =
                        (int) model.getValueAt(i, 0);

                    int jumlah =
                        (int) model.getValueAt(i, 2);

                    BigDecimal subtotal =
                        (BigDecimal) model.getValueAt(i, 4);

                    psDetail.setInt(1, idPesanan);
                    psDetail.setInt(2, idLayanan);
                    psDetail.setInt(3, jumlah);
                    psDetail.setBigDecimal(4, subtotal);

                    psDetail.addBatch();
                }

                psDetail.executeBatch();
            }

            // Simpan semua perubahan
            conn.commit();

            JOptionPane.showMessageDialog(
                this,
                "Pesanan berhasil disimpan!\n"
                + "ID Pesanan: " + idPesanan
            );

            // Buka halaman pembayaran
            new PembayaranFrame(
                idPesanan,
                pelanggan.nama,
                jenisPesanan,
                totalHarga
            ).setVisible(true);

            dispose();

        } catch (SQLException e) {

            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException rollbackError) {
                rollbackError.printStackTrace();
            }

            JOptionPane.showMessageDialog(
                this,
                "Gagal menyimpan pesanan:\n"
                + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TambahPesananFrame().setVisible(true);
        });
    }
}
