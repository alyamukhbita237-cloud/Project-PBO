
package view;

import model.PesananListItem;
import repository.PesananConnectRepository;
import service.PesananService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class KelolaPesananFrame extends JFrame {

    private final PesananService service;
    private final DefaultTableModel model;
    private final JTable tabel;
    private final JTextField txtCari;

    public KelolaPesananFrame() {
        service = new PesananService(new PesananConnectRepository());

        setTitle("Kelola Pesanan - SI-MALA");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel utama = new JPanel(new BorderLayout(15, 15));
        utama.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        utama.setBackground(new Color(245, 248, 251));

        JLabel judul = new JLabel("Kelola Pesanan");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(31, 76, 109));

        JLabel deskripsi = new JLabel("Daftar seluruh pesanan pelanggan SI-MALA");
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setOpaque(false);

        JPanel panelJudul = new JPanel(new GridLayout(2, 1, 0, 5));
        panelJudul.setOpaque(false);
        panelJudul.add(judul);
        panelJudul.add(deskripsi);

        JButton btnTambah = new JButton("+ Tambah Pesanan");
        btnTambah.setFont(new Font("Arial", Font.BOLD, 14));
        btnTambah.setPreferredSize(new Dimension(200, 38));


        warnaiTombol(btnTambah, new Color(31, 76, 109));

        btnTambah.addActionListener(e -> {
            TambahPesananFrame frame = new TambahPesananFrame();
            frame.setVisible(true);

            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    muatData("");
                }
            });
        });

        panelAtas.add(panelJudul, BorderLayout.WEST);
        JPanel panelAksi = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 0)
        );

        panelAksi.setOpaque(false);
        panelAksi.add(btnTambah);

        panelAtas.add(panelAksi, BorderLayout.EAST);

        JPanel panelCari = new JPanel(new BorderLayout(10, 0));
        panelCari.setOpaque(false);

        txtCari = new JTextField();
        txtCari.setFont(new Font("Arial", Font.PLAIN, 14));
        txtCari.setPreferredSize(new Dimension(300, 38));

        JButton btnCari = new JButton("Cari");

        btnCari.setFont(new Font("Arial", Font.BOLD, 14));
        btnCari.setPreferredSize(new Dimension(110, 40));

        warnaiTombol(btnCari, new Color(31, 76, 109));

        btnCari.addActionListener(e -> muatData(txtCari.getText()));

        txtCari.addActionListener(e -> muatData(txtCari.getText()));

        panelCari.add(new JLabel("Cari ID / Nama Pelanggan: "), BorderLayout.WEST);
        panelCari.add(txtCari, BorderLayout.CENTER);
        panelCari.add(btnCari, BorderLayout.EAST);

        String[] kolom = {
            "ID Pesanan", "Nama Pelanggan", "Jenis Pesanan",
            "Tanggal Masuk", "Total Harga", "Status"
        };

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(35);
        tabel.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(tabel);

        JPanel panelTengah = new JPanel(new BorderLayout(0, 15));
        panelTengah.setOpaque(false);
        panelTengah.add(panelCari, BorderLayout.NORTH);
        panelTengah.add(scroll, BorderLayout.CENTER);

        utama.add(panelAtas, BorderLayout.NORTH);
        utama.add(panelTengah, BorderLayout.CENTER);

        add(utama);

        muatData("");
    }

    private void warnaiTombol(JButton tombol, Color warnaBackground) {
    tombol.setBackground(warnaBackground);
    tombol.setForeground(Color.WHITE);

    tombol.setOpaque(true);
    tombol.setContentAreaFilled(true);
    tombol.setBorderPainted(false);
    tombol.setFocusPainted(false);
}

    private void muatData(String keyword) {
        model.setRowCount(0);

        try {
            List<PesananListItem> daftar = service.getAllPesanan(keyword);

            NumberFormat rupiah = NumberFormat.getCurrencyInstance(
                    new Locale("id", "ID")
            );

            for (PesananListItem item : daftar) {
                model.addRow(new Object[] {
                    item.getIdPesanan(),
                    item.getNamaPelanggan(),
                    item.getJenisPesanan(),
                    item.getTglMasuk(),
                    rupiah.format(item.getTotalHarga()),
                    item.getStatusPesanan()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat daftar pesanan: " + e.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
