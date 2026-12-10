
package model;

import java.math.BigDecimal;

public class RingkasanLaporan {

    private int totalPesanan;
    private int pesananSelesai;
    private int pesananDiproses;
    private BigDecimal totalPendapatan;

    public RingkasanLaporan(
            int totalPesanan,
            int pesananSelesai,
            int pesananDiproses,
            BigDecimal totalPendapatan) {

        this.totalPesanan = totalPesanan;
        this.pesananSelesai = pesananSelesai;
        this.pesananDiproses = pesananDiproses;
        this.totalPendapatan = totalPendapatan;
    }

    public int getTotalPesanan() {
        return totalPesanan;
    }

    public int getPesananSelesai() {
        return pesananSelesai;
    }

    public int getPesananDiproses() {
        return pesananDiproses;
    }

    public BigDecimal getTotalPendapatan() {
        return totalPendapatan;
    }
}
