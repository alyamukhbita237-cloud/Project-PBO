package view;

import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.User;
import repository.UserConnectRepository;
import service.UserService;

public class KelolaUserFrame extends JFrame {
    private final UserService userService = new UserService(new UserConnectRepository());
    private JTextField txtIdUser;
    private JTextField txtNama;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JTextField txtNoHp;
    private JTextField txtAlamat;
    private JTextField txtCari;
    private JTable tabelUser;
    private DefaultTableModel model;
    private JLabel lblTotal;
    private final Color warnaUtama = new Color(0, 83, 116);
    private final Color warnaBackground = new Color(243, 247, 250);

    public KelolaUserFrame() {
        setTitle("SI-MALA | Kelola User");
        setSize(850, 720);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBackground(warnaBackground);
        panelUtama.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Judul
        JLabel lblJudul = new JLabel("Kelola User");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));
        lblJudul.setForeground(warnaUtama);
        JLabel lblSubjudul = new JLabel("Silakan isi dan kelola data user SI-MALA");
        JPanel panelJudul = new JPanel(new GridLayout(2, 1, 0, 5));
        panelJudul.setOpaque(false);
        panelJudul.add(lblJudul);
        panelJudul.add(lblSubjudul);
        panelUtama.add(panelJudul, BorderLayout.NORTH);

        // Form data user
        JPanel panelForm = new JPanel(new GridLayout(0, 2, 15, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        txtIdUser = new JTextField();
        txtIdUser.setEditable(false);
        txtNama = new JTextField();
        txtEmail = new JTextField();
        txtPassword = new JPasswordField();
        cmbRole = new JComboBox<>(new String[] { "Pelanggan", "Admin" });
        txtNoHp = new JTextField();
        txtAlamat = new JTextField();

        // Password dengan opsi tampilkan
        char karakterSamaran = txtPassword.getEchoChar();
        JCheckBox chkLihat = new JCheckBox("Lihat");
        chkLihat.setOpaque(false);
        chkLihat.addActionListener(e -> txtPassword.setEchoChar(chkLihat.isSelected() ? (char) 0 : karakterSamaran));
        JPanel panelPassword = new JPanel(new BorderLayout(5, 0));
        panelPassword.setOpaque(false);
        panelPassword.add(txtPassword, BorderLayout.CENTER);
        panelPassword.add(chkLihat, BorderLayout.EAST);

        tambahBaris(panelForm, "ID User (otomatis)", txtIdUser);
        tambahBaris(panelForm, "Nama User", txtNama);
        tambahBaris(panelForm, "Email", txtEmail);
        tambahBaris(panelForm, "Password", panelPassword);
        tambahBaris(panelForm, "Role", cmbRole);
        tambahBaris(panelForm, "No. HP", txtNoHp);
        tambahBaris(panelForm, "Alamat (opsional)", txtAlamat);

        JButton btnBaru = new JButton("Kosongkan Form");
        warnaiTombol(btnBaru, warnaUtama);
        tambahBaris(panelForm, "", btnBaru);

        txtCari = new JTextField();
        JButton btnCari = new JButton("Cari");
        JPanel panelCari = new JPanel(new BorderLayout(8, 0));
        panelCari.setOpaque(false);
        panelCari.add(new JLabel("Cari User"), BorderLayout.WEST);
        panelCari.add(txtCari, BorderLayout.CENTER);
        panelCari.add(btnCari, BorderLayout.EAST);

        String[] kolom = { "ID", "No", "Nama User", "Email", "Role", "No. HP", "Alamat" };

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelUser = new JTable(model);
        tabelUser.moveColumn(1, 0);
        tabelUser.setRowHeight(28);
        tabelUser.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelUser.getColumnModel().getColumn(0).setPreferredWidth(40); // No
        tabelUser.getColumnModel().getColumn(1).setPreferredWidth(40); // ID
        tabelUser.getColumnModel().getColumn(3).setPreferredWidth(170); // Email

        JScrollPane scrollTabel = new JScrollPane(tabelUser);

        JButton btnHapus = new JButton("Hapus User");
        warnaiTombol(btnHapus, new Color(190, 60, 60));

        JPanel panelAksiTabel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelAksiTabel.setOpaque(false);
        panelAksiTabel.add(btnHapus);

        JPanel panelTabel = new JPanel(new BorderLayout(0, 5));
        panelTabel.setOpaque(false);
        panelTabel.add(panelCari, BorderLayout.NORTH);
        panelTabel.add(scrollTabel, BorderLayout.CENTER);
        panelTabel.add(panelAksiTabel, BorderLayout.SOUTH);

        JPanel panelTengah = new JPanel(new BorderLayout(0, 12));
        panelTengah.setOpaque(false);
        panelTengah.add(panelForm, BorderLayout.NORTH);
        panelTengah.add(panelTabel, BorderLayout.CENTER);

        panelUtama.add(panelTengah, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setOpaque(false);

        lblTotal = new JLabel("Total User: 0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 20));
        lblTotal.setForeground(warnaUtama);

        JButton btnBatal = new JButton("Batal");
        JButton btnSimpan = new JButton("Simpan User");
        warnaiTombol(btnSimpan, warnaUtama);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTombol.setOpaque(false);
        panelTombol.add(btnBatal);
        panelTombol.add(btnSimpan);

        panelBawah.add(lblTotal, BorderLayout.WEST);
        panelBawah.add(panelTombol, BorderLayout.EAST);
        panelUtama.add(panelBawah, BorderLayout.SOUTH);

        add(panelUtama);

        btnSimpan.addActionListener(e -> simpanUser());
        btnHapus.addActionListener(e -> hapusUser());
        btnBaru.addActionListener(e -> kosongkanForm());
        btnBatal.addActionListener(e -> dispose());
        btnCari.addActionListener(e -> tampilkanData());
        txtCari.addActionListener(e -> tampilkanData());

        tabelUser.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelUser.getSelectedRow() != -1) {
                isiForm();
            }
        });
        tampilkanData();
    }

    private void tambahBaris(JPanel panel, String label, JComponent isian) {
        panel.add(new JLabel(label));
        panel.add(isian);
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

    private void tampilkanData() {
        try {
            List<User> daftar = userService.cari(txtCari.getText());
            model.setRowCount(0);
            for (User u : daftar) {
                model.addRow(new Object[] {
                        u.getIdUser(),
                        model.getRowCount() + 1,
                        u.getNamaUser(),
                        u.getEmail(),
                        u.getRole(),
                        u.getNoHp(),
                        u.getAlamat() == null ? "-" : u.getAlamat()
                });
            }
            lblTotal.setText("Total User: " + model.getRowCount());
        } catch (RuntimeException ex) {
            tampilkanError("Gagal mengambil data user", ex);
        }
    }

    private void isiForm() {
        int id = (int) model.getValueAt(tabelUser.getSelectedRow(), 0);
        try {
            User u = userService.ambil(id);
            if (u == null) {
                peringatan("Data user sudah tidak ada.");
                return;
            }
            txtIdUser.setText(String.valueOf(u.getIdUser()));
            txtNama.setText(u.getNamaUser());
            txtEmail.setText(u.getEmail());
            txtPassword.setText("");
            pilihRole(u.getRole());
            txtNoHp.setText(u.getNoHp());
            txtAlamat.setText(u.getAlamat());
        } catch (RuntimeException ex) {
            tampilkanError("Gagal mengambil detail user", ex);
        }
    }

    private void pilihRole(String role) {
        DefaultComboBoxModel<String> pilihan = (DefaultComboBoxModel<String>) cmbRole.getModel();
        if (pilihan.getIndexOf(role) == -1) {
            pilihan.addElement(role);
        }
        cmbRole.setSelectedItem(role);
    }

    private void simpanUser() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String noHp = txtNoHp.getText().trim();
        String alamat = txtAlamat.getText().trim();

        int id = txtIdUser.getText().isEmpty() ? 0 : Integer.parseInt(txtIdUser.getText());
        User u = new User(id, nama, email, password, (String) cmbRole.getSelectedItem(), noHp,
                alamat.isEmpty() ? null : alamat);

        try {
            if (!konfirmasi(id == 0 ? "Simpan user baru?" : "Simpan perubahan data user?")) {
                return;
            }
            userService.simpan(u);
            informasi("Data user berhasil disimpan!");
            kosongkanForm();
            tampilkanData();
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (RuntimeException ex) {
            tampilkanGagalSimpan(ex);
        }
    }

    private void tampilkanGagalSimpan(RuntimeException ex) {
        String kode = "";
        if (ex.getCause() instanceof SQLException) {
            kode = String.valueOf(((SQLException) ex.getCause()).getSQLState());
        }
        String alasan;

        switch (kode) {
            case "23505":
                alasan = "Ada data yang sama dengan data di database " + "(bisa ID atau kolom lain yang harus unik)";
                break;
            case "23502":
                alasan = "Ada kolom wajib di database yang masih kosong";
                break;
            case "23514":
            case "22P02":
                alasan = "Ada nilai yang ditolak database, cek Role";
                break;
            case "22001":
                alasan = "Ada isian yang terlalu panjang";
                break;
            case "42501":
                alasan = "Akun database tidak punya izin menyimpan";
                break;
            default:
                alasan = "Gagal menyimpan user";
        }
        tampilkanError(alasan, ex);
    }

    private void hapusUser() {
        int baris = tabelUser.getSelectedRow();
        if (baris == -1) {
            peringatan("Pilih user yang ingin dihapus terlebih dahulu!");
            return;
        }

        String nama = (String) model.getValueAt(baris, 2);
        if (!konfirmasi("Yakin ingin menghapus user " + nama + "?")) {
            return;
        }

        int id = (int) model.getValueAt(baris, 0);
        try {
            userService.hapus(id);
            informasi("User berhasil dihapus!");
            kosongkanForm();
            tampilkanData();

        } catch (RuntimeException ex) {
            if (ex.getCause() instanceof SQLException && "23503".equals(((SQLException) ex.getCause()).getSQLState())) {
                peringatan("User tidak bisa dihapus karena datanya " + "masih dipakai, misalnya di tabel pesanan.");
            } else {
                tampilkanError("Gagal menghapus user", ex);
            }
        }
    }

    private void kosongkanForm() {
        tabelUser.clearSelection();
        txtIdUser.setText("");
        txtNama.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        cmbRole.setSelectedIndex(0);
        txtNoHp.setText("");
        txtAlamat.setText("");
        txtNama.requestFocus();
    }

    private boolean konfirmasi(String pesan) {
        return JOptionPane.showConfirmDialog(this, pesan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void informasi(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void tampilkanError(String pesan, RuntimeException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, pesan + ":\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}