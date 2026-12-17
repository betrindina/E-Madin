/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.util.UUID;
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
public class modelSantri {
  // Identitas utama santri
private String idSantri, nis, nama, jenisKelamin, idKelas, status;

// Biodata santri
private String idBiodata, tempatLahir, namaAyah, namaIbu, namaWali;
private String noHpWali, alamat, foto;
private String namaKelas;
// Tanggal santri
private java.sql.Date tanggalLahir, tanggalMasuk;
    public modelSantri() {
    }

    public modelSantri(String idSantri, String nis, String nama, String jenisKelamin, String idKelas, String status) {
        this.idSantri = idSantri;
        this.nis = nis;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.idKelas = idKelas;
        this.status = status;
    }
    public modelSantri(String idSantri, String nis, String nama,
        String jenisKelamin, String idKelas, String status,
        String idBiodata, String tempatLahir,
        java.sql.Date tanggalLahir, String namaAyah,
        String namaIbu, String namaWali, String noHpWali,
        String alamat, java.sql.Date tanggalMasuk, String foto) {

    this.idSantri = idSantri;
    this.nis = nis;
    this.nama = nama;
    this.jenisKelamin = jenisKelamin;
    this.idKelas = idKelas;
    this.status = status;
    this.idBiodata = idBiodata;
    this.tempatLahir = tempatLahir;
    this.tanggalLahir = tanggalLahir;
    this.namaAyah = namaAyah;
    this.namaIbu = namaIbu;
    this.namaWali = namaWali;
    this.noHpWali = noHpWali;
    this.alamat = alamat;
    this.tanggalMasuk = tanggalMasuk;
    this.foto = foto;
}

    public String getIdSantri() {
        return idSantri;
    }

    public void setIdSantri(String idSantri) {
        this.idSantri = UUID.randomUUID().toString();
    }
public String getNamaKelas() {
    return namaKelas;
}

public void setNamaKelas(String namaKelas) {
    this.namaKelas = namaKelas;
}
    public String getNis() {
        return nis;
    }

