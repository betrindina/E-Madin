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
/**
 *
 * @author HP 14s Ryzen
 */
public class modelHakAkses {
      // Atribut
    private int idHakAkses;
    private String namaPeran, daftarIzin;

    // Constructor kosong
    public modelHakAkses() {
    }
    // Constructor dengan parameter
    public modelHakAkses(int idHakAkses, String namaPeran, String daftarIzin) {
        this.idHakAkses = idHakAkses;
        this.namaPeran = namaPeran;
        this.daftarIzin = daftarIzin;
    }

    // Getter dan Setter
    public int getIdHakAkses() {
        return idHakAkses;
    }

    public void setIdHakAkses(int idHakAkses) {
        this.idHakAkses = idHakAkses;
    }

    public String getNamaPeran() {
        return namaPeran;
    }

    public void setNamaPeran(String namaPeran) {
        this.namaPeran = namaPeran;
    }

    public String getDaftarIzin() {
        return daftarIzin;
    }

    public void setDaftarIzin(String daftarIzin) {
        this.daftarIzin = daftarIzin;
    }

    // Menambahkan data hak akses
    public boolean tambah() {
        String sql = "INSERT INTO hak_akses (nama_peran, daftar_izin) "
                + "VALUES (?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaPeran);
            ps.setString(2, daftarIzin);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Tambah hak akses gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengubah data hak akses
    public boolean ubah() {
        String sql = "UPDATE hak_akses SET nama_peran=?, daftar_izin=? "
                + "WHERE id_hak_akses=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaPeran);
            ps.setString(2, daftarIzin);
            ps.setInt(3, idHakAkses);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Ubah hak akses gagal: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data hak akses
    public boolean hapus() {
        String sql = "DELETE FROM hak_akses WHERE id_hak_akses=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idHakAkses);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Hapus hak akses gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengambil data hak akses berdasarkan ID
public modelHakAkses cariBerdasarkanId(int idHakAkses) {
    String sql = "SELECT * FROM hak_akses WHERE id_hak_akses=?";

    try {
        Connection conn = koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, idHakAkses);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new modelHakAkses(
                    rs.getInt("id_hak_akses"),
                    rs.getString("nama_peran"),
                    rs.getString("daftar_izin")
            );
        }

    } catch (SQLException e) {
        System.out.println("Gagal mencari hak akses: " + e.getMessage());
    }

    return null;
}

    // Menampilkan semua data hak akses
    public List<modelHakAkses> tampilSemua() {
        List<modelHakAkses> daftar = new ArrayList<>();

        String sql = "SELECT * FROM hak_akses";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelHakAkses hakAkses = new modelHakAkses(
                        rs.getInt("id_hak_akses"),
                        rs.getString("nama_peran"),
                        rs.getString("daftar_izin")
                );

                daftar.add(hakAkses);
            }

        } catch (SQLException e) {
            System.out.println("Tampil hak akses gagal: " + e.getMessage());
        }

        return daftar;
    }
}
