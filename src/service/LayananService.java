package service;

import config.DatabaseConnection;
import model.Layanan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LayananService {

    // Menampilkan semua layanan
    public List<Layanan> getAll() {
        return search("");
    }

    // Mencari layanan berdasarkan jenis layanan
    public List<Layanan> search(String keyword) {

        List<Layanan> daftar = new ArrayList<>();

        String sql = """
            SELECT id_layanan, jenis_layanan, harga_per_layanan, satuan
            FROM layanan
            WHERE jenis_layanan ILIKE ?
            ORDER BY id_layanan
        """;

        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + (keyword == null ? "" : keyword.trim()) + "%");
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Layanan layanan = new Layanan(
                            rs.getInt("id_layanan"),
                            rs.getString("jenis_layanan"),
                            rs.getBigDecimal("harga_per_layanan"),
                            rs.getString("satuan")
                        );
                        daftar.add(layanan);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data layanan!");
            e.printStackTrace();
        }
        return daftar;
    }

    // Menambahkan layanan
    public boolean save(Layanan layanan) {
        String sql = """
            INSERT INTO layanan
                (jenis_layanan, harga_per_layanan, satuan)
            VALUES (?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, layanan.getJenisLayanan());
                ps.setBigDecimal(2, layanan.getHargaPerLayanan());
                ps.setString(3, layanan.getSatuan());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Gagal menambahkan layanan!");
            e.printStackTrace();
            return false;
        }
    }

    // Mengubah layanan
    public boolean update(Layanan layanan) {
        String sql = """
            UPDATE layanan
            SET jenis_layanan = ?,
                harga_per_layanan = ?,
                satuan = ?
            WHERE id_layanan = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, layanan.getJenisLayanan());
                ps.setBigDecimal(2, layanan.getHargaPerLayanan());
                ps.setString(3, layanan.getSatuan());
                ps.setInt(4, layanan.getIdLayanan());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Gagal mengubah layanan!");
            e.printStackTrace();
            return false;
        }
    }

    // Menghapus layanan
    public boolean delete(int idLayanan) {
        String sql = """
            DELETE FROM layanan
            WHERE id_layanan = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idLayanan);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Gagal menghapus layanan!");
            e.printStackTrace();
            return false;
        }
    }
}