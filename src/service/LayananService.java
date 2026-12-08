package service;

import model.Layanan;
import repository.LayananRepository;
import java.sql.SQLException;
import java.util.List;

public class LayananService {
    private final LayananRepository repository;
    
    public LayananService(LayananRepository repository) {
        this.repository = repository;
    }

    public List<Layanan> getAll() throws SQLException {
        return repository.findAll();
    }

    public List<Layanan> search(String keyword) throws SQLException {
        return repository.search(keyword == null ? "" : keyword.trim());
    }

    public boolean save(Layanan layanan) throws SQLException {
        validasi(layanan);
        return repository.save(layanan);
    }

    public boolean update(Layanan layanan) throws SQLException {
        validasi(layanan);

        if (layanan.getIdLayanan() <= 0) {
            throw new IllegalArgumentException("ID layanan tidak valid!");
        }
        return repository.update(layanan);
    }

    public boolean delete(int idLayanan) throws SQLException {
        if (idLayanan <= 0) {
            throw new IllegalArgumentException("ID layanan tidak valid!");
        }
        return repository.delete(idLayanan);
    }

    private void validasi(Layanan layanan) {
        if (layanan == null) {
            throw new IllegalArgumentException("Data layanan tidak boleh kosong!");
        }

        if (layanan.getJenisLayanan() == null
                || layanan.getJenisLayanan().trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis layanan harus diisi!");
        }

        if (layanan.getHargaPerLayanan() == null
                || layanan.getHargaPerLayanan().signum() <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0!");
        }

        if (layanan.getEstimasiHari() <= 0) {
            throw new IllegalArgumentException("Estimasi hari harus lebih dari 0!");
        }

        if (!"kg".equals(layanan.getSatuan())
                && !"pcs".equals(layanan.getSatuan())) {
            throw new IllegalArgumentException("Satuan harus kg atau pcs!");
        }
    }
}