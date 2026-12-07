
package model;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private int idPesanan;
    private User pelanggan;
    private String jenisPesanan;
    private Date tglMasuk;
    private String alamatAntarJemput;
    private String statusPesanan;
    private BigDecimal totalHarga;
    private List<DetailPesanan> detailPesanan;

    public Pesanan() {
        this.detailPesanan = new ArrayList<>();
        this.totalHarga = BigDecimal.ZERO;
    }

    public Pesanan(int idPesanan, User pelanggan, String jenisPesanan,
                   Date tglMasuk, String alamatAntarJemput,
                   String statusPesanan, BigDecimal totalHarga) {
        this.idPesanan = idPesanan;
        this.pelanggan = pelanggan;
        this.jenisPesanan = jenisPesanan;
        this.tglMasuk = tglMasuk;
        this.alamatAntarJemput = alamatAntarJemput;
        this.statusPesanan = statusPesanan;
        this.totalHarga = totalHarga;
        this.detailPesanan = new ArrayList<>();
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public User getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(User pelanggan) {
        this.pelanggan = pelanggan;
    }

    public String getJenisPesanan() {
        return jenisPesanan;
    }

    public void setJenisPesanan(String jenisPesanan) {
        this.jenisPesanan = jenisPesanan;
    }

    public Date getTglMasuk() {
        return tglMasuk;
    }

    public void setTglMasuk(Date tglMasuk) {
        this.tglMasuk = tglMasuk;
    }

    public String getAlamatAntarJemput() {
        return alamatAntarJemput;
    }

    public void setAlamatAntarJemput(String alamatAntarJemput) {
        this.alamatAntarJemput = alamatAntarJemput;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }

    public void setStatusPesanan(String statusPesanan) {
        this.statusPesanan = statusPesanan;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(BigDecimal totalHarga) {
        this.totalHarga = totalHarga;
    }

    public List<DetailPesanan> getDetailPesanan() {
        return detailPesanan;
    }

    public void setDetailPesanan(List<DetailPesanan> detailPesanan) {
        this.detailPesanan = detailPesanan;
    }
}
