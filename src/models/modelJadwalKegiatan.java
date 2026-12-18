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
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class modelJadwalKegiatan {

    private String idJadwal;
    private String idKegiatan;
    private String idKelas;
    private String namaKegiatan;
    private String namaKelas;
    private String status;
    private Date tanggal;
    private Time jamMulai;
    private Time jamSelesai;

    public modelJadwalKegiatan() {
    }

    public modelJadwalKegiatan(String idJadwal,
            String idKegiatan, Date tanggal,
            Time jamMulai, Time jamSelesai) {

        this.idJadwal = idJadwal;
        this.idKegiatan = idKegiatan;
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public String getIdJadwal() {
        return idJadwal;
    }

    public void setIdJadwal(String idJadwal) {
        this.idJadwal = idJadwal;
    }

    public String getIdKegiatan() {
        return idKegiatan;
    }

    public void setIdKegiatan(String idKegiatan) {
        this.idKegiatan = idKegiatan;
    }

    public String getIdKelas() {
        return idKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }

    public String getNamaKegiatan() {
        return namaKegiatan;
    }

    public void setNamaKegiatan(String namaKegiatan) {
        this.namaKegiatan = namaKegiatan;
    }

    public String getNamaKelas() {
        return namaKelas;
    }

    public void setNamaKelas(String namaKelas) {
        this.namaKelas = namaKelas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public Time getJamMulai() {
        return jamMulai;
    }

    public void setJamMulai(Time jamMulai) {
        this.jamMulai = jamMulai;
    }

    public Time getJamSelesai() {
        return jamSelesai;
    }

    public void setJamSelesai(Time jamSelesai) {
        this.jamSelesai = jamSelesai;
    }

    private boolean validasiTambah() {
        if (namaKegiatan == null || namaKegiatan.trim().isEmpty()
                || idKelas == null || idKelas.trim().isEmpty()) {
            return false;
        }

        if (tanggal == null || jamMulai == null || jamSelesai == null) {
            return false;
        }

        if (jamSelesai.compareTo(jamMulai) <= 0) {
            return false;
        }

        if (!"AKTIF".equals(status) && !"NONAKTIF".equals(status)) {
            return false;
        }

        return true;
    }

    // Menambahkan jadwal kegiatan beserta kelas
    public boolean tambah() {

        if (!validasiTambah()) {
            System.out.println("Data jadwal tidak valid.");
            return false;
        }

        String idKegiatanBaru = UUID.randomUUID().toString();
        String idJadwalBaru = UUID.randomUUID().toString();

        String sqlKegiatan = "INSERT INTO kegiatan "
                + "(id_kegiatan, nama_kegiatan) VALUES (?, ?)";

        String sqlJadwal = "INSERT INTO jadwal_kegiatan "
                + "(id_jadwal, id_kegiatan, tanggal, jam_mulai, "
                + "jam_selesai, status) VALUES (?, ?, ?, ?, ?, ?)";

        String sqlKelas = "INSERT INTO jadwal_kelas "
                + "(id_jadwal, id_kelas) VALUES (?, ?)";

        try (Connection conn = koneksi.getConnection()) {

            conn.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conn.prepareStatement(sqlKegiatan)) {
                    ps.setString(1, idKegiatanBaru);
                    ps.setString(2, namaKegiatan);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlJadwal)) {
                    ps.setString(1, idJadwalBaru);
                    ps.setString(2, idKegiatanBaru);
                    ps.setDate(3, tanggal);
                    ps.setTime(4, jamMulai);
                    ps.setTime(5, jamSelesai);
                    ps.setString(6, status);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlKelas)) {
                    ps.setString(1, idJadwalBaru);
                    ps.setString(2, idKelas);
                    ps.executeUpdate();
                }

                conn.commit();

                idKegiatan = idKegiatanBaru;
                idJadwal = idJadwalBaru;

                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Tambah jadwal kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengubah jadwal kegiatan
    public boolean ubah() {

        if (idJadwal == null || idJadwal.trim().isEmpty()
                || !validasiTambah()) {
            return false;
        }

        String sqlJadwal = "UPDATE jadwal_kegiatan SET "
                + "tanggal=?, jam_mulai=?, jam_selesai=?, status=? "
                + "WHERE id_jadwal=?";

        String sqlKegiatan = "UPDATE kegiatan SET nama_kegiatan=? "
                + "WHERE id_kegiatan=?";

        String sqlHapusKelas = "DELETE FROM jadwal_kelas "
                + "WHERE id_jadwal=?";

        String sqlTambahKelas = "INSERT INTO jadwal_kelas "
                + "(id_jadwal, id_kelas) VALUES (?, ?)";

        try (Connection conn = koneksi.getConnection()) {

            conn.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conn.prepareStatement(sqlKegiatan)) {
                    ps.setString(1, namaKegiatan);
                    ps.setString(2, idKegiatan);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlJadwal)) {
                    ps.setDate(1, tanggal);
                    ps.setTime(2, jamMulai);
                    ps.setTime(3, jamSelesai);
                    ps.setString(4, status);
                    ps.setString(5, idJadwal);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlHapusKelas)) {
                    ps.setString(1, idJadwal);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlTambahKelas)) {
                    ps.setString(1, idJadwal);
                    ps.setString(2, idKelas);
                    ps.executeUpdate();
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Ubah jadwal kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Menghapus jadwal kegiatan
    
// Menghapus jadwal kegiatan beserta relasinya
public boolean hapus() {

    if (idJadwal == null || idJadwal.trim().isEmpty()
            || idKegiatan == null || idKegiatan.trim().isEmpty()) {
        return false;
    }

    String sqlHapusKelas
            = "DELETE FROM jadwal_kelas WHERE id_jadwal=?";

    String sqlHapusJadwal
            = "DELETE FROM jadwal_kegiatan WHERE id_jadwal=?";

    String sqlHapusKegiatan
            = "DELETE FROM kegiatan "
            + "WHERE id_kegiatan=? "
            + "AND NOT EXISTS ("
            + "SELECT 1 FROM jadwal_kegiatan WHERE id_kegiatan=?"
            + ")";

    try (Connection conn = koneksi.getConnection()) {

        conn.setAutoCommit(false);

        try {
            // 1. Hapus relasi jadwal dengan kelas
            try (PreparedStatement ps = conn.prepareStatement(sqlHapusKelas)) {
                ps.setString(1, idJadwal);
                ps.executeUpdate();
            }

            // 2. Hapus jadwal kegiatan
            int jumlahTerhapus;

            try (PreparedStatement ps = conn.prepareStatement(sqlHapusJadwal)) {
                ps.setString(1, idJadwal);
                jumlahTerhapus = ps.executeUpdate();
            }

            if (jumlahTerhapus == 0) {
                conn.rollback();
                return false;
            }

            // 3. Hapus kegiatan jika tidak dipakai jadwal lain
            try (PreparedStatement ps = conn.prepareStatement(sqlHapusKegiatan)) {
                ps.setString(1, idKegiatan);
                ps.setString(2, idKegiatan);
                ps.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            conn.rollback();
            throw e;

        } finally {
            conn.setAutoCommit(true);
        }

    } catch (SQLException e) {
        System.out.println("Hapus jadwal kegiatan gagal: " + e.getMessage());
        return false;
    }
}


    // Mengambil seluruh data kelas
    public List<modelJadwalKegiatan> tampilKelas() {

        List<modelJadwalKegiatan> daftar = new ArrayList<>();

        String sql = "SELECT id_kelas, nama_kelas FROM kelas ORDER BY nama_kelas";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelJadwalKegiatan kelas = new modelJadwalKegiatan();

                kelas.setIdKelas(rs.getString("id_kelas"));
                kelas.setNamaKelas(rs.getString("nama_kelas"));

                daftar.add(kelas);
            }

        } catch (SQLException e) {
            System.out.println("Tampil data kelas gagal: " + e.getMessage());
        }

        return daftar;
    }

    // Menampilkan seluruh jadwal kegiatan
    public List<modelJadwalKegiatan> tampilSemua() {

        List<modelJadwalKegiatan> daftar = new ArrayList<>();

        String sql = "SELECT j.id_jadwal, j.id_kegiatan, "
                + "k.nama_kegiatan, j.tanggal, j.jam_mulai, "
                + "j.jam_selesai, j.status, jk.id_kelas, "
                + "kl.nama_kelas "
                + "FROM jadwal_kegiatan j "
                + "INNER JOIN kegiatan k ON j.id_kegiatan = k.id_kegiatan "
                + "LEFT JOIN jadwal_kelas jk ON j.id_jadwal = jk.id_jadwal "
                + "LEFT JOIN kelas kl ON jk.id_kelas = kl.id_kelas "
                + "ORDER BY j.tanggal ASC, j.jam_mulai ASC";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                modelJadwalKegiatan jadwal = new modelJadwalKegiatan(
                        rs.getString("id_jadwal"),
                        rs.getString("id_kegiatan"),
                        rs.getDate("tanggal"),
                        rs.getTime("jam_mulai"),
                        rs.getTime("jam_selesai")
                );

                jadwal.setNamaKegiatan(rs.getString("nama_kegiatan"));
                jadwal.setIdKelas(rs.getString("id_kelas"));
                jadwal.setNamaKelas(rs.getString("nama_kelas"));
                jadwal.setStatus(rs.getString("status"));

                daftar.add(jadwal);
            }

        } catch (SQLException e) {
            System.out.println("Tampil jadwal kegiatan gagal: " + e.getMessage());
        }

        return daftar;
    }
}
