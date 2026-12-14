package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelProfilMadrasah {
    private String idProfil,namaMadrasah,nism,alamat,telepon,logo,tahunAjaran, email;
    // Constructor
    public modelProfilMadrasah() {
    }

    // Constructor dengan parameter
    public modelProfilMadrasah(String idProfil, String namaMadrasah,
            String nism, String alamat, String telepon,
            String email, String logo, String tahunAjaran) {
        this.idProfil = idProfil;
        this.namaMadrasah = namaMadrasah;
        this.nism = nism;
        this.alamat = alamat;
        this.telepon = telepon;
        this.email = email;
        this.logo = logo;
        this.tahunAjaran = tahunAjaran;
    }

    // Getter dan Setter
    public String getIdProfil() {
        return idProfil;
    }

    public void setIdProfil(String idProfil) {
        this.idProfil = UUID.randomUUID().toString();
    }

    public String getNamaMadrasah() {
        return namaMadrasah;
    }

    public void setNamaMadrasah(String namaMadrasah) {
        this.namaMadrasah = namaMadrasah;
    }

    public String getNism() {
        return nism;
    }

    public void setNism(String nism) {
        this.nism = nism;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getTahunAjaran() {
        return tahunAjaran;
    }

    public void setTahunAjaran(String tahunAjaran) {
        this.tahunAjaran = tahunAjaran;
    }

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO profil_madrasah "
                + "(id_profil, nama_madrasah, nism, alamat, "
                + "telepon, email, logo, tahun_ajaran) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idProfil);
            ps.setString(2, namaMadrasah);
            ps.setString(3, nism);
            ps.setString(4, alamat);
            ps.setString(5, telepon);
            ps.setString(6, email);
            ps.setString(7, logo);
            ps.setString(8, tahunAjaran);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah profil madrasah: " + e.getMessage());
            return false;
        }
    }

    // Method ubah data
    public boolean ubah() {
        String sql = "UPDATE profil_madrasah SET "
                + "nama_madrasah = ?, nism = ?, alamat = ?, "
                + "telepon = ?, email = ?, logo = ?, tahun_ajaran = ? "
                + "WHERE id_profil = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaMadrasah);
            ps.setString(2, nism);
            ps.setString(3, alamat);
            ps.setString(4, telepon);
            ps.setString(5, email);
            ps.setString(6, logo);
            ps.setString(7, tahunAjaran);
            ps.setString(8, idProfil);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah profil madrasah: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM profil_madrasah "
                + "WHERE id_profil = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idProfil);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus profil madrasah: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelProfilMadrasah> tampilSemua() {
        List<modelProfilMadrasah> daftar = new ArrayList<>();

        String sql = "SELECT * FROM profil_madrasah "
                + "ORDER BY nama_madrasah ASC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelProfilMadrasah profil = new modelProfilMadrasah(
                    rs.getString("id_profil"),
                    rs.getString("nama_madrasah"),
                    rs.getString("nism"),
                    rs.getString("alamat"),
                    rs.getString("telepon"),
                    rs.getString("email"),
                    rs.getString("logo"),
                    rs.getString("tahun_ajaran")
                );

                daftar.add(profil);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan profil madrasah: " + e.getMessage());
        }

        return daftar;
    }
}
