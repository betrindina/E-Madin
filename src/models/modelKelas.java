
package models;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class modelKelas {

    private String idKelas, namaKelas, tingkat, tahunAjaran;
    private String idGuru, status, idPeriode;

    // Mencari ID kelas berdasarkan nama kelas
    public String cariIdKelas(String namaKelas) {
        String id = null;

        String sql = "SELECT id_kelas FROM kelas "
                   + "WHERE nama_kelas = ? AND status = 'AKTIF'";

        try {
            Connection conn = koneksi.getConnection();

            if (conn == null) {
                return null;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, namaKelas);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        id = rs.getString("id_kelas");

                        // Pastikan nama kelas tidak menghasilkan ID ganda
                        if (rs.next()) {
                            System.out.println("Nama kelas ditemukan lebih dari satu.");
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
    // Mengambil daftar kelas yang aktif
public List<String> tampilNamaKelas() {
    List<String> daftar = new ArrayList<>();

    String sql = "SELECT nama_kelas FROM kelas "
               + "WHERE status = 'AKTIF' "
               + "ORDER BY nama_kelas ASC";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return daftar;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(rs.getString("nama_kelas"));
            }

        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println("Gagal menampilkan kelas: " + e.getMessage());
    }

    return daftar;
}
}
