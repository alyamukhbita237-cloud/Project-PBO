
package repository;

import config.DatabaseConnection;
import model.DetailPesanan;
import model.Layanan;
import model.Pesanan;
import model.PesananListItem;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PesananConnectRepository implements PesananRepository {

    @Override
    public List<User> findAllPelanggan() throws SQLException {
        List<User> daftar = new ArrayList<>();

        String sql = "SELECT id_user, nama_user, email, role, no_hp, alamat "
                   + "FROM users WHERE LOWER(role) = 'pelanggan' "
                   + "ORDER BY nama_user";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User(
                    rs.getInt("id_user"),
                    rs.getString("nama_user"),
                    rs.getString("email"),
                    "",
                    rs.getString("role"),
                    rs.getString("no_hp"),
                    rs.getString("alamat")
                );

                daftar.add(user);
            }
        }

        return daftar;
    }

    @Override
    public List<Layanan> findAllLayanan() throws SQLException {
        List<Layanan> daftar = new ArrayList<>();

        String sql = "SELECT id_layanan, jenis_layanan, harga_per_layanan, satuan "
                   + "FROM layanan ORDER BY jenis_layanan";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Layanan(
                    rs.getInt("id_layanan"),
                    rs.getString("jenis_layanan"),
                    rs.getBigDecimal("harga_per_layanan"),
                    rs.getString("satuan")
                ));
            }
        }

        return daftar;
    }

    @Override
    public List<PesananListItem> findAllPesanan(String keyword) throws SQLException {
        List<PesananListItem> daftar = new ArrayList<>();

        String sql = "SELECT p.id_pesanan, u.nama_user, p.jenis_pesanan, "
                   + "p.tgl_masuk, p.total_harga, p.status_pesanan "
                   + "FROM pesanan p "
                   + "JOIN users u ON p.id_user = u.id_user "
                   + "WHERE CAST(p.id_pesanan AS TEXT) ILIKE ? "
                   + "OR u.nama_user ILIKE ? "
                   + "ORDER BY p.id_pesanan DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String cari = "%" + (keyword == null ? "" : keyword.trim()) + "%";
            ps.setString(1, cari);
            ps.setString(2, cari);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new PesananListItem(
                        rs.getInt("id_pesanan"),
                        rs.getString("nama_user"),
                        rs.getString("jenis_pesanan"),
                        rs.getDate("tgl_masuk"),
                        rs.getBigDecimal("total_harga"),
                        rs.getString("status_pesanan")
                    ));
                }
            }
        }

        return daftar;
    }

    @Override
    public int simpan(Pesanan pesanan) throws SQLException {
        String sqlPesanan = "INSERT INTO pesanan "
                + "(id_user, jenis_pesanan, tgl_masuk, alamat_antar_jemput, "
                + "status_pesanan, waktu_update_status, total_harga) "
                + "VALUES (?, ?, CURRENT_DATE, ?, 'Menunggu', CURRENT_TIMESTAMP, ?) "
                + "RETURNING id_pesanan";

        String sqlDetail = "INSERT INTO detail_pesanan "
                + "(id_pesanan, id_layanan, jumlah, subtotal) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                int idPesanan;

                try (PreparedStatement ps = conn.prepareStatement(sqlPesanan)) {
                    ps.setInt(1, pesanan.getPelanggan().getIdUser());
                    ps.setString(2, pesanan.getJenisPesanan());
                    ps.setString(3, pesanan.getAlamatAntarJemput());
                    ps.setBigDecimal(4, pesanan.getTotalHarga());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Gagal mendapatkan ID pesanan.");
                        }

                        idPesanan = rs.getInt("id_pesanan");
                    }
                }

                try (PreparedStatement psDetail = conn.prepareStatement(sqlDetail)) {
                    for (DetailPesanan detail : pesanan.getDetailPesanan()) {
                        psDetail.setInt(1, idPesanan);
                        psDetail.setInt(2, detail.getLayanan().getIdLayanan());
                        psDetail.setBigDecimal(3, detail.getJumlah());
                        psDetail.setBigDecimal(4, detail.getSubtotal());
                        psDetail.addBatch();
                    }

                    psDetail.executeBatch();
                }

                conn.commit();
                return idPesanan;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    @Override
    public void save(Pesanan data) {
        try {
            simpan(data);
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan pesanan.", e);
        }
    }

    @Override
    public List<Pesanan> findAll() {
        throw new UnsupportedOperationException("Gunakan findAllPesanan() untuk daftar pesanan.");
    }

    @Override
    public Pesanan findById(Integer id) {
        throw new UnsupportedOperationException("Fitur detail pesanan belum dibuat.");
    }

    @Override
    public void update(Pesanan data) {
        throw new UnsupportedOperationException("Fitur update pesanan belum dibuat.");
    }

    @Override
    public void delete(Integer id) {
        throw new UnsupportedOperationException("Fitur hapus pesanan belum dibuat.");
    }
}
