package controller;

import models.modelGuru;
import models.modelKelas;
import popUp.PopUpTambahGuru;
import view.PanelDataGuru;
import java.util.UUID;
import javax.swing.JOptionPane;
import popUp.popHapus;
import popUp.PopUpDetailGuru;
import popUp.PopUpEditGuru;

public class controllerGuru {

    private PanelDataGuru view;
    private modelGuru model;
    private modelKelas modelKelas;
   
    // Menampilkan detail guru berdasarkan ID.
public void detailGuru(String idGuru) {

    // Mencari data guru berdasarkan ID dari database.
    modelGuru data = null;

    for (modelGuru guru : model.tampilSemua()) {
        if (guru.getIdGuru().equals(idGuru)) {
            data = guru;
            break;
        }
    }

    // Memastikan data guru ditemukan.
    if (data != null) {

        // Membuka popup detail guru.
        PopUpDetailGuru popup = new PopUpDetailGuru(
                (java.awt.Frame) javax.swing.SwingUtilities
                        .getWindowAncestor(view),
                true
        );

        // Mengirim data guru ke popup.
        popup.isiDetailGuru(data);

        // Menampilkan popup di tengah panel.
        popup.setLocationRelativeTo(view);
        popup.setVisible(true);
    }
}
// Membuka form Edit Guru berdasarkan ID guru yang dipilih.
public void editGuru(String idGuru, java.awt.Component parent) {

    // Mencari data guru berdasarkan ID.
    modelGuru data = null;

    for (modelGuru guru : model.tampilSemua()) {
        if (guru.getIdGuru().equals(idGuru)) {
            data = guru;
            break;
        }
    }

    // Memastikan data guru ditemukan.
    if (data != null) {

        // Membuat popup Edit Guru.
        PopUpEditGuru popup = new PopUpEditGuru(
                (java.awt.Frame) javax.swing.SwingUtilities
                        .getWindowAncestor(parent),
                true
        );

        // Mengisi daftar kelas pada ComboBox.
        popup.setDaftarKelas(modelKelas.tampilNamaKelas());

        // Mengisi form dengan data guru yang dipilih.
        popup.isiDataGuru(data);

        popup.setLocationRelativeTo(parent);
        popup.setVisible(true);

        // Menyimpan perubahan jika tombol Simpan ditekan.
        if (popup.isDisimpan()) {
            ubahGuru(popup);
        }

    } else {
        JOptionPane.showMessageDialog(
                parent,
                "Data guru tidak ditemukan."
        );
    }
}
    // Membuat controller dan menghubungkannya dengan panel.
    public controllerGuru(PanelDataGuru view) {
        this.view = view;
        model = new modelGuru();
        modelKelas = new modelKelas();
    }

    // Menampilkan daftar kelas yang belum memiliki wali kelas.
    public void tampilDaftarKelas(PopUpTambahGuru popup) {
        popup.setDaftarKelas(modelKelas.tampilNamaKelas());
    }

    // Menampilkan seluruh data guru dari database.
    public void tampilDataGuru() {
        view.tampilkanDataGuru(model.tampilSemua());
    }

