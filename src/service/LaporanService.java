
package service;

import java.sql.SQLException;
import java.util.List;

import model.LaporanPesanan;
import model.RingkasanLaporan;
import repository.LaporanRepository;

public class LaporanService {

    private final LaporanRepository repository;

    public LaporanService(LaporanRepository repository) {
        this.repository = repository;
    }

    public List<LaporanPesanan> getLaporanPesanan(
            String mulai,
            String akhir,
            String jenis,
            String status) throws SQLException {

        return repository.getLaporanPesanan(
            mulai,
            akhir,
            jenis,
            status
        );
    }

    public RingkasanLaporan getRingkasan(
            String mulai,
            String akhir) throws SQLException {

        return repository.getRingkasan(
            mulai,
            akhir
        );
    }
}
