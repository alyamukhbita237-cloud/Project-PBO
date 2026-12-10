
package view;

import model.User;
import model.Layanan;
import model.Pesanan;
import model.DetailPesanan;

import repository.PesananConnectRepository;
import service.PesananService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import repository.PembayaranRepository;
import repository.PembayaranConnectRepository;
import service.PembayaranService;

public class TambahPesananFrame extends JFrame {

        // Service
        private final PesananService service;

        // Komponen form
        private JComboBox<User> cmbPelanggan;
        private JComboBox<String> cmbJenisPesanan;
        private JComboBox<Layanan> cmbLayanan;

        private JTextField txtAlamat;
        private JSpinner spnJumlah;

        // Tabel detail
        private JTable tabelDetail;
        private DefaultTableModel model;

        // Total
        private JLabel lblTotal;

        // Menyimpan detail pesanan sementara
        private final List<DetailPesanan> daftarDetail = new ArrayList<>();

        // Format rupiah
        private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        public TambahPesananFrame() {
                // Membuat service dengan repository JDBC
                service = new PesananService(new PesananConnectRepository());

                setTitle("SI-MALA | Tambah Pesanan");
                setSize(1000, 750);
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                setLocationRelativeTo(null);

                // Panel utama
                JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
                panelUtama.setBackground(new Color(243, 247, 250));
                panelUtama.setBorder(
                                BorderFactory.createEmptyBorder(20, 25, 20, 25));

                // =========================
                // JUDUL
                // =========================

                JLabel lblJudul = new JLabel("Tambah Pesanan");
                lblJudul.setFont(new Font("Arial", Font.BOLD, 28));
                lblJudul.setForeground(new Color(0, 83, 116));

                JLabel lblSubjudul = new JLabel(
                                "Masukkan data pesanan laundry");

                JPanel panelJudul = new JPanel(
                                new GridLayout(2, 1, 0, 5));

                panelJudul.setOpaque(false);
                panelJudul.add(lblJudul);
                panelJudul.add(lblSubjudul);

                panelUtama.add(panelJudul, BorderLayout.NORTH);

                // =========================
                // FORM
                // =========================

                JPanel panelForm = new JPanel(
                                new GridLayout(0, 2, 15, 12));

                panelForm.setBackground(Color.WHITE);
                panelForm.setBorder(
                                BorderFactory.createEmptyBorder(20, 20, 20, 20));

                cmbPelanggan = new JComboBox<>();
                cmbJenisPesanan = new JComboBox<>(
                                new String[] { "Walk-in", "Antar-Jemput" });

                cmbLayanan = new JComboBox<>();

                txtAlamat = new JTextField();

                spnJumlah = new JSpinner(
                                new SpinnerNumberModel(1, 1, 100, 1));

                panelForm.add(new JLabel("Pelanggan"));
                panelForm.add(cmbPelanggan);

                panelForm.add(new JLabel("Jenis Pesanan"));
                panelForm.add(cmbJenisPesanan);

                panelForm.add(new JLabel("Alamat Antar-Jemput"));
                panelForm.add(txtAlamat);

                panelForm.add(new JLabel("Layanan"));
                panelForm.add(cmbLayanan);

                panelForm.add(new JLabel("Jumlah / Berat"));
                panelForm.add(spnJumlah);

                // Tombol tambah layanan
                JButton btnTambah = new JButton("Tambah Pesanan");
                warnaiTombol(btnTambah, new Color(0, 83, 116));

                panelForm.add(new JLabel(""));
                panelForm.add(btnTambah);

                // =========================
                // TABEL DETAIL PESANAN
                // =========================

                String[] kolom = {
                                "Layanan",
                                "Jumlah",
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
                tabelDetail.setRowHeight(30);

                JScrollPane scrollTabel = new JScrollPane(tabelDetail);

                // =========================
                // PANEL TENGAH
                // =========================

                JPanel panelTengah = new JPanel(
                                new BorderLayout(0, 15));

                panelTengah.setOpaque(false);
                panelTengah.add(panelForm, BorderLayout.NORTH);
                panelTengah.add(scrollTabel, BorderLayout.CENTER);

                panelUtama.add(panelTengah, BorderLayout.CENTER);

                // =========================
                // PANEL BAWAH
                // =========================

                JPanel panelBawah = new JPanel(new BorderLayout());
                panelBawah.setOpaque(false);

                lblTotal = new JLabel("Total: Rp0");
                lblTotal.setFont(new Font("Arial", Font.BOLD, 22));
                lblTotal.setForeground(new Color(0, 83, 116));

                JButton btnBatal = new JButton("Batal");
                JButton btnSimpan = new JButton("Tambahkan Metode Pembayaran");

                warnaiTombol(btnSimpan, new Color(0, 83, 116));

                JPanel panelTombol = new JPanel(
                                new FlowLayout(FlowLayout.RIGHT));

                panelTombol.setOpaque(false);
                panelTombol.add(btnBatal);
                panelTombol.add(btnSimpan);

                panelBawah.add(lblTotal, BorderLayout.WEST);
                panelBawah.add(panelTombol, BorderLayout.EAST);

                panelUtama.add(panelBawah, BorderLayout.SOUTH);

                add(panelUtama);

                // =========================
                // LOAD DATA
                // =========================

                loadPelanggan();
                loadLayanan();

                // =========================
                // EVENT
                // =========================

                btnTambah.addActionListener(e -> tambahLayanan());

                btnBatal.addActionListener(e -> dispose());

                btnSimpan.addActionListener(e -> simpanPesanan());

                cmbJenisPesanan.addActionListener(e -> {

                        boolean antarJemput = "Antar-Jemput".equals(
                                        cmbJenisPesanan.getSelectedItem());

                        txtAlamat.setEnabled(antarJemput);

                        if (!antarJemput) {
                                txtAlamat.setText("");
                        }
                });

                txtAlamat.setEnabled(false);
        }

        // =========================
        // WARNA TOMBOL
        // =========================

        private void warnaiTombol(JButton tombol, Color warna) {

                tombol.setBackground(warna);
                tombol.setForeground(Color.WHITE);
                tombol.setOpaque(true);
                tombol.setContentAreaFilled(true);
                tombol.setBorderPainted(false);
                tombol.setFocusPainted(false);
        }

        // =========================
        // LOAD PELANGGAN
        // =========================

        private void loadPelanggan() {

                try {

                        cmbPelanggan.removeAllItems();

                        List<User> daftarPelanggan = service.getAllPelanggan();

                        for (User pelanggan : daftarPelanggan) {
                                cmbPelanggan.addItem(pelanggan);
                        }

                        if (daftarPelanggan.isEmpty()) {
                                JOptionPane.showMessageDialog(
                                                this,
                                                "Belum ada data pelanggan.");
                        }

                } catch (SQLException e) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Gagal mengambil data pelanggan:\n" + e.getMessage(),
                                        "Kesalahan",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }

        // =========================
        // LOAD LAYANAN
        // =========================

        private void loadLayanan() {

                try {

                        cmbLayanan.removeAllItems();

                        List<Layanan> daftarLayanan = service.getAllLayanan();

                        for (Layanan layanan : daftarLayanan) {
                                cmbLayanan.addItem(layanan);
                        }

                } catch (SQLException e) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Gagal mengambil data layanan:\n" + e.getMessage(),
                                        "Kesalahan",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }

        // =========================
        // TAMBAH LAYANAN
        // =========================

        private void tambahLayanan() {

                Layanan layanan = (Layanan) cmbLayanan.getSelectedItem();

                if (layanan == null) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Pilih layanan terlebih dahulu!");

                        return;
                }

                int jumlah = (int) spnJumlah.getValue();

                BigDecimal jumlahDecimal = BigDecimal.valueOf(jumlah);

                BigDecimal subtotal = layanan.getHargaPerLayanan().multiply(jumlahDecimal);

                // Membuat objek detail pesanan
                DetailPesanan detail = new DetailPesanan(
                                0,
                                layanan,
                                jumlahDecimal,
                                subtotal);

                daftarDetail.add(detail);

                // Menampilkan ke tabel
                model.addRow(new Object[] {
                                layanan.getJenisLayanan(),
                                jumlah,
                                formatRupiah.format(layanan.getHargaPerLayanan()),
                                formatRupiah.format(subtotal)
                });

                hitungTotal();
        }

