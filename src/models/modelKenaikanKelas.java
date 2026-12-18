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
    // Memproses kenaikan kelas seluruh santri dalam satu transaksi
public boolean prosesKenaikan(
        String idPeriodeAsal,
        String idPeriodeTujuan,
        String idAkun,
        String idKelasAsal,
        String idKelasTujuan,
        List<String> daftarIdSantri) {

    if (idPeriodeAsal == null || idPeriodeTujuan == null
            || idAkun == null || idKelasAsal == null
            || idKelasTujuan == null || daftarIdSantri == null
            || daftarIdSantri.isEmpty()) {
        return false;
    }

    String idKenaikanBaru = UUID.randomUUID().toString();

    String sqlPeriode = "SELECT COUNT(*) FROM periode_ajaran "
            + "WHERE id_periode IN (?, ?)";

    String sqlKelas = "SELECT COUNT(*) FROM kelas "
            + "WHERE id_kelas = ? AND id_periode = ? "
            + "AND status = 'AKTIF'";

    String sqlAkun = "SELECT COUNT(*) FROM akun "
            + "WHERE id_akun = ? AND status = 'AKTIF'";

    String sqlValidasiSantri = "SELECT COUNT(*) FROM anggota_kelas "
            + "WHERE id_santri = ? AND id_kelas = ? "
            + "AND id_periode = ? AND status = 'AKTIF'";

    String sqlKenaikan = "INSERT INTO kenaikan_kelas "
            + "(id_kenaikan, id_periode_asal, id_periode_tujuan, "
            + "id_akun, status, keterangan) "
            + "VALUES (?, ?, ?, ?, 'BERHASIL', ?)";

    String sqlDetail = "INSERT INTO detail_kenaikan_kelas "
            + "(id_detail, id_kenaikan, id_santri, "
            + "id_kelas_asal, id_kelas_tujuan, hasil) "
            + "VALUES (?, ?, ?, ?, ?, 'NAIK')";

    String sqlAnggotaLama = "UPDATE anggota_kelas "
            + "SET status = 'PINDAH', tanggal_selesai = CURRENT_DATE() "
            + "WHERE id_santri = ? AND id_kelas = ? "
            + "AND id_periode = ? AND status = 'AKTIF'";

    String sqlAnggotaBaru = "INSERT INTO anggota_kelas "
            + "(id_anggota, id_santri, id_kelas, id_periode, "
            + "tanggal_mulai, tanggal_selesai, status) "
            + "VALUES (?, ?, ?, ?, CURRENT_DATE(), NULL, 'AKTIF')";

    String sqlUbahSantri = "UPDATE santri SET id_kelas = ? "
            + "WHERE id_santri = ?";

    Connection conn = null;

    try {
        conn = koneksi.getConnection();
        conn.setAutoCommit(false);

        // Memastikan periode asal dan tujuan tersedia
        try (PreparedStatement ps = conn.prepareStatement(sqlPeriode)) {
            ps.setString(1, idPeriodeAsal);
            ps.setString(2, idPeriodeTujuan);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || rs.getInt(1) != 2) {
                    throw new SQLException("Periode tidak valid.");
                }
            }
        }

        // Memastikan kelas tujuan milik periode tujuan
        try (PreparedStatement ps = conn.prepareStatement(sqlKelas)) {
            ps.setString(1, idKelasAsal);
            ps.setString(2, idPeriodeAsal);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || rs.getInt(1) != 1) {
                    throw new SQLException("Kelas asal tidak valid.");
                }
            }

            ps.setString(1, idKelasTujuan);
            ps.setString(2, idPeriodeTujuan);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || rs.getInt(1) != 1) {
                    throw new SQLException("Kelas tujuan tidak valid.");
                }
            }
        }

        // Memastikan akun tersedia dan aktif
        try (PreparedStatement ps = conn.prepareStatement(sqlAkun)) {
            ps.setString(1, idAkun);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || rs.getInt(1) != 1) {
                    throw new SQLException("Akun tidak valid.");
                }
            }
        }

        // Memvalidasi seluruh santri sebelum perubahan data
        for (String idSantri : daftarIdSantri) {
            try (PreparedStatement ps = conn.prepareStatement(sqlValidasiSantri)) {
                ps.setString(1, idSantri);
                ps.setString(2, idKelasAsal);
                ps.setString(3, idPeriodeAsal);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next() || rs.getInt(1) != 1) {
                        throw new SQLException(
                                "Ada santri yang tidak terdaftar aktif di kelas asal."
                        );
                    }
                }
            }
        }

        // Menyimpan riwayat kenaikan kelas
        try (PreparedStatement ps = conn.prepareStatement(sqlKenaikan)) {
            ps.setString(1, idKenaikanBaru);
            ps.setString(2, idPeriodeAsal);
            ps.setString(3, idPeriodeTujuan);
            ps.setString(4, idAkun);
            ps.setString(5, "Kenaikan kelas periode "
                    + idPeriodeAsal + " ke " + idPeriodeTujuan);

            ps.executeUpdate();
        }

        // Memproses setiap santri yang dipilih
        for (String idSantri : daftarIdSantri) {

            // Menyimpan detail kenaikan
            try (PreparedStatement ps = conn.prepareStatement(sqlDetail)) {
                ps.setString(1, UUID.randomUUID().toString());
                ps.setString(2, idKenaikanBaru);
                ps.setString(3, idSantri);
                ps.setString(4, idKelasAsal);
                ps.setString(5, idKelasTujuan);
                ps.executeUpdate();
            }

            // Mengubah keanggotaan kelas lama
            try (PreparedStatement ps = conn.prepareStatement(sqlAnggotaLama)) {
                ps.setString(1, idSantri);
                ps.setString(2, idKelasAsal);
                ps.setString(3, idPeriodeAsal);

                if (ps.executeUpdate() != 1) {
                    throw new SQLException("Gagal mengubah keanggotaan lama.");
                }
            }

            // Menambahkan keanggotaan pada periode baru
            try (PreparedStatement ps = conn.prepareStatement(sqlAnggotaBaru)) {
                ps.setString(1, UUID.randomUUID().toString());
                ps.setString(2, idSantri);
                ps.setString(3, idKelasTujuan);
                ps.setString(4, idPeriodeTujuan);
                ps.executeUpdate();
            }

            // Memperbarui kelas utama pada data santri
            try (PreparedStatement ps = conn.prepareStatement(sqlUbahSantri)) {
                ps.setString(1, idKelasTujuan);
                ps.setString(2, idSantri);

                if (ps.executeUpdate() != 1) {
                    throw new SQLException("Gagal memperbarui kelas santri.");
                }
            }
        }

        conn.commit();
        return true;

    } catch (SQLException e) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.out.println("Gagal rollback: " + ex.getMessage());
            }
        }

        System.out.println("Gagal memproses kenaikan kelas: " + e.getMessage());
        return false;

    } finally {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                System.out.println("Gagal menutup koneksi: " + e.getMessage());
            }
        }
    }
}
}
