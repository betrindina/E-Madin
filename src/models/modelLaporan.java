
package models;

import config.koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import java.util.ArrayList;
import java.util.List;

public class modelLaporan {

    // =========================================
    // STRUKTUR HASIL LAPORAN
    // =========================================

    public static class HasilLaporan {

        private final String[] kolom;
        private final List<Object[]> data;

        public HasilLaporan(String[] kolom, List<Object[]> data) {
            this.kolom = kolom;
            this.data = data;
        }

        public String[] getKolom() {
            return kolom;
        }

        public List<Object[]> getData() {
            return data;
        }
    }

    // =========================================
    // KONEKSI DATABASE
    // =========================================

    private Connection getKoneksi() throws SQLException {

        Connection conn = koneksi.getConnection();

        if (conn == null) {
            throw new SQLException("Koneksi database gagal.");
        }

        return conn;
    }

    // =========================================
    // DETAIL ABSENSI HARIAN
    // =========================================

    public HasilLaporan tampilDetailAbsensi(
            Date tanggalMulai,
            Date tanggalSelesai,
            String kategori) throws SQLException {

        StringBuilder sql = new StringBuilder();

        sql.append(
            "SELECT v.tanggal, v.nis, v.nama_santri, "
          + "v.nama_kelas, v.kategori, v.status, "
          + "v.metode, v.keterangan "
          + "FROM vw_laporan_absensi v "
          + "WHERE v.tanggal BETWEEN ? AND ? "
        );

        if (!"SEMUA".equalsIgnoreCase(kategori)) {
            sql.append("AND v.kategori = ? ");
        }

        sql.append(
            "ORDER BY v.tanggal DESC, v.nama_santri ASC"
        );

        List<Object[]> data = new ArrayList<>();

        try (Connection conn = getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setDate(1, tanggalMulai);
            ps.setDate(2, tanggalSelesai);

            if (!"SEMUA".equalsIgnoreCase(kategori)) {
                ps.setString(3, kategori.toUpperCase());
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    data.add(new Object[]{
                        rs.getDate("tanggal"),
                        rs.getString("nis"),
                        rs.getString("nama_santri"),
                        rs.getString("nama_kelas"),
                        rs.getString("kategori"),
                        rs.getString("status"),
                        rs.getString("metode"),
                        rs.getString("keterangan")
                    });
                }
            }
        }

