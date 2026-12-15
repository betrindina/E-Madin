package models;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author HP 14s Ryzen
 */
public class modelIdCard {
     private String idKartu;
    private String idSantri;
    private String kodeQr;
    private Date tanggalTerbit;
    private boolean aktif;

    // Constructor kosong
    public modelIdCard() {
    }

    // Constructor dengan parameter
    public modelIdCard(String idKartu, String idSantri,
            String kodeQr, Date tanggalTerbit, boolean aktif) {
        this.idKartu = idKartu;
        this.idSantri = idSantri;
        this.kodeQr = kodeQr;
        this.tanggalTerbit = tanggalTerbit;
        this.aktif = aktif;
    }

    // Getter dan Setter
    public String getIdKartu() {
        return idKartu;
    }

    public void setIdKartu(String idKartu) {
        this.idKartu = UUID.randomUUID().toString();
    }

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = idSantri;
    }

    public String getKodeQr() {
        return kodeQr;
    }

    public void setKodeQr(String kodeQr) {
        this.kodeQr = kodeQr;
    }

    public Date getTanggalTerbit() {
        return tanggalTerbit;
    }

    public void setTanggalTerbit(Date tanggalTerbit) {
        this.tanggalTerbit = tanggalTerbit;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    // Method tambah data
    public boolean tambah() {
        String sql = "INSERT INTO id_card "
                + "(id_kartu, id_santri, kode_qr, tanggal_terbit, aktif) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idKartu);
            st.setString(2, idSantri);
            st.setString(3, kodeQr);
            st.setDate(4, tanggalTerbit);
            st.setBoolean(5, aktif);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Tambah ID Card gagal: " + e.getMessage());
            return false;
        }
    }

    // Method ubah data
    public boolean ubah() {
        String sql = "UPDATE id_card SET "
                + "id_santri = ?, kode_qr = ?, "
                + "tanggal_terbit = ?, aktif = ? "
                + "WHERE id_kartu = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idSantri);
            st.setString(2, kodeQr);
            st.setDate(3, tanggalTerbit);
            st.setBoolean(4, aktif);
            st.setString(5, idKartu);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Ubah ID Card gagal: " + e.getMessage());
            return false;
        }
    }

    // Method hapus data
    public boolean hapus() {
        String sql = "DELETE FROM id_card WHERE id_kartu = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);

            st.setString(1, idKartu);

            st.executeUpdate();
            st.close();
            conn.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Hapus ID Card gagal: " + e.getMessage());
            return false;
        }
    }

    // Method tampil semua data
    public List<modelIdCard> tampilSemua() {
        List<modelIdCard> daftar = new ArrayList<>();

        String sql = "SELECT * FROM id_card";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                modelIdCard data = new modelIdCard(
                    rs.getString("id_kartu"),
                    rs.getString("id_santri"),
                    rs.getString("kode_qr"),
                    rs.getDate("tanggal_terbit"),
                    rs.getBoolean("aktif")
                );

                daftar.add(data);
            }

            rs.close();
            st.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Tampil ID Card gagal: " + e.getMessage());
        }

        return daftar;
    }
}
