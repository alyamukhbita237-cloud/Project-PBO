
package repository;

import java.sql.SQLException;
import java.util.List;

import model.Pesanan;
import model.PesananListItem;
import model.User;
import model.Layanan;

public interface PesananRepository extends CrudRepository<Pesanan, Integer> {

    List<User> findAllPelanggan() throws SQLException;

    List<Layanan> findAllLayanan() throws SQLException;

    List<PesananListItem> findAllPesanan(String keyword) throws SQLException;

    int simpan(Pesanan pesanan) throws SQLException;
}
