package repository;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.User;

public class UserConnectRepository implements UserRepository {
    private static final String TABEL = "users";

    @Override
    public List<User> findAll() {
        return search("");
    }

    @Override
    public List<User> search(String keyword) {
        String sql = "SELECT * FROM " + TABEL
                + " WHERE nama_user ILIKE ? OR email ILIKE ?"
                + " OR CAST(role AS TEXT) ILIKE ? OR no_hp ILIKE ?"
                + " ORDER BY id_user";

        List<User> daftar = new ArrayList<>();
        String kataKunci = "%" + (keyword == null ? "" : keyword.trim()) + "%";
        try (Connection conn = bukaKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, kataKunci);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(ubahKeUser(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
        return daftar;
    }

    @Override
    public User findById(Integer idUser) {
        String sql = "SELECT * FROM " + TABEL + " WHERE id_user = ?";
        try (Connection conn = bukaKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? ubahKeUser(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public boolean emailDipakai(String email, int idUser) {
        String sql = "SELECT 1 FROM " + TABEL + " WHERE LOWER(email) = LOWER(?) AND id_user <> ?";
        try (Connection conn = bukaKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public boolean save(User user) {
        String sql = "INSERT INTO " + TABEL
                + " (nama_user, email, password, role, no_hp, alamat)"
                + " VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = bukaKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, user);
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public boolean update(User user) {
        String sql = "UPDATE " + TABEL
                + " SET nama_user = ?, email = ?,"
                + " password = CASE WHEN ? IS NULL OR ? = ''"
                + " THEN password ELSE ? END,"
                + " role = ?, no_hp = ?, alamat = ?"
                + " WHERE id_user = ?";

        try (Connection conn = bukaKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getNamaUser());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getPassword());
            ps.setString(6, user.getRole());
            ps.setString(7, user.getNoHp());
            ps.setString(8, user.getAlamat());
            ps.setInt(9, user.getIdUser());
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public boolean delete(Integer idUser) {
        String sql = "DELETE FROM " + TABEL + " WHERE id_user = ?";
        try (Connection conn = bukaKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUser);
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    private Connection bukaKoneksi() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) {
            throw new SQLException("Koneksi ke database gagal. " + "Periksa config.properties dan internet.");
        }
        return conn;
    }

    private void isiParameter(PreparedStatement ps, User user) throws SQLException {
        ps.setString(1, user.getNamaUser());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.setString(4, user.getRole());
        ps.setString(5, user.getNoHp());
        ps.setString(6, user.getAlamat());
    }

    private User ubahKeUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id_user"),
                rs.getString("nama_user"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("role"),
                rs.getString("no_hp"),
                rs.getString("alamat"));
    }
}