
package model;

import java.math.BigDecimal;
import java.sql.Date;

public class PesananListItem {
    private int idPesanan;
    private String namaPelanggan;
    private String jenisPesanan;
    private Date tglMasuk;
    private BigDecimal totalHarga;
    private String statusPesanan;

    public PesananListItem(int idPesanan, String namaPelanggan,
                           String jenisPesanan, Date tglMasuk,
                           BigDecimal totalHarga, String statusPesanan) {
        this.idPesanan = idPesanan;
        this.namaPelanggan = namaPelanggan;
        this.jenisPesanan = jenisPesanan;
        this.tglMasuk = tglMasuk;
        this.totalHarga = totalHarga;
        this.statusPesanan = statusPesanan;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getJenisPesanan() {
        return jenisPesanan;
    }

    public Date getTglMasuk() {
        return tglMasuk;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }
}
