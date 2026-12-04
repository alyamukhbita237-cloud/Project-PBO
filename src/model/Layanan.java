
package model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Layanan {
    private int idLayanan;
    private String jenisLayanan;
    private BigDecimal hargaPerLayanan;
    private String satuan;

    public Layanan() {

    }

    
    public Layanan(int idLayanan, String jenisLayanan, BigDecimal hargaPerLayanan, String satuan) {
        this.idLayanan = idLayanan;
        this.jenisLayanan = jenisLayanan;
        this.hargaPerLayanan = hargaPerLayanan;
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

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    // @Override 
    // public String totString() {
    //     NumberFormat formatRupiah = NumberFormat.getInstance(new Locale("id", "ID"));
    //     return jenisLayanan + " - Rp" + formatRupiah.format(hargaPerLayanan) + "/" + satuan;
    // }
}
