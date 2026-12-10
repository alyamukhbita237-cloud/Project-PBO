package repository;

import model.Pembayaran;
import java.sql.SQLException;

public interface PembayaranRepository {

    void simpan(Pembayaran pembayaran)
            throws SQLException;

}