    public void setNis(String nis) {
        this.nis = nis;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getIdKelas() {
        return idKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getIdBiodata() {
    return idBiodata;
}

public void setIdBiodata(String idBiodata) {
    this.idBiodata = java.util.UUID.randomUUID().toString();
}

public String getTempatLahir() {
    return tempatLahir;
}

public void setTempatLahir(String tempatLahir) {
    this.tempatLahir = tempatLahir;
}

public java.sql.Date getTanggalLahir() {
    return tanggalLahir;
}

public void setTanggalLahir(java.sql.Date tanggalLahir) {
    this.tanggalLahir = tanggalLahir;
}

public String getNamaAyah() {
    return namaAyah;
}

public void setNamaAyah(String namaAyah) {
    this.namaAyah = namaAyah;
}

public String getNamaIbu() {
    return namaIbu;
}

public void setNamaIbu(String namaIbu) {
    this.namaIbu = namaIbu;
}

public String getNamaWali() {
    return namaWali;
}

public void setNamaWali(String namaWali) {
    this.namaWali = namaWali;
}

public String getNoHpWali() {
    return noHpWali;
}

public void setNoHpWali(String noHpWali) {
    this.noHpWali = noHpWali;
}

public String getAlamat() {
    return alamat;
}

public void setAlamat(String alamat) {
    this.alamat = alamat;
}

public java.sql.Date getTanggalMasuk() {
    return tanggalMasuk;
}

public void setTanggalMasuk(java.sql.Date tanggalMasuk) {
    this.tanggalMasuk = tanggalMasuk;
}

public String getFoto() {
    return foto;
}

public void setFoto(String foto) {
    this.foto = foto;
}
    public boolean tambah(){
        String sql = "INSERT INTO santri"
                + "(id_santri, nis, nama, jenis_kelamin, id_kelas, status) "
                + "VALUES(?,?,?,?,?,?)";
         String sqlBiodata = "INSERT INTO biodata_santri "
            + "(id_biodata, id_santri, tempat_lahir, tanggal_lahir, "
            + "nama_ayah, nama_ibu, nama_wali, no_hp_wali, "
            + "alamat, tanggal_masuk, foto) "
            + "VALUES(?,?,?,?,?,?,?,?,?,?,?)";
          Connection conn = null;
           try {
        conn = koneksi.getConnection();
        if (conn == null) {
            return false;
        }
        conn.setAutoCommit(false);
// Menyimpan identitas utama santri
       try (
  
         PreparedStatement ps = conn.prepareStatement(sql)){
        ps.setString(1, idSantri);
        ps.setString(2, nis);
        ps.setString(3, nama);
        ps.setString(4, jenisKelamin);
        ps.setString(5, idKelas);
        ps.setString(6, status);
        
         ps.executeUpdate();
        }
          // Menyimpan biodata santri
        try (PreparedStatement ps = conn.prepareStatement(sqlBiodata)) {
            ps.setString(1, idBiodata);
            ps.setString(2, idSantri);
            ps.setString(3, tempatLahir);
            ps.setDate(4, tanggalLahir);
            ps.setString(5, namaAyah);
            ps.setString(6, namaIbu);
            ps.setString(7, namaWali);
            ps.setString(8, noHpWali);
            ps.setString(9, alamat);
            ps.setDate(10, tanggalMasuk);
            ps.setString(11, foto);

            ps.executeUpdate();
        }

        conn.commit();
        return true;

    } catch (SQLException e) {

        try {
            if (conn != null) {
                conn.rollback();
            }
        } catch (SQLException ex) {
            System.out.println("Gagal rollback: " + ex.getMessage());
        }

        System.out.println("Gagal menambahkan santri: " + e.getMessage());
        return false;

    } finally {
               if (conn != null) {
        try {
            conn.setAutoCommit(true);
        } catch (SQLException e) {
            System.out.println("Gagal mengatur auto commit: " + e.getMessage());
        }
        try {
           conn.close();
        } catch (SQLException e) {
            System.out.println("Gagal menutup koneksi: " + e.getMessage());
        }
    }
    }
    }
    public boolean ubah() {
    String sql = "UPDATE santri SET nis=?, nama=?, "
            + "jenis_kelamin=?, id_kelas=?, status=? "
            + "WHERE id_santri=?";
String sqlBiodata = "UPDATE biodata_santri SET "
            + "tempat_lahir=?, tanggal_lahir=?, nama_ayah=?, "
            + "nama_ibu=?, nama_wali=?, no_hp_wali=?, "
            + "alamat=?, tanggal_masuk=?, foto=? "
            + "WHERE id_santri=?";
 Connection conn = null;
  try {
        conn = koneksi.getConnection();
         if (conn == null) {
            return false;
        }
        conn.setAutoCommit(false);
// Mengubah identitas utama
    try (
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nis);
        ps.setString(2, nama);
        ps.setString(3, jenisKelamin);
        ps.setString(4, idKelas);
        ps.setString(5, status);
        ps.setString(6, idSantri);

         if (ps.executeUpdate() == 0) {
                conn.rollback();
                return false;
            }

    }
     // Mengubah biodata
        try (PreparedStatement ps = conn.prepareStatement(sqlBiodata)) {
            ps.setString(1, tempatLahir);
            ps.setDate(2, tanggalLahir);
            ps.setString(3, namaAyah);
            ps.setString(4, namaIbu);
            ps.setString(5, namaWali);
            ps.setString(6, noHpWali);
            ps.setString(7, alamat);
            ps.setDate(8, tanggalMasuk);
            ps.setString(9, foto);
            ps.setString(10, idSantri);

            if (ps.executeUpdate() == 0) {
                conn.rollback();
                return false;
            }
        }
        
     conn.commit();
        return true;

    } catch (SQLException e) {

        try {
            if (conn != null) {
                conn.rollback();
            }
        } catch (SQLException ex) {
            System.out.println("Gagal rollback: " + ex.getMessage());
        }

        System.out.println("Gagal mengubah data santri: " + e.getMessage());
        return false;

    } finally {
        try {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Gagal menutup koneksi: " + e.getMessage());
        }
}}
    
    public boolean hapus() {
    String sql = "DELETE FROM santri WHERE id_santri=?";
    
     Connection conn = koneksi.getConnection();

    if (conn == null) {
        return false;
    }

    try (
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idSantri);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }finally {
        try {
            conn.close();
        } catch (SQLException e) {
            System.out.println("Gagal menutup koneksi: " + e.getMessage());
        }
    }
}
   
public List<modelSantri> tampilSemua() {

    List<modelSantri> daftar = new ArrayList<>();

    String sql = "SELECT s.*, k.nama_kelas, b.id_biodata, "
        + "b.tempat_lahir, b.tanggal_lahir, b.nama_ayah, "
        + "b.nama_ibu, b.nama_wali, b.no_hp_wali, "
        + "b.alamat, b.tanggal_masuk, b.foto "
        + "FROM santri s "
        + "LEFT JOIN kelas k ON s.id_kelas = k.id_kelas "
        + "LEFT JOIN biodata_santri b "
        + "ON s.id_santri = b.id_santri";
Connection conn = koneksi.getConnection();

if (conn == null) {
    return daftar;
}

try (PreparedStatement ps = conn.prepareStatement(sql);
     ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {

            modelSantri santri = new modelSantri(
                    rs.getString("id_santri"),
                    rs.getString("nis"),
                    rs.getString("nama"),
                    rs.getString("jenis_kelamin"),
                    rs.getString("id_kelas"),
                    rs.getString("status"),
                    rs.getString("id_biodata"),
                    rs.getString("tempat_lahir"),
                    rs.getDate("tanggal_lahir"),
                    rs.getString("nama_ayah"),
                    rs.getString("nama_ibu"),
                    rs.getString("nama_wali"),
                    rs.getString("no_hp_wali"),
                    rs.getString("alamat"),
                    rs.getDate("tanggal_masuk"),
                    rs.getString("foto")
                    
            );
santri.setNamaKelas(rs.getString("nama_kelas"));
            daftar.add(santri);
        }

    } catch (SQLException e) {
        System.out.println("Gagal menampilkan data santri: " + e.getMessage());

} finally {
    try {
        conn.close();
    } catch (SQLException e) {
        System.out.println("Gagal menutup koneksi: " + e.getMessage());
    }
}
return daftar;
}
// Mengambil data santri berdasarkan ID
public modelSantri cariBerdasarkanId(String idSantri) {

    modelSantri santri = null;

    String sql = "SELECT s.*, k.nama_kelas, b.id_biodata, "
            + "b.tempat_lahir, b.tanggal_lahir, b.nama_ayah, "
            + "b.nama_ibu, b.nama_wali, b.no_hp_wali, "
            + "b.alamat, b.tanggal_masuk, b.foto "
            + "FROM santri s "
            + "LEFT JOIN kelas k ON s.id_kelas = k.id_kelas "
            + "LEFT JOIN biodata_santri b "
            + "ON s.id_santri = b.id_santri "
            + "WHERE s.id_santri = ?";

    Connection conn = koneksi.getConnection();

    if (conn == null) {
        return null;
    }

    try (PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idSantri);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                santri = new modelSantri(
                        rs.getString("id_santri"),
                        rs.getString("nis"),
                        rs.getString("nama"),
                        rs.getString("jenis_kelamin"),
                        rs.getString("id_kelas"),
                        rs.getString("status"),
                        rs.getString("id_biodata"),
                        rs.getString("tempat_lahir"),
                        rs.getDate("tanggal_lahir"),
                        rs.getString("nama_ayah"),
                        rs.getString("nama_ibu"),
                        rs.getString("nama_wali"),
                        rs.getString("no_hp_wali"),
                        rs.getString("alamat"),
                        rs.getDate("tanggal_masuk"),
                        rs.getString("foto")
                );

                santri.setNamaKelas(rs.getString("nama_kelas"));
            }

        }

    } catch (SQLException e) {
        System.out.println("Gagal mencari data santri: " + e.getMessage());

    } finally {
        try {
            conn.close();
        } catch (SQLException e) {
            System.out.println("Gagal menutup koneksi: " + e.getMessage());
        }
    }

    return santri;
}
// Memeriksa apakah NIS sudah digunakan santri lain
public boolean cekNIS(String nis, String idSantri) {

    String sql = "SELECT COUNT(*) FROM santri "
            + "WHERE nis = ? AND id_santri != ?";

    Connection conn = koneksi.getConnection();

    if (conn == null) {
        return true;
    }

    try (PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nis);
        ps.setString(2, idSantri == null ? "" : idSantri);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }

    } catch (SQLException e) {
        System.out.println("Gagal memeriksa NIS: " + e.getMessage());
        return true;

    } finally {
        try {
            conn.close();
        } catch (SQLException e) {
            System.out.println("Gagal menutup koneksi: " + e.getMessage());
        }
    }

    return true;
}
}

