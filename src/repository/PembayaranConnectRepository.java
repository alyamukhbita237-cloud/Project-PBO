package repository;

import config.DatabaseConnection;
import model.Pembayaran;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PembayaranConnectRepository
        implements PembayaranRepository {

    @Override
    public void simpan(Pembayaran pembayaran) throws SQLException {

        String sql = """
            INSERT INTO pembayaran (
                id_pesanan,
                metode_pembayaran,
                status_pembayaran,
                tgl_pembayaran,
                jml_bayar
            )
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                throw new SQLException(
                    "Koneksi database tidak tersedia."
                );
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, pembayaran.getIdPesanan());
                ps.setString(2, pembayaran.getMetodePembayaran());
                ps.setString(3, pembayaran.getStatusPembayaran());
                ps.setTimestamp(4, pembayaran.getTglPembayaran());
                ps.setBigDecimal(5, pembayaran.getJmlBayar());

                ps.executeUpdate();
            }
        }
    }
}
