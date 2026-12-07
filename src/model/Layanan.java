
package model;

import java.math.BigDecimal;

public class Layanan {

    private int idLayanan;
    private String jenisLayanan;
    private BigDecimal hargaPerLayanan;
    private int estimasiHari;
    private String satuan;

    // Constructor kosong
    public Layanan() {
    }

    // Constructor 4 parameter (versi lama)
    public Layanan(int idLayanan, String jenisLayanan,
            BigDecimal hargaPerLayanan, String satuan) {

        this.idLayanan = idLayanan;
        this.jenisLayanan = jenisLayanan;
        this.hargaPerLayanan = hargaPerLayanan;
        this.satuan = satuan;
    }

    // Constructor 5 parameter (versi baru)
    public Layanan(int idLayanan, String jenisLayanan,
            BigDecimal hargaPerLayanan, int estimasiHari,
            String satuan) {

        this.idLayanan = idLayanan;
        this.jenisLayanan = jenisLayanan;
        this.hargaPerLayanan = hargaPerLayanan;
        this.estimasiHari = estimasiHari;
        this.satuan = satuan;
    }

    public int getIdLayanan() {
        return idLayanan;
    }

    public void setIdLayanan(int idLayanan) {
        this.idLayanan = idLayanan;
    }

    public String getJenisLayanan() {
        return jenisLayanan;
    }

    public void setJenisLayanan(String jenisLayanan) {
        this.jenisLayanan = jenisLayanan;
    }

    public BigDecimal getHargaPerLayanan() {
        return hargaPerLayanan;
    }

    public void setHargaPerLayanan(BigDecimal hargaPerLayanan) {
        this.hargaPerLayanan = hargaPerLayanan;
    }

    public int getEstimasiHari() {
        return estimasiHari;
    }

    public void setEstimasiHari(int estimasiHari) {
        this.estimasiHari = estimasiHari;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    @Override
    public String toString() {
        return jenisLayanan + " - Rp" + hargaPerLayanan.toPlainString();
    }
}
