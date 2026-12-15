package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class modelKenaikanKelas {
     private String idKenaikan,idPeriodeAsal,idPeriodeTujuan,idAkun,status,keterangan;
    private Timestamp tanggalProses;

    // Constructor
    public modelKenaikanKelas() {
    }

    // Constructor dengan parameter
    public modelKenaikanKelas(String idKenaikan, String idPeriodeAsal,
            String idPeriodeTujuan, String idAkun,
            Timestamp tanggalProses, String status, String keterangan) {
        this.idKenaikan = idKenaikan;
        this.idPeriodeAsal = idPeriodeAsal;
        this.idPeriodeTujuan = idPeriodeTujuan;
        this.idAkun = idAkun;
        this.tanggalProses = tanggalProses;
        this.status = status;
        this.keterangan = keterangan;
    }

    // Getter dan Setter
    public String getIdKenaikan() {
        return idKenaikan;
    }

    public void setIdKenaikan(String idKenaikan) {
        this.idKenaikan = UUID.randomUUID().toString();
    }

    public String getIdPeriodeAsal() {
        return idPeriodeAsal;
    }

    public void setIdPeriodeAsal(String idPeriodeAsal) {
        this.idPeriodeAsal = idPeriodeAsal;
    }

    public String getIdPeriodeTujuan() {
        return idPeriodeTujuan;
    }

    public void setIdPeriodeTujuan(String idPeriodeTujuan) {
        this.idPeriodeTujuan = idPeriodeTujuan;
    }

    public String getIdAkun() {
        return idAkun;
    }

    public void setIdAkun(String idAkun) {
        this.idAkun = idAkun;
    }

    public Timestamp getTanggalProses() {
        return tanggalProses;
    }

    public void setTanggalProses(Timestamp tanggalProses) {
        this.tanggalProses = tanggalProses;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO kenaikan_kelas "
                + "(id_kenaikan, id_periode_asal, id_periode_tujuan, "
                + "id_akun, status, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idKenaikan);
            ps.setString(2, idPeriodeAsal);
            ps.setString(3, idPeriodeTujuan);
            ps.setString(4, idAkun);
            ps.setString(5, status);
            ps.setString(6, keterangan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah kenaikan kelas: " + e.getMessage());
            return false;
        }
    }

    // Method ubah data
    public boolean ubah() {
        String sql = "UPDATE kenaikan_kelas SET "
                + "id_periode_asal = ?, id_periode_tujuan = ?, "
                + "status = ?, keterangan = ? "
                + "WHERE id_kenaikan = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPeriodeAsal);
            ps.setString(2, idPeriodeTujuan);
            ps.setString(3, status);
            ps.setString(4, keterangan);
            ps.setString(5, idKenaikan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah kenaikan kelas: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM kenaikan_kelas "
                + "WHERE id_kenaikan = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idKenaikan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus kenaikan kelas: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelKenaikanKelas> tampilSemua() {
        List<modelKenaikanKelas> daftar = new ArrayList<>();

        String sql = "SELECT * FROM kenaikan_kelas "
                + "ORDER BY tanggal_proses DESC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelKenaikanKelas kenaikan = new modelKenaikanKelas(
                    rs.getString("id_kenaikan"),
                    rs.getString("id_periode_asal"),
                    rs.getString("id_periode_tujuan"),
                    rs.getString("id_akun"),
                    rs.getTimestamp("tanggal_proses"),
                    rs.getString("status"),
                    rs.getString("keterangan")
                );

                daftar.add(kenaikan);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan kenaikan kelas: " + e.getMessage());
        }

        return daftar;
    }
}
