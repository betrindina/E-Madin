
package models;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class modelAbsensi {

    private String idAbsensi;
    private String idSantri;
    private String nis;
    private String namaSantri;
    private String namaKelas;
    private String idJadwal;
    private Integer idPengaturan;
    private Date tanggal;
    private String kategori;
    private String status;
    private String metode;
    private String keterangan;

    public modelAbsensi() {
    }

    public modelAbsensi(
            String idAbsensi,
            String idSantri,
            String nis,
            String namaSantri,
            String namaKelas,
            String idJadwal,
            Integer idPengaturan,
            Date tanggal,
            String kategori,
            String status,
            String metode,
            String keterangan
    ) {
        this.idAbsensi = idAbsensi;
        this.idSantri = idSantri;
        this.nis = nis;
        this.namaSantri = namaSantri;
        this.namaKelas = namaKelas;
        this.idJadwal = idJadwal;
        this.idPengaturan = idPengaturan;
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.status = status;
        this.metode = metode;
        this.keterangan = keterangan;
    }

    // =========================
    // GETTER DAN SETTER
    // =========================

    public String getIdAbsensi() {
        return idAbsensi;
    }

    public void setIdAbsensi(String idAbsensi) {
        this.idAbsensi = idAbsensi;
    }

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = idSantri;
    }

    public String getNis() {
        return nis;
    }

    public void setNis(String nis) {
        this.nis = nis;
    }

    public String getNamaSantri() {
        return namaSantri;
    }

    public void setNamaSantri(String namaSantri) {
        this.namaSantri = namaSantri;
    }

    public String getNamaKelas() {
        return namaKelas;
    }

    public void setNamaKelas(String namaKelas) {
        this.namaKelas = namaKelas;
    }

    public String getIdJadwal() {
        return idJadwal;
    }

    public void setIdJadwal(String idJadwal) {
        this.idJadwal = idJadwal;
    }

    public Integer getIdPengaturan() {
        return idPengaturan;
    }

    public void setIdPengaturan(Integer idPengaturan) {
        this.idPengaturan = idPengaturan;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMetode() {
        return metode;
    }

    public void setMetode(String metode) {
        this.metode = metode;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // =========================
    // KETERANGAN OTOMATIS
    // =========================

    public String getKeteranganOtomatis() {

        if ("QR".equalsIgnoreCase(metode)) {
            return "Absen QR";
        }

        if ("MANUAL".equalsIgnoreCase(metode)) {
            return "Absen Manual";
        }

        return "";
    }

    // =========================
    // MENAMPILKAN DATA ABSENSI
    // =========================

    public List<modelAbsensi> tampilAbsensi(
            String kategori,
            Date tanggal,
            String metode
    ) {

        List<modelAbsensi> daftar = new ArrayList<>();

        String sql =
            "SELECT a.id_absensi, s.id_santri, s.nis, "
          + "s.nama AS nama_santri, k.nama_kelas, "
          + "a.id_jadwal, a.id_pengaturan, "
          + "a.tanggal, a.kategori, a.status, "
          + "a.metode, a.keterangan "
          + "FROM santri s "
          + "LEFT JOIN kelas k ON s.id_kelas = k.id_kelas "
          + "LEFT JOIN absensi a ON s.id_santri = a.id_santri "
          + "AND a.tanggal = ? "
          + "AND a.kategori = ? "
          + "AND (? IS NULL OR a.metode = ?) "
          + "WHERE s.status = 'AKTIF' "
          + "ORDER BY s.nama ASC";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setDate(1, tanggal);
            ps.setString(2, kategori);
            ps.setString(3, metode);
            ps.setString(4, metode);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelAbsensi data = new modelAbsensi();

                    data.setIdAbsensi(rs.getString("id_absensi"));
                    data.setIdSantri(rs.getString("id_santri"));
                    data.setNis(rs.getString("nis"));
                    data.setNamaSantri(rs.getString("nama_santri"));
                    data.setNamaKelas(rs.getString("nama_kelas"));
                    data.setIdJadwal(rs.getString("id_jadwal"));

                    int idPengaturan = rs.getInt("id_pengaturan");

                    data.setIdPengaturan(
                        rs.wasNull() ? null : idPengaturan
                    );

                    data.setTanggal(rs.getDate("tanggal"));
                    data.setKategori(rs.getString("kategori"));
                    data.setStatus(rs.getString("status"));
                    data.setMetode(rs.getString("metode"));
                    data.setKeterangan(rs.getString("keterangan"));

                    daftar.add(data);
                }
            }

        } catch (SQLException e) {
            System.err.println(
                "Gagal menampilkan absensi: " + e.getMessage()
            );
        }

        return daftar;
    }

    // =========================
    // MENAMBAHKAN ABSENSI
    // =========================

    public boolean tambahAbsensi() {

        String sql =
            "INSERT INTO absensi "
          + "(id_absensi, id_santri, id_jadwal, "
          + "id_pengaturan, tanggal, kategori, "
          + "status, metode, keterangan) "
          + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            if (idAbsensi == null || idAbsensi.isEmpty()) {
                idAbsensi = UUID.randomUUID().toString();
            }

            ps.setString(1, idAbsensi);
            ps.setString(2, idSantri);

            if (idJadwal == null) {
                ps.setNull(3, Types.VARCHAR);
            } else {
                ps.setString(3, idJadwal);
            }

            if (idPengaturan == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, idPengaturan);
            }

            ps.setDate(5, tanggal);
            ps.setString(6, kategori);
            ps.setString(7, status);
            ps.setString(8, metode);
            ps.setString(9, keterangan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println(
                "Gagal menambahkan absensi: " + e.getMessage()
            );
            return false;
        }
    }

    // =========================
    // MENGUBAH ABSENSI
    // =========================

    public boolean ubahAbsensi() {

        String sql =
            "UPDATE absensi SET "
          + "id_santri = ?, id_jadwal = ?, "
          + "id_pengaturan = ?, tanggal = ?, "
          + "kategori = ?, status = ?, "
          + "metode = ?, keterangan = ? "
          + "WHERE id_absensi = ?";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, idSantri);

            if (idJadwal == null) {
                ps.setNull(2, Types.VARCHAR);
            } else {
                ps.setString(2, idJadwal);
            }

            if (idPengaturan == null) {
                ps.setNull(3, Types.INTEGER);
            } else {
                ps.setInt(3, idPengaturan);
            }

            ps.setDate(4, tanggal);
            ps.setString(5, kategori);
            ps.setString(6, status);
            ps.setString(7, metode);
            ps.setString(8, keterangan);
            ps.setString(9, idAbsensi);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println(
                "Gagal mengubah absensi: " + e.getMessage()
            );
            return false;
        }
    }

    // =========================
    // MENCARI ABSENSI BERDASARKAN ID
    // =========================

    public modelAbsensi cariAbsensi(String id) {

        String sql =
            "SELECT a.*, s.nis, s.nama AS nama_santri, "
          + "k.nama_kelas "
          + "FROM absensi a "
          + "JOIN santri s ON a.id_santri = s.id_santri "
          + "LEFT JOIN kelas k ON s.id_kelas = k.id_kelas "
          + "WHERE a.id_absensi = ?";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    modelAbsensi data = new modelAbsensi();

                    data.setIdAbsensi(rs.getString("id_absensi"));
                    data.setIdSantri(rs.getString("id_santri"));
                    data.setNis(rs.getString("nis"));
                    data.setNamaSantri(rs.getString("nama_santri"));
                    data.setNamaKelas(rs.getString("nama_kelas"));
                    data.setIdJadwal(rs.getString("id_jadwal"));

                    int idPengaturan = rs.getInt("id_pengaturan");

                    data.setIdPengaturan(
                        rs.wasNull() ? null : idPengaturan
                    );

                    data.setTanggal(rs.getDate("tanggal"));
                    data.setKategori(rs.getString("kategori"));
                    data.setStatus(rs.getString("status"));
                    data.setMetode(rs.getString("metode"));
                    data.setKeterangan(rs.getString("keterangan"));

                    return data;
                }
            }

        } catch (SQLException e) {
            System.err.println(
                "Gagal mencari absensi: " + e.getMessage()
            );
        }

        return null;
    }

    // =========================
    // MENCARI SANTRI BERDASARKAN KODE QR
    // =========================

    public modelAbsensi cariSantriByKodeQR(String kodeQR) {

        if (kodeQR == null || kodeQR.trim().isEmpty()) {
            return null;
        }

        String sql =
            "SELECT s.id_santri, s.nis, s.nama, k.nama_kelas "
          + "FROM id_card i "
          + "JOIN santri s ON i.id_santri = s.id_santri "
          + "LEFT JOIN kelas k ON s.id_kelas = k.id_kelas "
          + "WHERE i.kode_qr = ? "
          + "AND s.status = 'AKTIF' "
          + "LIMIT 1";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, kodeQR.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    modelAbsensi data = new modelAbsensi();

                    data.setIdSantri(rs.getString("id_santri"));
                    data.setNis(rs.getString("nis"));
                    data.setNamaSantri(rs.getString("nama"));
                    data.setNamaKelas(rs.getString("nama_kelas"));

                    return data;
                }
            }

        } catch (SQLException e) {
            System.err.println(
                "Gagal mencari santri berdasarkan QR: " + e.getMessage()
            );
        }

        return null;
    }

    // =========================
    // MENAMPILKAN SANTRI AKTIF
    // =========================

    public List<modelAbsensi> tampilSantriAktif() {

        List<modelAbsensi> daftar = new ArrayList<>();

        String sql =
            "SELECT s.id_santri, s.nis, s.nama, "
          + "k.nama_kelas "
          + "FROM santri s "
          + "LEFT JOIN kelas k ON s.id_kelas = k.id_kelas "
          + "WHERE s.status = 'AKTIF' "
          + "ORDER BY s.nama ASC";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                modelAbsensi data = new modelAbsensi();

                data.setIdSantri(rs.getString("id_santri"));
                data.setNis(rs.getString("nis"));
                data.setNamaSantri(rs.getString("nama"));
                data.setNamaKelas(rs.getString("nama_kelas"));

                daftar.add(data);
            }

        } catch (SQLException e) {
            System.err.println(
                "Gagal menampilkan santri: " + e.getMessage()
            );
        }

        return daftar;
    }

    // =========================
    // MENCARI ID PENGATURAN
    // =========================

    public Integer cariIdPengaturan(String kategori) {

        String sql =
            "SELECT id_pengaturan "
          + "FROM pengaturan_jam "
          + "WHERE kategori = ?";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, kategori);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id_pengaturan");
                }
            }

        } catch (SQLException e) {
            System.err.println(
                "Gagal mencari pengaturan: " + e.getMessage()
            );
        }

        return null;
    }

    // =========================
    // MENCARI ID JADWAL KEGIATAN
    // =========================

    public String cariIdJadwalKegiatan(Date tanggal) {

        String sql =
            "SELECT id_jadwal "
          + "FROM jadwal_kegiatan "
          + "WHERE tanggal = ? "
          + "AND status = 'AKTIF' "
          + "ORDER BY jam_mulai ASC "
          + "LIMIT 1";

        try (
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setDate(1, tanggal);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("id_jadwal");
                }
            }

        } catch (SQLException e) {
            System.err.println(
                "Gagal mencari jadwal kegiatan: " + e.getMessage()
            );
        }

        return null;
    }
}
