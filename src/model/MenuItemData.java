package model;

import menu.MenuAction;

public class MenuItemData {

    private final String nomor;
    private final String judul;
    private final String deskripsi;
    private final MenuAction aksi;

    public MenuItemData(
            String nomor,
            String judul,
            String deskripsi,
            MenuAction aksi) {

        this.nomor = nomor;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.aksi = aksi;
    }

    public String getNomor() {
        return nomor;
    }

    public String getJudul() {
        return judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public MenuAction getAksi() {
        return aksi;
    }
}
