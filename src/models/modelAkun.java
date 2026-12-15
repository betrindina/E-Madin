/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelAkun {
     // Atribut untuk menyimpan data akun
    private String idAkun, nama, username, passwordHash, status;
    private int idHakAkses;
    
        // Constructor kosong
    public modelAkun() {
    }

    // Constructor dengan parameter
    public modelAkun(String idAkun, String nama, String username,
            String passwordHash, int idHakAkses, String status) {
        this.idAkun = idAkun;
        this.nama = nama;
        this.username = username;
        this.passwordHash = passwordHash;
        this.idHakAkses = idHakAkses;
        this.status = status;
    }
    
        // Getter dan Setter ID Akun
    public String getIdAkun() {
        return idAkun;
    }

    public void setIdAkun(String idAkun) {
        this.idAkun = UUID.randomUUID().toString();
    }

    // Getter dan Setter Nama
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter dan Setter Username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Getter dan Setter Password Hash
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    // Getter dan Setter ID Hak Akses
    public int getIdHakAkses() {
        return idHakAkses;
    }

    public void setIdHakAkses(int idHakAkses) {
        this.idHakAkses = idHakAkses;
    }

    // Getter dan Setter Status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
        // Menambahkan data akun ke database
    public boolean tambah() {
        String sql = "INSERT INTO akun "
                + "(id_akun, nama, username, password_hash, id_hak_akses, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idAkun);
            ps.setString(2, nama);
            ps.setString(3, username);
            ps.setString(4, passwordHash);
            ps.setInt(5, idHakAkses);
            ps.setString(6, status);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan akun: " + e.getMessage());
            return false;
        }
    }
        // Mengubah data akun berdasarkan ID Akun
    public boolean ubah() {
        String sql = "UPDATE akun SET nama=?, username=?, password_hash=?, "
                + "id_hak_akses=?, status=? WHERE id_akun=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setString(2, username);
            ps.setString(3, passwordHash);
            ps.setInt(4, idHakAkses);
            ps.setString(5, status);
            ps.setString(6, idAkun);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah akun: " + e.getMessage());
            return false;
        }
    }
        // Menghapus data akun berdasarkan ID Akun
    public boolean hapus() {
        String sql = "DELETE FROM akun WHERE id_akun=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idAkun);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus akun: " + e.getMessage());
            return false;
        }
    }
        // Menampilkan seluruh data akun berdasarkan nama
    public List<modelAkun> tampilSemua() {
        List<modelAkun> daftar = new ArrayList<>();

        String sql = "SELECT * FROM akun ORDER BY nama ASC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                // Membuat objek akun menggunakan constructor berparameter
                modelAkun akun = new modelAkun(
                        rs.getString("id_akun"),
                        rs.getString("nama"),
                        rs.getString("username"),
                        rs.getString("password_hash"),
                        rs.getInt("id_hak_akses"),
                        rs.getString("status")
                );

                daftar.add(akun);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan akun: " + e.getMessage());
        }

        return daftar;
    }
}
