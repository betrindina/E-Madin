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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelLogAbsensi {
     private int idLog;
      private String idAbsensi, idSantri, statusBaru,aksi;
       private Timestamp waktuLog;
       // Constructor
    public modelLogAbsensi() {
    }

    // Constructor dengan parameter
    public modelLogAbsensi(int idLog, String idAbsensi, String idSantri,
            String statusBaru, Timestamp waktuLog, String aksi) {
        this.idLog = idLog;
        this.idAbsensi = idAbsensi;
        this.idSantri = idSantri;
        this.statusBaru = statusBaru;
        this.waktuLog = waktuLog;
        this.aksi = aksi;
    }

    // Getter dan Setter
    public int getIdLog() {
        return idLog;
    }

    public void setIdLog(int idLog) {
        this.idLog = idLog;
    }

    public String getIdAbsensi() {
        return idAbsensi;
    }

    public void setIdAbsensi(String idAbsensi) {
        this.idAbsensi = idAbsensi;
    }

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = idSantri;
    }

    public String getStatusBaru() {
        return statusBaru;
    }

    public void setStatusBaru(String statusBaru) {
        this.statusBaru = statusBaru;
    }

    public Timestamp getWaktuLog() {
        return waktuLog;
    }

    public void setWaktuLog(Timestamp waktuLog) {
        this.waktuLog = waktuLog;
    }

    public String getAksi() {
        return aksi;
    }

    public void setAksi(String aksi) {
        this.aksi = aksi;
    }

    // Method tampil semua data log absensi
    public List<modelLogAbsensi> tampilSemua() {
        List<modelLogAbsensi> daftar = new ArrayList<>();

        String sql = "SELECT * FROM log_absensi ORDER BY waktu_log DESC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelLogAbsensi log = new modelLogAbsensi(
                    rs.getInt("id_log"),
                    rs.getString("id_absensi"),
                    rs.getString("id_santri"),
                    rs.getString("status_baru"),
                    rs.getTimestamp("waktu_log"),
                    rs.getString("aksi")
                );

                daftar.add(log);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan log absensi: " + e.getMessage());
        }

        return daftar;
    }
}
