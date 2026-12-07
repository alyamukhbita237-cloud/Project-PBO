package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import model.User;
import repository.UserRepository;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = Objects.requireNonNull(repository, "Repository user tidak boleh null.");
    }

    public List<User> cari(String keyword) {
        return repository.search(keyword == null ? "" : keyword.trim());
    }

    public User ambil(int idUser) {
        return repository.findById(idUser);
    }

    public void simpan(User user) {
        validasi(user);
        if (user.getIdUser() == 0) {
            repository.save(user);
        } else {
            repository.update(user);
        }
    }

    public void hapus(int idUser) {
        repository.delete(idUser);
    }

    public void validasi(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Data user tidak boleh kosong.");
        }

        List<String> salah = new ArrayList<>();
        String nama = user.getNamaUser();
        String email = user.getEmail();
        String password = user.getPassword();
        String role = user.getRole();
        String noHp = user.getNoHp();

        if (nama == null || nama.trim().isEmpty()) {
            salah.add("Nama: wajib diisi.");
        }

        if (email == null || email.trim().isEmpty()) {
            salah.add("Email: wajib diisi.");
        } else if (!email.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            salah.add("Email: format salah. Contoh: nama@gmail.com");
        } else if (repository.emailDipakai(email.trim(), user.getIdUser())) {
            salah.add("Email: sudah digunakan user lain.");
        }

        if (role == null || role.trim().isEmpty()) {
            salah.add("Role: wajib dipilih.");
        }

        if (user.getIdUser() == 0) {
            if (password == null || password.isEmpty()) {
                salah.add("Password: wajib diisi.");
            } else if (password.length() < 8) {
                salah.add("Password: minimal 8 karakter.");
            }
        } else if (password != null && !password.isEmpty() && password.length() < 8) {
            salah.add("Password: minimal 8 karakter.");
        }

        if (noHp == null || noHp.trim().isEmpty()) {
            salah.add("No. HP: wajib diisi.");
        } else if (!noHp.trim().matches("[0-9]+")) {
            salah.add("No. HP: hanya boleh angka.");
        }

        if (!salah.isEmpty()) {
            throw new IllegalArgumentException("Data belum bisa disimpan:\n- " + String.join("\n- ", salah));
        }
    }
}