/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author HP 14s Ryzen
 */
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class modelPeriodeAjaran {
     // Atribut untuk menyimpan data periode ajaran
    private String idPeriode, namaPeriode, status;
    private Date tanggalMulai, tanggalSelesai;
    
        // Constructor kosong
    public modelPeriodeAjaran() {
    }
    // Constructor dengan parameter
    public modelPeriodeAjaran(String idPeriode, String namaPeriode,
            Date tanggalMulai, Date tanggalSelesai, String status) {
        this.idPeriode = idPeriode;
        this.namaPeriode = namaPeriode;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
        this.status = status;
    }
        // Getter dan Setter ID Periode
    public String getIdPeriode() {
        return idPeriode;
    }

    public void setIdPeriode(String idPeriode) {
        this.idPeriode = UUID.randomUUID().toString();
    }

    // Getter dan Setter Nama Periode
    public String getNamaPeriode() {
        return namaPeriode;
    }

    public void setNamaPeriode(String namaPeriode) {
        this.namaPeriode = namaPeriode;
    }

    // Getter dan Setter Tanggal Mulai
    public Date getTanggalMulai() {
        return tanggalMulai;
    }

    public void setTanggalMulai(Date tanggalMulai) {
        this.tanggalMulai = tanggalMulai;
    }

    // Getter dan Setter Tanggal Selesai
    public Date getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(Date tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

    // Getter dan Setter Status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
        // Menambahkan data periode ajaran ke database
    public boolean tambah() {
        String sql = "INSERT INTO periode_ajaran "
                + "(id_periode, nama_periode, tanggal_mulai, tanggal_selesai, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPeriode);
            ps.setString(2, namaPeriode);
            ps.setDate(3, tanggalMulai);
            ps.setDate(4, tanggalSelesai);
            ps.setString(5, status);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan periode ajaran: " + e.getMessage());
            return false;
        }
    }
        // Mengubah data periode ajaran berdasarkan ID Periode
    public boolean ubah() {
        String sql = "UPDATE periode_ajaran SET nama_periode=?, "
                + "tanggal_mulai=?, tanggal_selesai=?, status=? "
                + "WHERE id_periode=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaPeriode);
            ps.setDate(2, tanggalMulai);
            ps.setDate(3, tanggalSelesai);
            ps.setString(4, status);
            ps.setString(5, idPeriode);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah periode ajaran: " + e.getMessage());
            return false;
        }
    }
        // Menghapus data periode ajaran berdasarkan ID Periode
    public boolean hapus() {
        String sql = "DELETE FROM periode_ajaran WHERE id_periode=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPeriode);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus periode ajaran: " + e.getMessage());
            return false;
        }
    }
        // Menampilkan seluruh data periode ajaran berdasarkan nama periode
    public List<modelPeriodeAjaran> tampilSemua() {
        List<modelPeriodeAjaran> daftar = new ArrayList<>();

        String sql = "SELECT * FROM periode_ajaran ORDER BY nama_periode ASC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                // Membuat objek periode menggunakan constructor berparameter
                modelPeriodeAjaran periode = new modelPeriodeAjaran(
                        rs.getString("id_periode"),
                        rs.getString("nama_periode"),
                        rs.getDate("tanggal_mulai"),
                        rs.getDate("tanggal_selesai"),
                        rs.getString("status")
                );

                daftar.add(periode);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan periode ajaran: " + e.getMessage());
        }

        return daftar;
    }
        // Mencari ID periode berdasarkan nama periode
    public String cariIdPeriode(String namaPeriode) {
        String id = null;

        String sql = "SELECT id_periode FROM periode_ajaran "
                   + "WHERE nama_periode = ?";

        try {
            Connection conn = koneksi.getConnection();

            if (conn == null) {
                return null;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, namaPeriode);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        id = rs.getString("id_periode");
                    }
                }
            } finally {
                conn.close();
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari ID periode: " + e.getMessage());
        }

        return id;
    }
}
