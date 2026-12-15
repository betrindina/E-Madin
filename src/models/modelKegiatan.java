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
public class modelKegiatan {
    // Atribut
    private String idKegiatan, namaKegiatan, keterangan;

    // Constructor kosong
    public modelKegiatan() {
    }

    // Constructor dengan parameter
    public modelKegiatan(String idKegiatan, String namaKegiatan,
            String keterangan) {
        this.idKegiatan = idKegiatan;
        this.namaKegiatan = namaKegiatan;
        this.keterangan = keterangan;
    }

    // Getter dan Setter
    public String getIdKegiatan() {
        return idKegiatan;
    }

    public void setIdKegiatan(String idKegiatan) {
        this.idKegiatan = UUID.randomUUID().toString();
    }

    public String getNamaKegiatan() {
        return namaKegiatan;
    }

    public void setNamaKegiatan(String namaKegiatan) {
        this.namaKegiatan = namaKegiatan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Menambahkan data kegiatan
    public boolean tambah() {
        String sql = "INSERT INTO kegiatan "
                + "(id_kegiatan, nama_kegiatan, keterangan) "
                + "VALUES (?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idKegiatan);
            ps.setString(2, namaKegiatan);
            ps.setString(3, keterangan);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Tambah kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengubah data kegiatan
    public boolean ubah() {
        String sql = "UPDATE kegiatan SET nama_kegiatan=?, "
                + "keterangan=? WHERE id_kegiatan=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaKegiatan);
            ps.setString(2, keterangan);
            ps.setString(3, idKegiatan);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Ubah kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data kegiatan
    public boolean hapus() {
        String sql = "DELETE FROM kegiatan WHERE id_kegiatan=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idKegiatan);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Hapus kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Menampilkan semua data kegiatan
    public List<modelKegiatan> tampilSemua() {
        List<modelKegiatan> daftar = new ArrayList<>();

        String sql = "SELECT * FROM kegiatan";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelKegiatan kegiatan = new modelKegiatan(
                        rs.getString("id_kegiatan"),
                        rs.getString("nama_kegiatan"),
                        rs.getString("keterangan")
                );

                daftar.add(kegiatan);
            }

        } catch (SQLException e) {
            System.out.println("Tampil kegiatan gagal: " + e.getMessage());
        }

        return daftar;
    }
}
