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
     // Atribut
    private String idJadwal, idKegiatan;
    private Date tanggal;
    private Time jamMulai, jamSelesai;

    // Constructor kosong
    public modelJadwalKegiatan() {
    }

    // Constructor dengan parameter
    public modelJadwalKegiatan(String idJadwal, String idKegiatan,
            Date tanggal, Time jamMulai, Time jamSelesai) {
        this.idJadwal = idJadwal;
        this.idKegiatan = idKegiatan;
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    // Getter dan Setter
    public String getIdJadwal() {
        return idJadwal;
    }

    public void setIdJadwal(String idJadwal) {
        this.idJadwal = UUID.randomUUID().toString();
    }

    public String getIdKegiatan() {
        return idKegiatan;
    }

    public void setIdKegiatan(String idKegiatan) {
        this.idKegiatan = idKegiatan;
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

    // Menambahkan data jadwal kegiatan
    public boolean tambah() {
        String sql = "INSERT INTO jadwal_kegiatan "
                + "(id_jadwal, id_kegiatan, tanggal, jam_mulai, jam_selesai) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idJadwal);
            ps.setString(2, idKegiatan);
            ps.setDate(3, tanggal);
            ps.setTime(4, jamMulai);
            ps.setTime(5, jamSelesai);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Tambah jadwal kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengubah data jadwal kegiatan
    public boolean ubah() {
        String sql = "UPDATE jadwal_kegiatan SET id_kegiatan=?, "
                + "tanggal=?, jam_mulai=?, jam_selesai=? "
                + "WHERE id_jadwal=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idKegiatan);
            ps.setDate(2, tanggal);
            ps.setTime(3, jamMulai);
            ps.setTime(4, jamSelesai);
            ps.setString(5, idJadwal);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Ubah jadwal kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data jadwal kegiatan
    public boolean hapus() {
        String sql = "DELETE FROM jadwal_kegiatan WHERE id_jadwal=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idJadwal);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Hapus jadwal kegiatan gagal: " + e.getMessage());
            return false;
        }
    }

    // Menampilkan semua data jadwal kegiatan
    public List<modelJadwalKegiatan> tampilSemua() {
        List<modelJadwalKegiatan> daftar = new ArrayList<>();

        String sql = "SELECT * FROM jadwal_kegiatan";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelJadwalKegiatan jadwal = new modelJadwalKegiatan(
                        rs.getString("id_jadwal"),
                        rs.getString("id_kegiatan"),
                        rs.getDate("tanggal"),
                        rs.getTime("jam_mulai"),
                        rs.getTime("jam_selesai")
                );

                daftar.add(jadwal);
            }

        } catch (SQLException e) {
            System.out.println("Tampil jadwal kegiatan gagal: " + e.getMessage());
        }

        return daftar;
    }
}
