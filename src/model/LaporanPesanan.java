
package model;

import java.math.BigDecimal;
import java.sql.Date;

public class LaporanPesanan {

    private int idPesanan;
    private String namaPelanggan;
    private Date tanggal;
    private String jenisPesanan;
    private String statusPesanan;
    private BigDecimal totalHarga;

    public LaporanPesanan(
            int idPesanan,
            String namaPelanggan,
            Date tanggal,
            String jenisPesanan,
            String statusPesanan,
            BigDecimal totalHarga) {

        this.idPesanan = idPesanan;
        this.namaPelanggan = namaPelanggan;
        this.tanggal = tanggal;
        this.jenisPesanan = jenisPesanan;
        this.statusPesanan = statusPesanan;
        this.totalHarga = totalHarga;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public String getJenisPesanan() {
        return jenisPesanan;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }
}
