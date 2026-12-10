
package repository;

import java.sql.SQLException;
import java.util.List;

import model.LaporanPesanan;
import model.RingkasanLaporan;

public interface LaporanRepository {

    List<LaporanPesanan> getLaporanPesanan(
            String mulai,
            String akhir,
            String jenis,
            String status
    ) throws SQLException;

    RingkasanLaporan getRingkasan(
            String mulai,
            String akhir
    ) throws SQLException;
}
