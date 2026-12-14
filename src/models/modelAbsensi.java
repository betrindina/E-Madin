package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelAbsensi {
      private String idAbsensi,idSantri,idJadwal,kategori,status,metode,keterangan;
      private Date tanggal;
      private Timestamp waktuCatat;
      // Constructor kosong
      private Integer idPengaturan;
    public modelAbsensi() {
    }

    // Constructor dengan parameter
    public modelAbsensi(String idAbsensi, String idSantri,
            String idJadwal, Integer idPengaturan, Date tanggal,
            Timestamp waktuCatat, String kategori, String status,
            String metode, String keterangan) {

        this.idAbsensi = idAbsensi;
        this.idSantri = idSantri;
        this.idJadwal = idJadwal;
        this.idPengaturan = idPengaturan;
        this.tanggal = tanggal;
        this.waktuCatat = waktuCatat;
        this.kategori = kategori;
        this.status = status;
        this.metode = metode;
        this.keterangan = keterangan;
    }

    // Getter dan Setter
    public String getIdAbsensi() {
        return idAbsensi;
    }

    public void setIdAbsensi(String idAbsensi) {
        this.idAbsensi = UUID.randomUUID().toString();
    }

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = idSantri;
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

    public Timestamp getWaktuCatat() {
        return waktuCatat;
    }

    public void setWaktuCatat(Timestamp waktuCatat) {
        this.waktuCatat = waktuCatat;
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

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO absensi "
                + "(id_absensi, id_santri, id_jadwal, id_pengaturan, "
                + "tanggal, kategori, status, metode, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idAbsensi);
            st.setString(2, idSantri);
            st.setString(3, idJadwal);

            if (idPengaturan == null) {
                st.setNull(4, java.sql.Types.INTEGER);
            } else {
                st.setInt(4, idPengaturan);
            }

            st.setDate(5, tanggal);
            st.setString(6, kategori);
            st.setString(7, status);
            st.setString(8, metode);
            st.setString(9, keterangan);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Tambah absensi gagal: " + e.getMessage());
            return false;
        }
    }

    // Method ubah data
    public boolean ubah() {
        String sql = "UPDATE absensi SET "
                + "id_santri = ?, id_jadwal = ?, id_pengaturan = ?, "
                + "tanggal = ?, kategori = ?, status = ?, "
                + "metode = ?, keterangan = ? "
                + "WHERE id_absensi = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idSantri);
            st.setString(2, idJadwal);

            if (idPengaturan == null) {
                st.setNull(3, java.sql.Types.INTEGER);
            } else {
                st.setInt(3, idPengaturan);
            }

            st.setDate(4, tanggal);
            st.setString(5, kategori);
            st.setString(6, status);
            st.setString(7, metode);
            st.setString(8, keterangan);
            st.setString(9, idAbsensi);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Ubah absensi gagal: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM absensi WHERE id_absensi = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idAbsensi);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Hapus absensi gagal: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelAbsensi> tampilSemua() {
        List<modelAbsensi> daftar = new ArrayList<>();

        String sql = "SELECT * FROM absensi";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                modelAbsensi data = new modelAbsensi(
                    rs.getString("id_absensi"),
                    rs.getString("id_santri"),
                    rs.getString("id_jadwal"),
                    rs.getObject("id_pengaturan") == null
                        ? null : rs.getInt("id_pengaturan"),
                    rs.getDate("tanggal"),
                    rs.getTimestamp("waktu_catat"),
                    rs.getString("kategori"),
                    rs.getString("status"),
                    rs.getString("metode"),
                    rs.getString("keterangan")
                );

                daftar.add(data);
            }

            rs.close();
            st.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Tampil absensi gagal: " + e.getMessage());
        }

        return daftar;
    }
}
