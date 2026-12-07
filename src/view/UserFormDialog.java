package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import model.User;
import service.UserService;

public class UserFormDialog extends JDialog {
    private static final Color WARNA_UTAMA = new Color(0, 83, 116);
    private static final Color WARNA_BACKGROUND = new Color(243, 247, 250);

    private final UserService userService;
    private final User user;
    private final Runnable setelahSimpan;
    private final JTextField txtNama = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JPasswordField txtPassword = new JPasswordField();
    private final JComboBox<String> cmbRole = new JComboBox<>(new String[] { "Pelanggan", "Admin" });
    private final JTextField txtNoHp = new JTextField();
    private final JTextArea txtAlamat = new JTextArea(3, 20);

    public UserFormDialog(KelolaUserFrame pemilik, UserService userService, User user, Runnable setelahSimpan) {
        super(pemilik, user == null ? "Tambah User" : "Edit User", ModalityType.APPLICATION_MODAL);
        this.userService = userService;
        this.user = user;
        this.setelahSimpan = setelahSimpan;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(520, 510);
        setLocationRelativeTo(pemilik);

        JPanel utama = new JPanel(new BorderLayout(15, 15));
        utama.setBackground(WARNA_BACKGROUND);
        utama.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel judul = new JLabel(user == null ? "Tambah User" : "Edit User");
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setForeground(WARNA_UTAMA);
        utama.add(judul, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0, 2, 12, 12));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        tambahBaris(form, "Nama User", txtNama);
        tambahBaris(form, "Email", txtEmail);
        tambahBaris(form, user == null ? "Password" : "Password baru (opsional)", buatPanelPassword());
        tambahBaris(form, "Role", cmbRole);
        tambahBaris(form, "No. HP", txtNoHp);

        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        tambahBaris(form, "Alamat (opsional)", txtAlamat);
        utama.add(form, BorderLayout.CENTER);

        JButton btnBatal = new JButton("Batal");
        JButton btnSimpan = new JButton("Simpan User");
        warnaiTombol(btnSimpan);

        JPanel tombol = new JPanel(new GridLayout(1, 2, 10, 0));
        tombol.setOpaque(false);
        tombol.add(btnBatal);
        tombol.add(btnSimpan);
        utama.add(tombol, BorderLayout.SOUTH);

        setContentPane(utama);
        btnBatal.addActionListener(e -> dispose());
        btnSimpan.addActionListener(e -> simpanUser());
        txtNama.requestFocusInWindow();

        if (user != null) {
            isiForm();
        }
    }

    private JPanel buatPanelPassword() {
        char karakterSamaran = txtPassword.getEchoChar();
        JCheckBox chkLihat = new JCheckBox("Lihat");
        chkLihat.setOpaque(false);
        chkLihat.setHorizontalAlignment(SwingConstants.RIGHT);
        chkLihat.addActionListener(
                e -> txtPassword.setEchoChar(chkLihat.isSelected() ? (char) 0 : karakterSamaran));

        JPanel panel = new JPanel(new BorderLayout(6, 0));
        panel.setOpaque(false);
        panel.add(txtPassword, BorderLayout.CENTER);
        panel.add(chkLihat, BorderLayout.EAST);
        return panel;
    }

    private void isiForm() {
        txtNama.setText(user.getNamaUser());
        txtEmail.setText(user.getEmail());
        pilihRole(user.getRole());
        txtNoHp.setText(user.getNoHp());
        txtAlamat.setText(user.getAlamat());
    }

    private void pilihRole(String role) {
        if (role != null && ((javax.swing.DefaultComboBoxModel<String>) cmbRole.getModel()).getIndexOf(role) == -1) {
            cmbRole.addItem(role);
        }
        cmbRole.setSelectedItem(role);
    }

    private void simpanUser() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String noHp = txtNoHp.getText().trim();
        String alamat = txtAlamat.getText().trim();
        int id = user == null ? 0 : user.getIdUser();

        User data = new User(
                id,
                nama,
                email,
                password,
                (String) cmbRole.getSelectedItem(),
                noHp,
                alamat.isEmpty() ? null : alamat);

        try {
            userService.simpan(data);
            JOptionPane.showMessageDialog(
                    this,
                    user == null ? "Data user berhasil ditambahkan." : "Data user berhasil diperbarui.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE);
            setelahSimpan.run();
            dispose();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            tampilkanGagalSimpan(ex);
        }
    }

    private void tampilkanGagalSimpan(RuntimeException ex) {
        String kode = "";
        if (ex.getCause() instanceof SQLException) {
            kode = ((SQLException) ex.getCause()).getSQLState();
        }

        String alasan;
        switch (kode) {
            case "23505":
                alasan = "Data yang sama sudah ada di database.";
                break;
            case "23502":
                alasan = "Ada kolom wajib yang belum diisi.";
                break;
            case "23514":
            case "22P02":
                alasan = "Ada nilai yang ditolak database. Periksa kembali role user.";
                break;
            case "22001":
                alasan = "Ada isian yang terlalu panjang.";
                break;
            case "42501":
                alasan = "Akun database tidak memiliki izin untuk menyimpan data.";
                break;
            default:
                alasan = "Gagal menyimpan user.";
        }

        JOptionPane.showMessageDialog(
                this,
                alasan + "\n" + ex.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE);
    }

    private void tambahBaris(JPanel panel, String label, java.awt.Component isian) {
        panel.add(new JLabel(label));
        panel.add(isian);
    }

    private void warnaiTombol(JButton tombol) {
        tombol.setBackground(WARNA_UTAMA);
        tombol.setForeground(Color.WHITE);
        tombol.setOpaque(true);
        tombol.setContentAreaFilled(true);
        tombol.setBorderPainted(false);
        tombol.setFocusPainted(false);
        tombol.setFont(new Font("Arial", Font.BOLD, 13));
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}