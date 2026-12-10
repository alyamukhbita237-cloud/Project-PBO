package service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;

import model.Pembayaran;
import repository.PembayaranRepository;

public class PembayaranService {

    private final PembayaranRepository repository;

    public PembayaranService(PembayaranRepository repository) {
        this.repository = repository;
    }

    public void prosesPembayaran(
            int idPesanan,
            String metodePembayaran,
            BigDecimal jumlahBayar) throws SQLException {

        if (idPesanan <= 0) {
            throw new IllegalArgumentException(
                "ID pesanan tidak valid."
            );
        }

        if (metodePembayaran == null
                || metodePembayaran.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Metode pembayaran harus dipilih."
            );
        }

        if (jumlahBayar == null
                || jumlahBayar.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Jumlah pembayaran harus lebih dari nol."
            );
        }

        Pembayaran pembayaran = new Pembayaran(
            idPesanan,
            metodePembayaran,
            "Lunas",
            new Timestamp(System.currentTimeMillis()),
            jumlahBayar
        );

        repository.simpan(pembayaran);
    }
}
