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
public class modelGuru {
        // Atribut untuk menyimpan data guru
    private String idGuru, nama, telepon, status;
     
    public modelGuru() {
    }

    public modelGuru(String idGuru, String nama, String telepon, String status) {
        this.idGuru = idGuru;
        this.nama = nama;
        this.telepon = telepon;
        this.status = status;
    }
        public String getIdGuru() {
        return idGuru;
    }

    public void setIdGuru(String idGuru) {
        this.idGuru = UUID.randomUUID().toString();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
        public boolean tambah() {
        String sql = "INSERT INTO guru (id_guru, nama, telepon, status) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idGuru);
            ps.setString(2, nama);
            ps.setString(3, telepon);
            ps.setString(4, status);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Tambah data guru gagal: " + e.getMessage());
            return false;
        }
    }
            public boolean ubah() {
        String sql = "UPDATE guru SET nama=?, telepon=?, status=? WHERE id_guru=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setString(2, telepon);
            ps.setString(3, status);
            ps.setString(4, idGuru);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Ubah data guru gagal: " + e.getMessage());
            return false;
        }
    }
        public boolean hapus() {
        String sql = "DELETE FROM guru WHERE id_guru=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idGuru);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Hapus data guru gagal: " + e.getMessage());
            return false;
        }
    }
        // Menampilkan seluruh data guru berdasarkan urutan nama
        public List<modelGuru> tampilSemua() {
        List<modelGuru> daftar = new ArrayList<>();

        String sql = "SELECT * FROM guru";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                 // Membuat objek guru menggunakan constructor berparameter
                modelGuru guru = new modelGuru(
                        rs.getString("id_guru"),
                        rs.getString("nama"),
                        rs.getString("telepon"),
                        rs.getString("status")
                );

                daftar.add(guru);
            }

        } catch (SQLException e) {
            System.out.println("TGagal menampilkan guru" + e.getMessage());
        }

        return daftar;
    }
}

