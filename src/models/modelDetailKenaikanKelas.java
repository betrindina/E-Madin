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
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
public class modelDetailKenaikanKelas {
      private String idDetail;
    private String idKenaikan;
    private String idSantri;
    private String idKelasAsal;
    private String idKelasTujuan;
    private String hasil;
    private String keterangan;
     // Constructor
    public modelDetailKenaikanKelas() {
    }

    // Constructor dengan parameter
    public modelDetailKenaikanKelas(String idDetail, String idKenaikan,
            String idSantri, String idKelasAsal, String idKelasTujuan,
            String hasil, String keterangan) {
        this.idDetail = idDetail;
        this.idKenaikan = idKenaikan;
        this.idSantri = idSantri;
        this.idKelasAsal = idKelasAsal;
        this.idKelasTujuan = idKelasTujuan;
        this.hasil = hasil;
        this.keterangan = keterangan;
    }

    // Getter dan Setter
    public String getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(String idDetail) {
        this.idDetail = UUID.randomUUID().toString();
    }

    public String getIdKenaikan() {
        return idKenaikan;
    }

    public void setIdKenaikan(String idKenaikan) {
        this.idKenaikan = idKenaikan;
    }

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = idSantri;
    }

    public String getIdKelasAsal() {
        return idKelasAsal;
    }

    public void setIdKelasAsal(String idKelasAsal) {
        this.idKelasAsal = idKelasAsal;
    }

    public String getIdKelasTujuan() {
        return idKelasTujuan;
    }

    public void setIdKelasTujuan(String idKelasTujuan) {
        this.idKelasTujuan = idKelasTujuan;
    }

    public String getHasil() {
        return hasil;
    }

    public void setHasil(String hasil) {
        this.hasil = hasil;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO detail_kenaikan_kelas "
                + "(id_detail, id_kenaikan, id_santri, id_kelas_asal, "
                + "id_kelas_tujuan, hasil, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idDetail);
            ps.setString(2, idKenaikan);
            ps.setString(3, idSantri);
            ps.setString(4, idKelasAsal);
            ps.setString(5, idKelasTujuan);
            ps.setString(6, hasil);
            ps.setString(7, keterangan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah detail kenaikan kelas: " + e.getMessage());
            return false;
        }
    }

    // Method ubah data
    public boolean ubah() {
        String sql = "UPDATE detail_kenaikan_kelas SET "
                + "id_kelas_tujuan = ?, hasil = ?, keterangan = ? "
                + "WHERE id_detail = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idKelasTujuan);
            ps.setString(2, hasil);
            ps.setString(3, keterangan);
            ps.setString(4, idDetail);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah detail kenaikan kelas: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM detail_kenaikan_kelas "
                + "WHERE id_detail = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idDetail);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus detail kenaikan kelas: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelDetailKenaikanKelas> tampilSemua() {
        List<modelDetailKenaikanKelas> daftar = new ArrayList<>();

        String sql = "SELECT * FROM detail_kenaikan_kelas "
                + "ORDER BY id_detail ASC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelDetailKenaikanKelas detail =
                        new modelDetailKenaikanKelas(
                    rs.getString("id_detail"),
                    rs.getString("id_kenaikan"),
                    rs.getString("id_santri"),
                    rs.getString("id_kelas_asal"),
                    rs.getString("id_kelas_tujuan"),
                    rs.getString("hasil"),
                    rs.getString("keterangan")
                );

                daftar.add(detail);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan detail kenaikan kelas: " + e.getMessage());
        }

        return daftar;
    }
}
