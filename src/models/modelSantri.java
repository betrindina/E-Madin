/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.util.UUID;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelSantri {
    private String idSantri, nis, nama, jenisKelamin, idKelas, status;

    public modelSantri() {
    }

    public modelSantri(String idSantri, String nis, String nama, String jenisKelamin, String idKelas, String status) {
        this.idSantri = idSantri;
        this.nis = nis;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.idKelas = idKelas;
        this.status = status;
    }

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = UUID.randomUUID().toString();
    }

    public String getNis() {
        return nis;
    }

    public void setNis(String nis) {
        this.nis = nis;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getIdKelas() {
        return idKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public boolean tambah(){
        String sql = "INSERT INTO santri"
                + "(id_santri, nis, nama, jenis_kelamin, id_kels, status)"
                + "VALUES(?,?,?,?,?,?)";
       try (
        Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)){
        ps.setString(1, idSantri);
        ps.setString(2, nis);
        ps.setString(3, nama);
        ps.setString(4, jenisKelamin);
        ps.setString(5, idKelas);
        ps.setString(6, status);
          return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
    }
    
    public boolean ubah() {
    String sql = "UPDATE santri SET nis=?, nama=?, "
            + "jenis_kelamin=?, id_kelas=?, status=? "
            + "WHERE id_santri=?";

    try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nis);
        ps.setString(2, nama);
        ps.setString(3, jenisKelamin);
        ps.setString(4, idKelas);
        ps.setString(5, status);
        ps.setString(6, idSantri);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
    public boolean hapus() {
    String sql = "DELETE FROM santri WHERE id_santri=?";

    try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idSantri);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
   
public List<modelSantri> tampilSemua() {
    List<modelSantri> daftar = new ArrayList<>();

    String sql = "SELECT * FROM santri";

    try {
        Connection conn = koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            modelSantri santri = new modelSantri(
                rs.getString("id_santri"),
                rs.getString("nis"),
                rs.getString("nama"),
                rs.getString("jenis_kelamin"),
                rs.getString("id_kelas"),
                rs.getString("status")
            );

            daftar.add(santri);
        }

    } catch (SQLException e) {
        System.out.println("Gagal menampilkan data santri: " + e.getMessage());
    }

    return daftar;
}
}
