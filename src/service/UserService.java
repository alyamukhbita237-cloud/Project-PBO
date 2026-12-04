package service;
import java.util.ArrayList;
import java.util.List;
import model.User;
import repository.UserRepository;

public class UserService {
    private final UserRepository repository = new UserRepository();
    public List<User> cari(String keyword) {
        return repository.search(keyword.trim());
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
        List<String> salah = new ArrayList<>();
        // Nama
        if (user.getNamaUser().isEmpty()) {
            salah.add("Nama: wajib diisi.");
        }

        // Email
        if (user.getEmail().isEmpty()) {
            salah.add("Email: wajib diisi.");
        } else if (!user.getEmail().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            salah.add("Email: format salah. Contoh: nama@gmail.com");
        } else if (repository.emailDipakai(user.getEmail(), user.getIdUser())) {
            salah.add("Email: sudah digunakan user lain.");
        }

        // Password
        if (user.getIdUser() == 0) {
            if (user.getPassword().isEmpty()) {
                salah.add("Password: wajib diisi.");
            } else if (user.getPassword().length() < 8) {
                salah.add("Password: minimal 8 karakter.");
            }
        } else if (!user.getPassword().isEmpty()
                && user.getPassword().length() < 8) {
            salah.add("Password: minimal 8 karakter.");
        }

        // No. HP
        if (user.getNoHp().isEmpty()) {
            salah.add("No. HP: wajib diisi.");
        } else if (!user.getNoHp().matches("[0-9]+")) {
            salah.add("No. HP: hanya boleh angka.");
        }

        if (!salah.isEmpty()) {
            throw new IllegalArgumentException("Data belum bisa disimpan:\n- " + String.join("\n- ", salah));
        }
    }
}