package repository;

import config.DatabaseConnection;
import model.Layanan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LayananConnectRepository implements LayananRepository {

    @Override
    public List<Layanan> findAll() throws SQLException {
        return search("");
    }

    @Override
    public Layanan findById(Integer idLayanan) throws SQLException {
        String sql = """
            SELECT id_layanan,
                jenis_layanan,
                harga_per_layanan,
                estimasi_hari,
                satuan
            FROM layanan
            WHERE id_layanan = ?
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, idLayanan);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Layanan(
                        rs.getInt("id_layanan"),
                        rs.getString("jenis_layanan"),
                        rs.getBigDecimal("harga_per_layanan"),
                        rs.getInt("estimasi_hari"),
                        rs.getString("satuan")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public List<Layanan> search(String keyword) throws SQLException {
        List<Layanan> daftar = new ArrayList<>();
        String sql = """
            SELECT id_layanan,
                   jenis_layanan,
                   harga_per_layanan,
                   estimasi_hari,
                   satuan
            FROM layanan
            WHERE CAST(id_layanan AS TEXT) ILIKE ?
               OR jenis_layanan ILIKE ?
            ORDER BY id_layanan
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            String cari = "%" + keyword + "%";
            ps.setString(1, cari);
            ps.setString(2, cari);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Layanan layanan = new Layanan(
                        rs.getInt("id_layanan"),
                        rs.getString("jenis_layanan"),
                        rs.getBigDecimal("harga_per_layanan"),
                        rs.getInt("estimasi_hari"),
                        rs.getString("satuan")
                    );

                    daftar.add(layanan);
                }
            }
        }
        return daftar;
    }

    @Override
    public boolean save(Layanan layanan) throws SQLException {
        String sql = """
            INSERT INTO layanan
                (jenis_layanan, harga_per_layanan, estimasi_hari, satuan)
            VALUES (?, ?, ?, ?)
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, layanan.getJenisLayanan());
            ps.setBigDecimal(2, layanan.getHargaPerLayanan());
            ps.setInt(3, layanan.getEstimasiHari());
            ps.setString(4, layanan.getSatuan());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Layanan layanan) throws SQLException {
        String sql = """
            UPDATE layanan
            SET jenis_layanan = ?,
                harga_per_layanan = ?,
                estimasi_hari = ?,
                satuan = ?
            WHERE id_layanan = ?
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, layanan.getJenisLayanan());
            ps.setBigDecimal(2, layanan.getHargaPerLayanan());
            ps.setInt(3, layanan.getEstimasiHari());
            ps.setString(4, layanan.getSatuan());
            ps.setInt(5, layanan.getIdLayanan());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(Integer idLayanan) throws SQLException {
        String sql = """
            DELETE FROM layanan
            WHERE id_layanan = ?
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, idLayanan);
            return ps.executeUpdate() > 0;
        }
    }
}