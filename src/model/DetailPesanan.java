
package model;

import java.math.BigDecimal;

public class DetailPesanan {
    private int idPesanan;
    private Layanan layanan;
    private BigDecimal jumlah;
    private BigDecimal subtotal;

    public DetailPesanan() {
    }

    public DetailPesanan(int idPesanan, Layanan layanan,
                         BigDecimal jumlah, BigDecimal subtotal) {
        this.idPesanan = idPesanan;
        this.layanan = layanan;
        this.jumlah = jumlah;
        this.subtotal = subtotal;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public Layanan getLayanan() {
        return layanan;
    }

    public void setLayanan(Layanan layanan) {
        this.layanan = layanan;
    }

    public BigDecimal getJumlah() {
        return jumlah;
    }

    public void setJumlah(BigDecimal jumlah) {
        this.jumlah = jumlah;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