    // Menyimpan data guru ke database.
    public void simpanGuru(PopUpTambahGuru popup) {

        String nama = popup.getNama();
        String jenisKelamin = popup.getJenisKelamin();
        String telepon = popup.getTelepon();
        String alamat = popup.getAlamat();
        String waliKelas = popup.getWaliKelas();
        String status = popup.getStatus();

        // Membuat ID guru menggunakan UUID.
        String idGuru = UUID.randomUUID().toString();

        modelGuru data = new modelGuru(
                idGuru,
                nama,
                jenisKelamin,
                telepon,
                alamat,
                status
        );

        if (data.tambah()) {

            if (waliKelas != null
                    && !waliKelas.equals("Tidak menjadi wali kelas")) {

                String idKelas = modelKelas.cariIdKelas(waliKelas);

                if (idKelas != null) {
                    boolean berhasil = modelKelas.aturWaliKelas(
                            idKelas, idGuru
                    );

                    if (!berhasil) {
                        // Memperbarui tabel karena data guru sudah tersimpan.
                        tampilDataGuru();

                        JOptionPane.showMessageDialog(
                                popup,
                                "Data guru berhasil disimpan, tetapi "
                                + "penetapan wali kelas gagal."
                        );
                        return;
                    }
                }
            }

            // Memperbarui tabel setelah data berhasil disimpan.
            tampilDataGuru();

            JOptionPane.showMessageDialog(
                    popup,
                    "Data guru berhasil disimpan."
            );

        } else {
            JOptionPane.showMessageDialog(
                    popup,
                    "Data guru gagal disimpan.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
    
    // Mengubah data guru berdasarkan ID.
public void ubahGuru(PopUpEditGuru popup) {

    // Mengambil data dari form Edit Guru.
    String idGuru = popup.getIdGuru();
    String nama = popup.getNama();
    String jenisKelamin = popup.getJenisKelamin();
    String telepon = popup.getTelepon();
    String alamat = popup.getAlamat();
    String waliKelas = popup.getWaliKelas();
    String status = popup.getStatus();

    // Mencari kelas yang sebelumnya menjadi tanggung jawab guru.
    String idKelasLama = modelKelas.cariIdKelasBerdasarkanGuru(idGuru);

    // Menentukan ID kelas yang baru dipilih.
    String idKelasBaru = null;

    if (waliKelas != null) {
        idKelasBaru = modelKelas.cariIdKelas(waliKelas);

        if (idKelasBaru == null) {
            JOptionPane.showMessageDialog(
                    popup,
                    "Kelas yang dipilih tidak ditemukan.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
    }

    // Membuat objek guru menggunakan data terbaru.
    modelGuru data = new modelGuru(
            idGuru,
            nama,
            jenisKelamin,
            telepon,
            alamat,
            status
    );

    // Melepaskan penugasan wali kelas sebelumnya.
    if (!modelKelas.lepasWaliKelas(idGuru)) {
        JOptionPane.showMessageDialog(
                popup,
                "Penugasan wali kelas sebelumnya gagal diperbarui."
        );
        return;
    }

    // Mengatur penugasan wali kelas yang baru jika dipilih.
    if (idKelasBaru != null) {

        boolean berhasil = modelKelas.aturWaliKelas(
                idKelasBaru, idGuru
        );

        if (!berhasil) {

            // Mengembalikan penugasan kelas sebelumnya.
            if (idKelasLama != null) {
                modelKelas.aturWaliKelas(idKelasLama, idGuru);
            }

            JOptionPane.showMessageDialog(
                    popup,
                    "Kelas tersebut sudah memiliki wali kelas.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
    }

    // Menyimpan perubahan data guru.
    if (data.ubah()) {

        JOptionPane.showMessageDialog(
                popup,
                "Data guru berhasil diperbarui."
        );

        // Memperbarui tabel setelah data berhasil diubah.
        tampilDataGuru();

    } else {

        // Mengembalikan penugasan kelas jika perubahan guru gagal.
        if (idKelasBaru != null) {
            modelKelas.lepasWaliKelas(idGuru);
        }

        if (idKelasLama != null) {
            modelKelas.aturWaliKelas(idKelasLama, idGuru);
        }

        JOptionPane.showMessageDialog(
                popup,
                "Data guru gagal diperbarui.",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
        );
    }
}

 // Menghapus data guru berdasarkan ID.
public void hapusGuru(String idGuru, String namaGuru) {

   // Membuka popup konfirmasi hapus dengan nama guru.
popHapus popup = new popHapus(
        (java.awt.Frame) javax.swing.SwingUtilities
                .getWindowAncestor(view),
        true,
        namaGuru
);

    popup.setNamaData("guru", namaGuru);
    
    popup.setLocationRelativeTo(view);
    popup.setVisible(true);

    // Menghapus data jika pengguna menyetujui.
    if (popup.isKonfirmasi()) {

        modelGuru data = new modelGuru(
                idGuru, null, null, null, null, null
        );

        if (data.hapus()) {
            tampilDataGuru();
        }
    }
}
}