        return new HasilLaporan(
            new String[]{
                "Tanggal",
                "NIS",
                "Nama Santri",
                "Kelas",
                "Aktivitas",
                "Status",
                "Metode",
                "Keterangan"
            },
            data
        );
    }

    // =========================================
    // REKAPITULASI KEHADIRAN PER SANTRI
    // =========================================

    public HasilLaporan tampilRekapKehadiran(
            Date tanggalMulai,
            Date tanggalSelesai,
            String kategori) throws SQLException {

        StringBuilder sql = new StringBuilder();

        sql.append(
            "SELECT s.nis, "
          + "s.nama AS nama_santri, "
          + "k.nama_kelas, "
          + "COUNT(a.id_absensi) AS jumlah_catatan, "
          + "COALESCE(SUM(CASE WHEN a.status = 'HADIR' "
          + "THEN 1 ELSE 0 END), 0) AS hadir, "
          + "COALESCE(SUM(CASE WHEN a.status = 'IZIN' "
          + "THEN 1 ELSE 0 END), 0) AS izin, "
          + "COALESCE(SUM(CASE WHEN a.status = 'SAKIT' "
          + "THEN 1 ELSE 0 END), 0) AS sakit, "
          + "COALESCE(SUM(CASE WHEN a.status = 'ALFA' "
          + "THEN 1 ELSE 0 END), 0) AS alfa "
          + "FROM santri s "
          + "LEFT JOIN kelas k ON k.id_kelas = s.id_kelas "
          + "LEFT JOIN absensi a ON a.id_santri = s.id_santri "
          + "AND a.tanggal BETWEEN ? AND ? "
        );

        if ("SEMUA".equalsIgnoreCase(kategori)) {

            sql.append(
                "AND a.kategori IN ('DINIYAH', 'SAWIR') "
            );

        } else {

            sql.append("AND a.kategori = ? ");
        }

        sql.append(
            "WHERE s.status = 'AKTIF' "
          + "GROUP BY s.id_santri, s.nis, s.nama, k.nama_kelas "
          + "ORDER BY k.nama_kelas, s.nama"
        );

        List<Object[]> data = new ArrayList<>();

        try (Connection conn = getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setDate(1, tanggalMulai);
            ps.setDate(2, tanggalSelesai);

            if (!"SEMUA".equalsIgnoreCase(kategori)) {
                ps.setString(3, kategori.toUpperCase());
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    data.add(new Object[]{
                        rs.getString("nis"),
                        rs.getString("nama_santri"),
                        rs.getString("nama_kelas"),
                        rs.getInt("jumlah_catatan"),
                        rs.getInt("hadir"),
                        rs.getInt("izin"),
                        rs.getInt("sakit"),
                        rs.getInt("alfa")
                    });
                }
            }
        }

        return new HasilLaporan(
            new String[]{
                "NIS",
                "Nama Santri",
                "Kelas",
                "Jumlah Catatan",
                "Hadir",
                "Izin",
                "Sakit",
                "Alfa"
            },
            data
        );
    }

    // =========================================
    // REKAPITULASI KEHADIRAN PER KELAS
    // =========================================

    public HasilLaporan tampilRekapPerKelas(
            Date tanggalMulai,
            Date tanggalSelesai,
            String kategori) throws SQLException {

        StringBuilder sql = new StringBuilder();

        sql.append(
            "SELECT k.nama_kelas, "
          + "COUNT(DISTINCT s.id_santri) AS jumlah_santri, "
          + "COUNT(a.id_absensi) AS jumlah_catatan, "
          + "COALESCE(SUM(CASE WHEN a.status = 'HADIR' "
          + "THEN 1 ELSE 0 END), 0) AS hadir, "
          + "COALESCE(SUM(CASE WHEN a.status = 'IZIN' "
          + "THEN 1 ELSE 0 END), 0) AS izin, "
          + "COALESCE(SUM(CASE WHEN a.status = 'SAKIT' "
          + "THEN 1 ELSE 0 END), 0) AS sakit, "
          + "COALESCE(SUM(CASE WHEN a.status = 'ALFA' "
          + "THEN 1 ELSE 0 END), 0) AS alfa "
          + "FROM kelas k "
          + "JOIN santri s ON s.id_kelas = k.id_kelas "
          + "LEFT JOIN absensi a ON a.id_santri = s.id_santri "
          + "AND a.tanggal BETWEEN ? AND ? "
        );

        if ("SEMUA".equalsIgnoreCase(kategori)) {

            sql.append(
                "AND a.kategori IN ('DINIYAH', 'SAWIR') "
            );

        } else {

            sql.append("AND a.kategori = ? ");
        }

        sql.append(
            "WHERE s.status = 'AKTIF' "
          + "GROUP BY k.id_kelas, k.nama_kelas "
          + "ORDER BY k.nama_kelas"
        );

        List<Object[]> data = new ArrayList<>();

        try (Connection conn = getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setDate(1, tanggalMulai);
            ps.setDate(2, tanggalSelesai);

            if (!"SEMUA".equalsIgnoreCase(kategori)) {
                ps.setString(3, kategori.toUpperCase());
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    data.add(new Object[]{
                        rs.getString("nama_kelas"),
                        rs.getInt("jumlah_santri"),
                        rs.getInt("jumlah_catatan"),
                        rs.getInt("hadir"),
                        rs.getInt("izin"),
                        rs.getInt("sakit"),
                        rs.getInt("alfa")
                    });
                }
            }
        }

        return new HasilLaporan(
            new String[]{
                "Kelas",
                "Jumlah Santri",
                "Jumlah Catatan",
                "Hadir",
                "Izin",
                "Sakit",
                "Alfa"
            },
            data
        );
    }

    // =========================================
    // DETAIL ABSENSI KEGIATAN
    // =========================================

    public HasilLaporan tampilDetailKegiatan(
            Date tanggalMulai,
            Date tanggalSelesai) throws SQLException {

        String sql =
            "SELECT a.tanggal, "
          + "s.nis, "
          + "s.nama AS nama_santri, "
          + "k.nama_kelas, "
          + "kg.nama_kegiatan, "
          + "a.status, "
          + "a.metode, "
          + "a.keterangan "
          + "FROM absensi a "
          + "JOIN santri s ON s.id_santri = a.id_santri "
          + "LEFT JOIN kelas k ON k.id_kelas = s.id_kelas "
          + "LEFT JOIN jadwal_kegiatan jk "
          + "ON jk.id_jadwal = a.id_jadwal "
          + "LEFT JOIN kegiatan kg "
          + "ON kg.id_kegiatan = jk.id_kegiatan "
          + "WHERE a.kategori = 'KEGIATAN' "
          + "AND a.tanggal BETWEEN ? AND ? "
          + "ORDER BY a.tanggal DESC, kg.nama_kegiatan, s.nama";

        List<Object[]> data = new ArrayList<>();

        try (Connection conn = getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, tanggalMulai);
            ps.setDate(2, tanggalSelesai);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    data.add(new Object[]{
                        rs.getDate("tanggal"),
                        rs.getString("nis"),
                        rs.getString("nama_santri"),
                        rs.getString("nama_kelas"),
                        rs.getString("nama_kegiatan"),
                        rs.getString("status"),
                        rs.getString("metode"),
                        rs.getString("keterangan")
                    });
                }
            }
        }

        return new HasilLaporan(
            new String[]{
                "Tanggal",
                "NIS",
                "Nama Santri",
                "Kelas",
                "Nama Kegiatan",
                "Status",
                "Metode",
                "Keterangan"
            },
            data
        );
    }

    // =========================================
    // REKAP KEHADIRAN KEGIATAN PER SANTRI
    // =========================================

    public HasilLaporan tampilRekapKehadiranKegiatan(
            Date tanggalMulai,
            Date tanggalSelesai) throws SQLException {

        String sql =
            "SELECT s.nis, "
          + "s.nama AS nama_santri, "
          + "k.nama_kelas, "
          + "COUNT(a.id_absensi) AS jumlah_catatan, "
          + "COALESCE(SUM(CASE WHEN a.status = 'HADIR' "
          + "THEN 1 ELSE 0 END), 0) AS hadir, "
          + "COALESCE(SUM(CASE WHEN a.status = 'IZIN' "
          + "THEN 1 ELSE 0 END), 0) AS izin, "
          + "COALESCE(SUM(CASE WHEN a.status = 'SAKIT' "
          + "THEN 1 ELSE 0 END), 0) AS sakit, "
          + "COALESCE(SUM(CASE WHEN a.status = 'ALFA' "
          + "THEN 1 ELSE 0 END), 0) AS alfa "
          + "FROM santri s "
          + "LEFT JOIN kelas k ON k.id_kelas = s.id_kelas "
          + "LEFT JOIN absensi a ON a.id_santri = s.id_santri "
          + "AND a.kategori = 'KEGIATAN' "
          + "AND a.tanggal BETWEEN ? AND ? "
          + "WHERE s.status = 'AKTIF' "
          + "GROUP BY s.id_santri, s.nis, s.nama, k.nama_kelas "
          + "ORDER BY k.nama_kelas, s.nama";

        List<Object[]> data = new ArrayList<>();

        try (Connection conn = getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, tanggalMulai);
            ps.setDate(2, tanggalSelesai);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    data.add(new Object[]{
                        rs.getString("nis"),
                        rs.getString("nama_santri"),
                        rs.getString("nama_kelas"),
                        rs.getInt("jumlah_catatan"),
                        rs.getInt("hadir"),
                        rs.getInt("izin"),
                        rs.getInt("sakit"),
                        rs.getInt("alfa")
                    });
                }
            }
        }

        return new HasilLaporan(
            new String[]{
                "NIS",
                "Nama Santri",
                "Kelas",
                "Jumlah Catatan",
                "Hadir",
                "Izin",
                "Sakit",
                "Alfa"
            },
            data
        );
    }

    // =========================================
    // REKAP PER KELAS KEGIATAN
    // =========================================

    public HasilLaporan tampilRekapPerKelasKegiatan(
            Date tanggalMulai,
            Date tanggalSelesai) throws SQLException {

        String sql =
            "SELECT k.nama_kelas, "
          + "COUNT(DISTINCT s.id_santri) AS jumlah_santri, "
          + "COUNT(a.id_absensi) AS jumlah_catatan, "
          + "COALESCE(SUM(CASE WHEN a.status = 'HADIR' "
          + "THEN 1 ELSE 0 END), 0) AS hadir, "
          + "COALESCE(SUM(CASE WHEN a.status = 'IZIN' "
          + "THEN 1 ELSE 0 END), 0) AS izin, "
          + "COALESCE(SUM(CASE WHEN a.status = 'SAKIT' "
          + "THEN 1 ELSE 0 END), 0) AS sakit, "
          + "COALESCE(SUM(CASE WHEN a.status = 'ALFA' "
          + "THEN 1 ELSE 0 END), 0) AS alfa "
          + "FROM kelas k "
          + "JOIN santri s ON s.id_kelas = k.id_kelas "
          + "LEFT JOIN absensi a ON a.id_santri = s.id_santri "
          + "AND a.kategori = 'KEGIATAN' "
          + "AND a.tanggal BETWEEN ? AND ? "
          + "WHERE s.status = 'AKTIF' "
          + "GROUP BY k.id_kelas, k.nama_kelas "
          + "ORDER BY k.nama_kelas";

        List<Object[]> data = new ArrayList<>();

        try (Connection conn = getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, tanggalMulai);
            ps.setDate(2, tanggalSelesai);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    data.add(new Object[]{
                        rs.getString("nama_kelas"),
                        rs.getInt("jumlah_santri"),
                        rs.getInt("jumlah_catatan"),
                        rs.getInt("hadir"),
                        rs.getInt("izin"),
                        rs.getInt("sakit"),
                        rs.getInt("alfa")
                    });
                }
            }
        }

        return new HasilLaporan(
            new String[]{
                "Kelas",
                "Jumlah Santri",
                "Jumlah Catatan",
                "Hadir",
                "Izin",
                "Sakit",
                "Alfa"
            },
            data
        );
    }
}
