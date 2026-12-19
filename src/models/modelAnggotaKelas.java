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
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelAnggotaKelas {
     // Atribut untuk menyimpan riwayat keanggotaan kelas santri
    private String idAnggota, idSantri, idKelas, idPeriode, status;
    private Date tanggalMulai, tanggalSelesai;
    
        // Constructor kosong
    public modelAnggotaKelas() {
    }

    // Constructor dengan parameter
    public modelAnggotaKelas(String idAnggota, String idSantri,
            String idKelas, String idPeriode, Date tanggalMulai,
            Date tanggalSelesai, String status) {
        this.idAnggota = idAnggota;
        this.idSantri = idSantri;
        this.idKelas = idKelas;
        this.idPeriode = idPeriode;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
        this.status = status;
    }
        // Getter dan Setter ID Anggota
    public String getIdAnggota() {
        return idAnggota;
    }

    public void setIdAnggota(String idAnggota) {
        this.idAnggota = UUID.randomUUID().toString();
    }

    // Getter dan Setter ID Santri
    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = idSantri;
    }

    // Getter dan Setter ID Kelas
    public String getIdKelas() {
        return idKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }

    // Getter dan Setter ID Periode
    public String getIdPeriode() {
        return idPeriode;
    }

    public void setIdPeriode(String idPeriode) {
        this.idPeriode = idPeriode;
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
        // Menambahkan riwayat keanggotaan kelas santri
    public boolean tambah() {
        String sql = "INSERT INTO anggota_kelas "
                + "(id_anggota, id_santri, id_kelas, id_periode, "
                + "tanggal_mulai, tanggal_selesai, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idAnggota);
            ps.setString(2, idSantri);
            ps.setString(3, idKelas);
            ps.setString(4, idPeriode);
            ps.setDate(5, tanggalMulai);
            ps.setDate(6, tanggalSelesai);
            ps.setString(7, status);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan anggota kelas: " + e.getMessage());
            return false;
        }
    }
         // Mengubah riwayat keanggotaan berdasarkan ID Anggota
    public boolean ubah() {
        String sql = "UPDATE anggota_kelas SET id_santri=?, id_kelas=?, "
                + "id_periode=?, tanggal_mulai=?, tanggal_selesai=?, status=? "
                + "WHERE id_anggota=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idSantri);
            ps.setString(2, idKelas);
            ps.setString(3, idPeriode);
            ps.setDate(4, tanggalMulai);
            ps.setDate(5, tanggalSelesai);
            ps.setString(6, status);
            ps.setString(7, idAnggota);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah anggota kelas: " + e.getMessage());
            return false;
        }
    }
        // Menghapus riwayat keanggotaan berdasarkan ID Anggota
    public boolean hapus() {
        String sql = "DELETE FROM anggota_kelas WHERE id_anggota=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idAnggota);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus anggota kelas: " + e.getMessage());
            return false;
        }
    }
        // Menampilkan seluruh riwayat keanggotaan kelas santri
    public List<modelAnggotaKelas> tampilSemua() {
        List<modelAnggotaKelas> daftar = new ArrayList<>();

        String sql = "SELECT * FROM anggota_kelas ORDER BY tanggal_mulai DESC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                // Membuat objek anggota kelas menggunakan constructor berparameter
                modelAnggotaKelas anggota = new modelAnggotaKelas(
                        rs.getString("id_anggota"),
                        rs.getString("id_santri"),
                        rs.getString("id_kelas"),
                        rs.getString("id_periode"),
                        rs.getDate("tanggal_mulai"),
                        rs.getDate("tanggal_selesai"),
                        rs.getString("status")
                );

                daftar.add(anggota);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan anggota kelas: " + e.getMessage());
        }

        return daftar;
    }

        // Menampilkan nama kelas yang memiliki anggota aktif pada periode tertentu
    public List<String> tampilNamaKelasBerdasarkanPeriode(String idPeriode) {
        List<String> daftar = new ArrayList<>();

        String sql = "SELECT DISTINCT k.nama_kelas "
                   + "FROM anggota_kelas ak "
                   + "JOIN kelas k ON ak.id_kelas = k.id_kelas "
                   + "WHERE ak.id_periode = ? "
                   + "AND ak.status = 'AKTIF' "
                   + "AND k.status = 'AKTIF' "
                   + "ORDER BY k.nama_kelas ASC";

        try {
            Connection conn = koneksi.getConnection();

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, idPeriode);

                try (ResultSet rs = ps.executeQuery()) {
                    // Memasukkan nama kelas ke dalam daftar
                    while (rs.next()) {
                        daftar.add(rs.getString("nama_kelas"));
                    }
                }
            } finally {
                conn.close();
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan kelas berdasarkan periode: "
                    + e.getMessage());
        }

        return daftar;
    }
        // Menampilkan santri aktif berdasarkan periode dan kelas asal
    public List<modelSantri> tampilSantriBerdasarkanPeriodeDanKelas(
            String idPeriode, String idKelas) {

        List<modelSantri> daftar = new ArrayList<>();

        String sql = "SELECT s.id_santri, s.nis, s.nama, "
                   + "s.jenis_kelamin, s.id_kelas, s.status, "
                   + "k.nama_kelas "
                   + "FROM anggota_kelas ak "
                   + "JOIN santri s ON ak.id_santri = s.id_santri "
                   + "JOIN kelas k ON ak.id_kelas = k.id_kelas "
                   + "WHERE ak.id_periode = ? "
                   + "AND ak.id_kelas = ? "
                   + "AND ak.status = 'AKTIF' "
                   + "AND s.status = 'AKTIF' "
                   + "ORDER BY s.nama ASC";

        try {
            Connection conn = koneksi.getConnection();

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, idPeriode);
                ps.setString(2, idKelas);

                try (ResultSet rs = ps.executeQuery()) {
                    // Membuat objek santri dari hasil query
                    while (rs.next()) {
                        modelSantri santri = new modelSantri(
                                rs.getString("id_santri"),
                                rs.getString("nis"),
                                rs.getString("nama"),
                                rs.getString("jenis_kelamin"),
                                rs.getString("id_kelas"),
                                rs.getString("status")
                        );

                        santri.setNamaKelas(rs.getString("nama_kelas"));
                        daftar.add(santri);
                    }
                }
            } finally {
                conn.close();
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan santri berdasarkan kelas: "
                    + e.getMessage());
        }

        return daftar;
    }
    // Mencari ID kelas berdasarkan periode dan nama kelas
public String cariIdKelasBerdasarkanPeriode(
        String idPeriode, String namaKelas) {

    String id = null;

    String sql = "SELECT DISTINCT ak.id_kelas "
               + "FROM anggota_kelas ak "
               + "JOIN kelas k ON ak.id_kelas = k.id_kelas "
               + "WHERE ak.id_periode = ? "
               + "AND k.nama_kelas = ? "
               + "AND ak.status = 'AKTIF' "
               + "AND k.status = 'AKTIF'";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return null;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idPeriode);
            ps.setString(2, namaKelas);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    id = rs.getString("id_kelas");

                    if (rs.next()) {
                        System.out.println(
                                "ID kelas ditemukan lebih dari satu pada periode tersebut."
                        );
                        id = null;
                    }
                }
            }
        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println("Gagal mencari ID kelas: " + e.getMessage());
    }

    return id;
}
}
