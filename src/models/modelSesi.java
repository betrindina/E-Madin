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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class modelSesi {
     // Atribut
    private String idSesi, idAkun;
    private Timestamp waktuMasuk, kedaluwarsaPada;
    private boolean aktif;
    
    // Constructor kosong
    public modelSesi() {
    }
    // Constructor dengan parameter
    public modelSesi(String idSesi, String idAkun,
            Timestamp waktuMasuk, Timestamp kedaluwarsaPada,
            boolean aktif) {
        this.idSesi = idSesi;
        this.idAkun = idAkun;
        this.waktuMasuk = waktuMasuk;
        this.kedaluwarsaPada = kedaluwarsaPada;
        this.aktif = aktif;
    }

    // Getter dan Setter
    public String getIdSesi() {
        return idSesi;
    }
    public void setIdSesi(String idSesi) {
        this.idSesi = idSesi;
    }
    public String getIdAkun() {
        return idAkun;
    }
    public void setIdAkun(String idAkun) {
        this.idAkun = idAkun;
    }
    public Timestamp getWaktuMasuk() {
        return waktuMasuk;
    }
    public void setWaktuMasuk(Timestamp waktuMasuk) {
        this.waktuMasuk = waktuMasuk;
    }
    public Timestamp getKedaluwarsaPada() {
        return kedaluwarsaPada;
    }
    public void setKedaluwarsaPada(Timestamp kedaluwarsaPada) {
        this.kedaluwarsaPada = kedaluwarsaPada;
    }
    public boolean isAktif() {
        return aktif;
    }
    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }
    
    // Menambahkan data sesi
    public boolean tambah() {
        String sql = "INSERT INTO sesi "
                + "(id_sesi, id_akun, kedaluwarsa_pada, aktif) "
                + "VALUES (?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idSesi);
            ps.setString(2, idAkun);
            ps.setTimestamp(3, kedaluwarsaPada);
            ps.setBoolean(4, aktif);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Tambah sesi gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengubah data sesi
    public boolean ubah() {
        String sql = "UPDATE sesi SET id_akun=?, "
                + "kedaluwarsa_pada=?, aktif=? "
                + "WHERE id_sesi=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idAkun);
            ps.setTimestamp(2, kedaluwarsaPada);
            ps.setBoolean(3, aktif);
            ps.setString(4, idSesi);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Ubah sesi gagal: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data sesi
    public boolean hapus() {
        String sql = "DELETE FROM sesi WHERE id_sesi=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idSesi);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Hapus sesi gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengakhiri sesi
    public boolean akhiriSesi() {
        String sql = "UPDATE sesi SET aktif=FALSE WHERE id_sesi=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idSesi);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Akhiri sesi gagal: " + e.getMessage());
            return false;
        }
    }

    // Menampilkan semua data sesi
    public List<modelSesi> tampilSemua() {
        List<modelSesi> daftar = new ArrayList<>();

        String sql = "SELECT * FROM sesi";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelSesi sesi = new modelSesi(
                        rs.getString("id_sesi"),
                        rs.getString("id_akun"),
                        rs.getTimestamp("waktu_masuk"),
                        rs.getTimestamp("kedaluwarsa_pada"),
                        rs.getBoolean("aktif")
                );

                daftar.add(sesi);
            }

        } catch (SQLException e) {
            System.out.println("Tampil sesi gagal: " + e.getMessage());
        }

        return daftar;
    }
}

