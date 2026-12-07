
package service;

import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;

import model.Pesanan;
import model.DetailPesanan;
import model.PesananListItem;
import model.User;
import model.Layanan;
import repository.PesananRepository;

public class PesananService {

    private final PesananRepository repository;

    public PesananService(PesananRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllPelanggan() throws SQLException {
        return repository.findAllPelanggan();
    }

    public List<Layanan> getAllLayanan() throws SQLException {
        return repository.findAllLayanan();
    }

    public List<PesananListItem> getAllPesanan(String keyword) throws SQLException {
        return repository.findAllPesanan(keyword);
    }

    public int simpanPesanan(Pesanan pesanan) throws SQLException {
        if (pesanan == null) {
            throw new IllegalArgumentException("Data pesanan tidak boleh kosong.");
        }

        if (pesanan.getPelanggan() == null) {
            throw new IllegalArgumentException("Pelanggan harus dipilih.");
        }

        if (pesanan.getJenisPesanan() == null
                || pesanan.getJenisPesanan().trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis pesanan harus dipilih.");
        }

        if (pesanan.getDetailPesanan() == null
                || pesanan.getDetailPesanan().isEmpty()) {
            throw new IllegalArgumentException("Minimal pilih satu layanan.");
        }

        BigDecimal total = BigDecimal.ZERO;

        for (DetailPesanan detail : pesanan.getDetailPesanan()) {
            if (detail.getLayanan() == null) {
                throw new IllegalArgumentException("Layanan tidak valid.");
            }

            if (detail.getJumlah() == null
                    || detail.getJumlah().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Jumlah layanan harus lebih dari nol.");
            }

            BigDecimal subtotal = detail.getLayanan()
                    .getHargaPerLayanan()
                    .multiply(detail.getJumlah());

            detail.setSubtotal(subtotal);
            total = total.add(subtotal);
        }

        pesanan.setTotalHarga(total);

        return repository.simpan(pesanan);
    }
}
