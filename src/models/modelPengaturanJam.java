package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelPengaturanJam {
     private int idPengaturan,toleransiMenit;;
    private String kategori,zonaWaktu;;
    private Time jamMulai,jamSelesai;;
   // Constructor
    public modelPengaturanJam() {
    }

    // Constructor dengan parameter
    public modelPengaturanJam(int idPengaturan, String kategori,
            Time jamMulai, Time jamSelesai,
            int toleransiMenit, String zonaWaktu) {
        this.idPengaturan = idPengaturan;
        this.kategori = kategori;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.toleransiMenit = toleransiMenit;
        this.zonaWaktu = zonaWaktu;
    }

    // Getter dan Setter
    public int getIdPengaturan() {
        return idPengaturan;
    }

    public void setIdPengaturan(int idPengaturan) {
        this.idPengaturan = idPengaturan;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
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

    public int getToleransiMenit() {
        return toleransiMenit;
    }

    public void setToleransiMenit(int toleransiMenit) {
        this.toleransiMenit = toleransiMenit;
    }

    public String getZonaWaktu() {
        return zonaWaktu;
    }

    public void setZonaWaktu(String zonaWaktu) {
        this.zonaWaktu = zonaWaktu;
    }

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO pengaturan_jam "
                + "(kategori, jam_mulai, jam_selesai, "
                + "toleransi_menit, zona_waktu) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, kategori);
            ps.setTime(2, jamMulai);
            ps.setTime(3, jamSelesai);
            ps.setInt(4, toleransiMenit);
            ps.setString(5, zonaWaktu);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah pengaturan jam: " + e.getMessage());
            return false;
        }
    }

    // Method ubah data
    public boolean ubah() {
        String sql = "UPDATE pengaturan_jam SET "
                + "kategori = ?, jam_mulai = ?, jam_selesai = ?, "
                + "toleransi_menit = ?, zona_waktu = ? "
                + "WHERE id_pengaturan = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, kategori);
            ps.setTime(2, jamMulai);
            ps.setTime(3, jamSelesai);
            ps.setInt(4, toleransiMenit);
            ps.setString(5, zonaWaktu);
            ps.setInt(6, idPengaturan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah pengaturan jam: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM pengaturan_jam "
                + "WHERE id_pengaturan = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPengaturan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus pengaturan jam: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelPengaturanJam> tampilSemua() {
        List<modelPengaturanJam> daftar = new ArrayList<>();

        String sql = "SELECT * FROM pengaturan_jam "
                + "ORDER BY id_pengaturan ASC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelPengaturanJam pengaturan = new modelPengaturanJam(
                    rs.getInt("id_pengaturan"),
                    rs.getString("kategori"),
                    rs.getTime("jam_mulai"),
                    rs.getTime("jam_selesai"),
                    rs.getInt("toleransi_menit"),
                    rs.getString("zona_waktu")
                );

                daftar.add(pengaturan);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pengaturan jam: " + e.getMessage());
        }

        return daftar;
    }
}
