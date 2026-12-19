
package models;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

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
   // Mengambil daftar kelas aktif yang belum memiliki wali kelas.
public List<String> tampilNamaKelas() {
    List<String> daftar = new ArrayList<>();

    // Hanya mengambil kelas yang belum memiliki wali kelas.
    String sql = "SELECT nama_kelas FROM kelas "
               + "WHERE status = 'AKTIF' "
               + "AND id_guru IS NULL "
               + "ORDER BY nama_kelas ASC";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return daftar;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Memasukkan nama kelas yang tersedia ke dalam daftar.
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

// Menghubungkan guru sebagai wali kelas
public boolean aturWaliKelas(String idKelas, String idGuru) {
    String sql = "UPDATE kelas SET id_guru = ? "
               + "WHERE id_kelas = ? AND id_guru IS NULL";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idGuru);
            ps.setString(2, idKelas);

            return ps.executeUpdate() > 0;

        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println("Gagal mengatur wali kelas: " + e.getMessage());
        return false;
    }
}
// Mencari ID kelas berdasarkan ID guru yang menjadi wali kelas.
public String cariIdKelasBerdasarkanGuru(String idGuru) {

    String id = null;

    String sql = "SELECT id_kelas FROM kelas WHERE id_guru = ?";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return null;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idGuru);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    id = rs.getString("id_kelas");
                }
            }

        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println("Gagal mencari kelas wali: " + e.getMessage());
    }

    return id;
}

// Melepaskan penugasan guru dari kelas sebelumnya.
public boolean lepasWaliKelas(String idGuru) {

    String sql = "UPDATE kelas SET id_guru = NULL WHERE id_guru = ?";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idGuru);
            return ps.executeUpdate() >= 0;

        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println("Gagal melepas wali kelas: " + e.getMessage());
        return false;
    }
}

    // Menampilkan seluruh nama kelas yang masih aktif
    public List<String> tampilNamaKelasAktif() {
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

                // Memasukkan nama kelas aktif ke dalam daftar
                while (rs.next()) {
                    daftar.add(rs.getString("nama_kelas"));
                }

            } finally {
                conn.close();
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan kelas aktif: " + e.getMessage());
        }

        return daftar;
    }
  // Mengambil daftar kelas beserta ID untuk pilihan ComboBox santri
public Map<String, String> tampilDaftarKelasUntukCombo() {

    Map<String, String> daftar = new LinkedHashMap<>();

    String sql = "SELECT k.id_kelas, k.nama_kelas, "
               + "p.nama_periode "
               + "FROM kelas k "
               + "JOIN periode_ajaran p "
               + "ON k.id_periode = p.id_periode "
               + "WHERE k.status = 'AKTIF' "
               + "AND k.id_guru IS NULL "
               + "ORDER BY k.nama_kelas ASC, p.nama_periode ASC";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return daftar;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String idKelas = rs.getString("id_kelas");
                String namaKelas = rs.getString("nama_kelas");
                String namaPeriode = rs.getString("nama_periode");

                // Menampilkan nama kelas dan nama periode
                String label = namaKelas + " - " + namaPeriode;

                // Menambahkan ID singkat jika label masih sama
                if (daftar.containsKey(label)) {
                    label += " (" + idKelas.substring(
                            Math.max(0, idKelas.length() - 6)
                    ) + ")";
                }

                daftar.put(label, idKelas);
            }

        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println(
                "Gagal menampilkan daftar kelas: " + e.getMessage()
        );
    }

    return daftar;
}

// Mencari ID kelas berdasarkan nama dan periode ajaran
public String cariIdKelasBerdasarkanPeriode(
        String namaKelas, String idPeriode) {

    String sql = "SELECT id_kelas FROM kelas "
            + "WHERE nama_kelas = ? "
            + "AND id_periode = ? "
            + "AND status = 'AKTIF'";

    try {
        Connection conn = koneksi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, namaKelas);
        ps.setString(2, idPeriode);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String idKelas = rs.getString("id_kelas");

            // Memastikan tidak ada kelas dengan nama dan periode ganda
            if (rs.next()) {
                return null;
            }

            return idKelas;
        }

    } catch (SQLException e) {
        System.out.println(
                "Gagal mencari kelas berdasarkan periode: "
                + e.getMessage()
        );
    }

    return null;
}
}
