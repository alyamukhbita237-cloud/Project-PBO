
package repository;

import config.DatabaseConnection;
import model.LaporanPesanan;
import model.RingkasanLaporan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;

public class LaporanConnectRepository
        implements LaporanRepository {

    @Override
    public List<LaporanPesanan> getLaporanPesanan(
            String mulai,
            String akhir,
            String jenis,
            String status) throws SQLException {

        List<LaporanPesanan> daftarLaporan = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT p.id_pesanan,
                   u.nama_user,
                   p.tgl_masuk,
                   p.jenis_pesanan,
                   p.status_pesanan,
                   p.total_harga
            FROM pesanan p
            JOIN users u ON p.id_user = u.id_user
            WHERE 1=1
        """);

        if (!mulai.isEmpty()) {
            sql.append(" AND p.tgl_masuk >= ? ");
        }

        if (!akhir.isEmpty()) {
            sql.append(" AND p.tgl_masuk <= ? ");
        }

        if (!jenis.equals("Semua")) {
            sql.append(" AND p.jenis_pesanan = ? ");
        }

        if (!status.equals("Semua")) {
            sql.append(" AND p.status_pesanan = ? ");
        }

        sql.append(" ORDER BY p.tgl_masuk DESC ");

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                throw new SQLException(
                    "Koneksi database tidak tersedia."
                );
            }

            try (PreparedStatement ps =
                    conn.prepareStatement(sql.toString())) {

                int index = 1;

                if (!mulai.isEmpty()) {
                    ps.setDate(index++, Date.valueOf(mulai));
                }

                if (!akhir.isEmpty()) {
                    ps.setDate(index++, Date.valueOf(akhir));
                }

                if (!jenis.equals("Semua")) {
                    ps.setString(index++, jenis);
                }

                if (!status.equals("Semua")) {
                    ps.setString(index++, status);
                }

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        LaporanPesanan laporan =
                            new LaporanPesanan(
                                rs.getInt("id_pesanan"),
                                rs.getString("nama_user"),
                                rs.getDate("tgl_masuk"),
                                rs.getString("jenis_pesanan"),
                                rs.getString("status_pesanan"),
                                rs.getBigDecimal("total_harga")
                            );

                        daftarLaporan.add(laporan);
                    }
                }
            }
        }

        return daftarLaporan;
    }

    @Override
    public RingkasanLaporan getRingkasan(
            String mulai,
            String akhir) throws SQLException {

        StringBuilder sql = new StringBuilder("""
            SELECT
                COUNT(*) AS total,
                COUNT(*) FILTER (
                    WHERE LOWER(status_pesanan) = 'selesai'
                ) AS selesai,
                COUNT(*) FILTER (
                    WHERE LOWER(status_pesanan) <> 'selesai'
                ) AS diproses,
                COALESCE(
                    SUM(total_harga) FILTER (
                        WHERE LOWER(status_pesanan) = 'selesai'
                    ), 0
                ) AS pendapatan
            FROM pesanan
            WHERE 1=1
        """);

        if (!mulai.isEmpty()) {
            sql.append(" AND tgl_masuk >= ? ");
        }

        if (!akhir.isEmpty()) {
            sql.append(" AND tgl_masuk <= ? ");
        }

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                throw new SQLException(
                    "Koneksi database tidak tersedia."
                );
            }

            try (PreparedStatement ps =
                    conn.prepareStatement(sql.toString())) {

                int index = 1;

                if (!mulai.isEmpty()) {
                    ps.setDate(index++, Date.valueOf(mulai));
                }

                if (!akhir.isEmpty()) {
                    ps.setDate(index++, Date.valueOf(akhir));
                }

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        int total = rs.getInt("total");
                        int selesai = rs.getInt("selesai");
                        int diproses = rs.getInt("diproses");

                        BigDecimal pendapatan =
                            rs.getBigDecimal("pendapatan");

                        return new RingkasanLaporan(
                            total,
                            selesai,
                            diproses,
                            pendapatan
                        );
                    }
                }
            }
        }

        return new RingkasanLaporan(
            0, 0, 0, BigDecimal.ZERO
        );
    }
}
