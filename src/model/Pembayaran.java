package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Pembayaran {

    private int idPembayaran;
    private int idPesanan;
    private String metodePembayaran;
    private String statusPembayaran;
    private Timestamp tglPembayaran;
    private BigDecimal jmlBayar;

    public Pembayaran() {
    }

    public Pembayaran(
            int idPesanan,
            String metodePembayaran,
            String statusPembayaran,
            Timestamp tglPembayaran,
            BigDecimal jmlBayar) {

        this.idPesanan = idPesanan;
        this.metodePembayaran = metodePembayaran;
        this.statusPembayaran = statusPembayaran;
        this.tglPembayaran = tglPembayaran;
        this.jmlBayar = jmlBayar;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(int idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public Timestamp getTglPembayaran() {
        return tglPembayaran;
    }

    public void setTglPembayaran(Timestamp tglPembayaran) {
        this.tglPembayaran = tglPembayaran;
    }

    public BigDecimal getJmlBayar() {
        return jmlBayar;
    }

    public void setJmlBayar(BigDecimal jmlBayar) {
        this.jmlBayar = jmlBayar;
    }
}
