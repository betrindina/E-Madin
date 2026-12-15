package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelJadwalKelas {
     private String idJadwal,idKelas;
     // Constructor kosong
    public modelJadwalKelas() {
    }

    // Constructor dengan parameter
    public modelJadwalKelas(String idJadwal, String idKelas) {
        this.idJadwal = idJadwal;
        this.idKelas = idKelas;
    }

    // Getter dan Setter
    public String getIdJadwal() {
        return idJadwal;
    }

    public void setIdJadwal(String idJadwal) {
        this.idJadwal = idJadwal;
    }

    public String getIdKelas() {
        return idKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO jadwal_kelas (id_jadwal, id_kelas) VALUES (?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idJadwal);
            st.setString(2, idKelas);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Tambah jadwal kelas gagal: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM jadwal_kelas WHERE id_jadwal = ? AND id_kelas = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idJadwal);
            st.setString(2, idKelas);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Hapus jadwal kelas gagal: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelJadwalKelas> tampilSemua() {
        List<modelJadwalKelas> daftar = new ArrayList<>();

        String sql = "SELECT * FROM jadwal_kelas";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                modelJadwalKelas data = new modelJadwalKelas(
                    rs.getString("id_jadwal"),
                    rs.getString("id_kelas")
                );

                daftar.add(data);
            }

            rs.close();
            st.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Tampil jadwal kelas gagal: " + e.getMessage());
        }

        return daftar;
    }
}
