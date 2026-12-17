/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
public class modelGuru {
        // Atribut untuk menyimpan data guru
    private String idGuru, nama, jenisKelamin, telepon, alamat, status;
     private String namaKelas;
     
    public modelGuru() {
    }

    public modelGuru(String idGuru, String nama, String jenisKelamin,
        String telepon, String alamat, String status) {
    this.idGuru = idGuru;
    this.nama = nama;
    this.jenisKelamin = jenisKelamin;
    this.telepon = telepon;
    this.alamat = alamat;
    this.status = status;
}
    // Constructor untuk menampilkan data guru beserta wali kelas.
public modelGuru(String idGuru, String nama, String jenisKelamin,
        String telepon, String alamat, String status, String namaKelas) {

    this.idGuru = idGuru;
    this.nama = nama;
    this.jenisKelamin = jenisKelamin;
    this.telepon = telepon;
    this.alamat = alamat;
    this.status = status;
    this.namaKelas = namaKelas;
}
// Mengambil nama kelas yang menjadi tanggung jawab guru.
public String getNamaKelas() {
    return namaKelas;
}
        public String getIdGuru() {
        return idGuru;
    }

    public void setIdGuru(String idGuru) {
        this.idGuru = UUID.randomUUID().toString();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getJenisKelamin() {
    return jenisKelamin;
}

public void setJenisKelamin(String jenisKelamin) {
    this.jenisKelamin = jenisKelamin;
}

public String getAlamat() {
    return alamat;
}

public void setAlamat(String alamat) {
    this.alamat = alamat;
}
        public boolean tambah() {
       String sql = "INSERT INTO guru "
        + "(id_guru, nama, jenis_kelamin, telepon, alamat, status) "
        + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

           ps.setString(1, idGuru);
ps.setString(2, nama);
ps.setString(3, jenisKelamin);
ps.setString(4, telepon);
ps.setString(5, alamat);
ps.setString(6, status);;
       
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Tambah data guru gagal: " + e.getMessage());
            return false;
        }
    }
            public boolean ubah() {
       String sql = "UPDATE guru SET nama=?, jenis_kelamin=?, "
        + "telepon=?, alamat=?, status=? WHERE id_guru=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nama);
ps.setString(2, jenisKelamin);
ps.setString(3, telepon);
ps.setString(4, alamat);
ps.setString(5, status);
ps.setString(6, idGuru);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Ubah data guru gagal: " + e.getMessage());
            return false;
        }
    }
        public boolean hapus() {
        String sql = "DELETE FROM guru WHERE id_guru=?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idGuru);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Hapus data guru gagal: " + e.getMessage());
            return false;
        }
    }
      // Menampilkan seluruh data guru beserta nama wali kelas.
public List<modelGuru> tampilSemua() {
    List<modelGuru> daftar = new ArrayList<>();

    String sql = "SELECT g.*, k.nama_kelas AS nama_kelas_wali "
            + "FROM guru g "
            + "LEFT JOIN kelas k ON g.id_guru = k.id_guru "
            + "ORDER BY g.nama ASC";

    try {
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return daftar;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // Membuat objek guru dari hasil query.
                modelGuru guru = new modelGuru(
                        rs.getString("id_guru"),
                        rs.getString("nama"),
                        rs.getString("jenis_kelamin"),
                        rs.getString("telepon"),
                        rs.getString("alamat"),
                        rs.getString("status"),
                        rs.getString("nama_kelas_wali")
                );

                daftar.add(guru);
            }

        } finally {
            conn.close();
        }

    } catch (SQLException e) {
        System.out.println("Gagal menampilkan guru: " + e.getMessage());
    }

    return daftar;
}

}

