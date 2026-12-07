package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import model.User;
import repository.UserConnectRepository;
import service.UserService;

public class KelolaUserFrame extends JFrame {
    private static final Color WARNA_UTAMA = new Color(0, 83, 116);
    private static final Color WARNA_BACKGROUND = new Color(243, 247, 250);

    private final UserService userService = new UserService(new UserConnectRepository());
    private final DefaultTableModel model;
    private final JTable tabelUser;
    private final JTextField txtCari = new JTextField();
    private final JLabel lblTotal = new JLabel("Total User: 0");
    private final JButton btnEdit = new JButton("Edit User");
    private final JButton btnHapus = new JButton("Hapus User");

    public KelolaUserFrame() {
        setTitle("SI-MALA | Kelola User");
        setSize(950, 620);
        setMinimumSize(new Dimension(760, 500));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel utama = new JPanel(new BorderLayout(15, 15));
        utama.setBackground(WARNA_BACKGROUND);
        utama.setBorder(BorderFactory.createEmptyBorder(22, 25, 20, 25));

        JLabel judul = new JLabel("Kelola User");
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setForeground(WARNA_UTAMA);

        JLabel subjudul = new JLabel("Lihat dan kelola data pengguna SI-MALA");
        JPanel panelJudul = new JPanel(new GridLayout(2, 1, 0, 5));
        panelJudul.setOpaque(false);
        panelJudul.add(judul);
        panelJudul.add(subjudul);
        utama.add(panelJudul, BorderLayout.NORTH);

        JPanel panelCari = new JPanel(new BorderLayout(8, 0));
        panelCari.setOpaque(false);
        panelCari.add(new JLabel("Cari user"), BorderLayout.WEST);
        panelCari.add(txtCari, BorderLayout.CENTER);

        JButton btnCari = new JButton("Cari");
        warnaiTombol(btnCari, WARNA_UTAMA);
        panelCari.add(btnCari, BorderLayout.EAST);

        String[] kolom = { "ID", "Nama User", "Email", "Role", "No. HP", "Alamat" };
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelUser = new JTable(model);
        tabelUser.setRowHeight(30);
        tabelUser.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelUser.setAutoCreateRowSorter(true);
        tabelUser.getColumnModel().getColumn(0).setPreferredWidth(55);
        tabelUser.getColumnModel().getColumn(1).setPreferredWidth(180);
        tabelUser.getColumnModel().getColumn(2).setPreferredWidth(200);
        tabelUser.getColumnModel().getColumn(5).setPreferredWidth(200);

        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelAksi.setOpaque(false);

        JButton btnTambah = new JButton("+ Tambah User");
        warnaiTombol(btnTambah, WARNA_UTAMA);
        warnaiTombol(btnEdit, new Color(65, 110, 135));
        warnaiTombol(btnHapus, new Color(190, 60, 60));
        btnEdit.setEnabled(false);
        btnHapus.setEnabled(false);
        panelAksi.add(btnTambah);
        panelAksi.add(btnEdit);
        panelAksi.add(btnHapus);

        JPanel panelAtasTabel = new JPanel(new BorderLayout(0, 12));
        panelAtasTabel.setOpaque(false);
        panelAtasTabel.add(panelCari, BorderLayout.NORTH);
        panelAtasTabel.add(panelAksi, BorderLayout.SOUTH);

        JPanel panelTabel = new JPanel(new BorderLayout(0, 10));
        panelTabel.setOpaque(false);
        panelTabel.add(panelAtasTabel, BorderLayout.NORTH);
        panelTabel.add(new JScrollPane(tabelUser), BorderLayout.CENTER);
        utama.add(panelTabel, BorderLayout.CENTER);

        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(WARNA_UTAMA);
        lblTotal.setHorizontalAlignment(SwingConstants.LEFT);
        utama.add(lblTotal, BorderLayout.SOUTH);
        setContentPane(utama);

        btnCari.addActionListener(e -> tampilkanData());
        txtCari.addActionListener(e -> tampilkanData());
        btnTambah.addActionListener(e -> bukaForm(null));
        btnEdit.addActionListener(e -> editUserTerpilih());
        btnHapus.addActionListener(e -> hapusUserTerpilih());

        tabelUser.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                boolean adaPilihan = tabelUser.getSelectedRow() != -1;
                btnEdit.setEnabled(adaPilihan);
                btnHapus.setEnabled(adaPilihan);
            }
        });
        tabelUser.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2 && tabelUser.getSelectedRow() != -1) {
                    editUserTerpilih();
                }
            }
        });

        tampilkanData();
    }

    private void tampilkanData() {
        try {
            List<User> daftar = userService.cari(txtCari.getText());
            model.setRowCount(0);
            for (User user : daftar) {
                model.addRow(new Object[] {
                        user.getIdUser(),
                        user.getNamaUser(),
                        user.getEmail(),
                        user.getRole(),
                        user.getNoHp(),
                        user.getAlamat() == null ? "-" : user.getAlamat()
                });
            }
            lblTotal.setText("Total User: " + model.getRowCount());
        } catch (RuntimeException ex) {
            tampilkanError("Gagal mengambil data user", ex);
        }
    }

    private void editUserTerpilih() {
        int id = idUserTerpilih();
        if (id == -1) {
            peringatan("Pilih user yang ingin diedit terlebih dahulu.");
            return;
        }

        try {
            User user = userService.ambil(id);
            if (user == null) {
                peringatan("Data user sudah tidak ada.");
                tampilkanData();
                return;
            }
            bukaForm(user);
        } catch (RuntimeException ex) {
            tampilkanError("Gagal mengambil detail user", ex);
        }
    }

    private void bukaForm(User user) {
        UserFormDialog dialog = new UserFormDialog(this, userService, user, this::tampilkanData);
        dialog.setVisible(true);
    }

    private void hapusUserTerpilih() {
        int id = idUserTerpilih();
        if (id == -1) {
            peringatan("Pilih user yang ingin dihapus terlebih dahulu.");
            return;
        }

        int baris = tabelUser.convertRowIndexToModel(tabelUser.getSelectedRow());
        String nama = String.valueOf(model.getValueAt(baris, 1));
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus user " + nama + "?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            userService.hapus(id);
            JOptionPane.showMessageDialog(this, "User berhasil dihapus.", "Informasi",
                    JOptionPane.INFORMATION_MESSAGE);
            tampilkanData();
        } catch (RuntimeException ex) {
            if (ex.getCause() instanceof java.sql.SQLException
                    && "23503".equals(((java.sql.SQLException) ex.getCause()).getSQLState())) {
                peringatan("User tidak bisa dihapus karena datanya masih dipakai, misalnya di tabel pesanan.");
            } else {
                tampilkanError("Gagal menghapus user", ex);
            }
        }
    }

    private int idUserTerpilih() {
        int barisTerpilih = tabelUser.getSelectedRow();
        if (barisTerpilih == -1) {
            return -1;
        }
        int barisModel = tabelUser.convertRowIndexToModel(barisTerpilih);
        return (int) model.getValueAt(barisModel, 0);
    }

    private void warnaiTombol(JButton tombol, Color warna) {
        tombol.setBackground(warna);
        tombol.setForeground(Color.WHITE);
        tombol.setOpaque(true);
        tombol.setContentAreaFilled(true);
        tombol.setBorderPainted(false);
        tombol.setFocusPainted(false);
        tombol.setFont(new Font("Arial", Font.BOLD, 13));
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(String pesan, RuntimeException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(
                this,
                pesan + ":\n" + ex.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE);
    }
}