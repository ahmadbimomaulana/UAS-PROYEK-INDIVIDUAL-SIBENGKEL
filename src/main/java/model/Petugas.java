package model;
public class Petugas {
    private int id;
    private String username, password, nama;
    public Petugas() { }
    public Petugas(int id, String username, String password, String nama) {
        this.id = id; this.username = username; this.password = password; this.nama = nama;
    }
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNama() { return nama; }
}