        // =========================
        // HITUNG TOTAL
        // =========================

        private BigDecimal hitungTotal() {

                BigDecimal total = BigDecimal.ZERO;

                for (DetailPesanan detail : daftarDetail) {

                        total = total.add(detail.getSubtotal());
                }

                lblTotal.setText(
                                "Total: " + formatRupiah.format(total));

                return total;
        }

        // =========================
        // SIMPAN PESANAN
        // =========================

        private void simpanPesanan() {

                User pelanggan = (User) cmbPelanggan.getSelectedItem();

                if (pelanggan == null) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Pilih pelanggan terlebih dahulu!");

                        return;
                }

                if (daftarDetail.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Tambahkan minimal satu layanan!");

                        return;
                }

                String jenisPesanan = (String) cmbJenisPesanan.getSelectedItem();

                String alamat = txtAlamat.getText().trim();

                if ("Antar-Jemput".equals(jenisPesanan)
                                && alamat.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Masukkan alamat antar-jemput!");

                        return;
                }

                // Membuat objek pesanan
                Pesanan pesanan = new Pesanan();

                pesanan.setPelanggan(pelanggan);
                pesanan.setJenisPesanan(jenisPesanan);
                pesanan.setTglMasuk(
                                Date.valueOf(LocalDate.now()));

                pesanan.setAlamatAntarJemput(
                                "Antar-Jemput".equals(jenisPesanan)
                                                ? alamat
                                                : null);

                pesanan.setStatusPesanan("Menunggu");
                pesanan.setDetailPesanan(
                                new ArrayList<>(daftarDetail));

                BigDecimal totalHarga = hitungTotal();
                pesanan.setTotalHarga(totalHarga);

                try {

                        // View hanya memanggil service.
                        // Validasi, hitung ulang, dan penyimpanan dilakukan di layer berikutnya.
                        int idPesanan = service.simpanPesanan(pesanan);

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Pesanan berhasil disimpan!\n"
                                                        + "ID Pesanan: " + idPesanan);

                        PembayaranRepository pembayaranRepository = new PembayaranConnectRepository();

                        PembayaranService pembayaranService = new PembayaranService(pembayaranRepository);

                        new PembayaranFrame(
                                        idPesanan,
                                        pelanggan.getNamaUser(),
                                        jenisPesanan,
                                        totalHarga,
                                        pembayaranService).setVisible(true);
                        dispose();

                } catch (SQLException | IllegalArgumentException e) {

                        JOptionPane.showMessageDialog(
                                        this,
                                        "Gagal menyimpan pesanan:\n" + e.getMessage(),
                                        "Kesalahan",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }
}
