package model;

public class User {
    private int idUser;
    private String namaUser;
    private String email;
    private String password;
    private String role;
    private String noHp;
    private String alamat;

    public User(int idUser, String namaUser, String email, String password, String role, String noHp, String alamat) {
        this.idUser = idUser;
        this.namaUser = namaUser;
        this.email = email;
        this.password = password;
        this.role = role;
        this.noHp = noHp;
        this.alamat = alamat;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getNamaUser() {
        return namaUser;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getNoHp() {
        return noHp;
    }

    public String getAlamat() {
        return alamat;
    }

    @Override
    public String toString() {
        return namaUser;
    }
}