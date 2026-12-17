package controller;

import models.modelSantri;
import models.modelKelas;
import view.PanelDataSantri;
import java.util.List;
import javax.swing.JOptionPane;
import popUp.PopUpTambahSantri;
import java.io.IOException;
import util.PengelolaFoto;
import popUp.PopUpEditSantri;
import popUp.popHapus;

/**
 *
 * @author HP 14s Ryzen
 */
public class controllerSantri {

    private PanelDataSantri view;
    private modelSantri model;
    private modelKelas modelKelas;

    public controllerSantri(PanelDataSantri view) {
        this.view = view;
        this.model = new modelSantri();
        this.modelKelas = new modelKelas();
    }

    // Mengambil data santri dari model
    public void tampilDataSantri() {

        List<modelSantri> daftar = model.tampilSemua();

        // Mengirim data ke View untuk ditampilkan
        view.tampilkanDataSantri(daftar);
    }
    // Menangani aksi pada tabel santri

    public void aksiSantri(int baris, String aksi) {

        String idSantri = view.getIdSantri(baris);

        switch (aksi) {

           case "hapus":

    // Mengambil data santri berdasarkan ID
    modelSantri dataHapus = model.cariBerdasarkanId(idSantri);

    if (dataHapus == null) {
        JOptionPane.showMessageDialog(
                view,
                "Data santri tidak ditemukan."
        );
        return;
    }

    // Membuka popup konfirmasi hapus
    popHapus popupHapus = new popHapus(
            (java.awt.Frame) javax.swing.SwingUtilities
                    .getWindowAncestor(view),
            true,
            "santri"
    );
    
popupHapus.setNamaSantri(dataHapus.getNama());
    popupHapus.setVisible(true);

    // Menjalankan penghapusan jika dikonfirmasi
    if (popupHapus.isDikonfirmasi()) {

        if (dataHapus.hapus()) {

            // Menghapus file foto santri
            util.PengelolaFoto.hapusFoto(dataHapus.getFoto());

            JOptionPane.showMessageDialog(
                    view,
                    "Data santri berhasil dihapus."
            );

            // Memperbarui tabel
            tampilDataSantri();

        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Data santri gagal dihapus."
            );
        }
    }
    break;

            case "ubah":

                // Mengambil data santri berdasarkan ID
                modelSantri data = model.cariBerdasarkanId(idSantri);

                if (data == null) {
                    JOptionPane.showMessageDialog(
                            view,
                            "Data santri tidak ditemukan."
                    );
                    return;
                }

                // Membuka popup edit santri
                PopUpEditSantri popup = new PopUpEditSantri(
                        (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(view),
                        true
                );

                // Mengisi form dengan data lama dan daftar kelas
                popup.isiDataSantri(data, modelKelas.tampilNamaKelas());

                popup.setLocationRelativeTo(view);
                popup.setVisible(true);

                // Menyimpan perubahan jika tombol simpan ditekan
                if (popup.isDisimpan()) {
                    ubahSantri(popup);
                }

                break;

           case "detail":

    // Mengambil data santri berdasarkan ID
    modelSantri dataDetail = model.cariBerdasarkanId(idSantri);

    if (dataDetail == null) {
        JOptionPane.showMessageDialog(
                view,
                "Data santri tidak ditemukan."
        );
        return;
    }

    // Membuka popup detail santri
    popUp.PopUpDetailSantri popupDetail =
            new popUp.PopUpDetailSantri(
                    (java.awt.Frame) javax.swing.SwingUtilities
                            .getWindowAncestor(view),
                    true
            );

    popupDetail.isiDetailSantri(dataDetail);
    popupDetail.setLocationRelativeTo(view);
    popupDetail.setVisible(true);

    break;
        }
    }
    // Validasi data wajib santri
private boolean validasiDataSantri(
        String nis, String nama, String kelas, String jenisKelamin) {

    if (nis.isEmpty()
            || nama.isEmpty()
            || kelas.isEmpty()
            || jenisKelamin.isEmpty()) {

        JOptionPane.showMessageDialog(
                view,
                "NIS, nama, kelas, dan jenis kelamin wajib diisi."
        );

        return false;
    }

    return true;


}
    // Mengubah data santri
    public void ubahSantri(PopUpEditSantri popup) {

        // Validasi data wajib
        if (!validasiDataSantri(
        popup.getNis(),
        popup.getNama(),
        popup.getKelas(),
        popup.getJenisKelamin())) {
    return;
}
        if (!validasiFormatSantri(
        popup.getNis(),
        popup.getNoHpWali())) {
    return;
}
// Memeriksa NIS duplikat saat edit
if (model.cekNIS(popup.getNis(), popup.getIdSantri())) {
    JOptionPane.showMessageDialog(
            view,
            "NIS sudah digunakan oleh santri lain."
    );
    return;
    }
        // Mencari ID kelas berdasarkan nama kelas
        String idKelas = modelKelas.cariIdKelas(popup.getKelas());

        if (idKelas == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Kelas tidak ditemukan."
            );
            return;
        }

        // Menggunakan ID lama agar identitas santri tidak berubah
        modelSantri santri = new modelSantri(
                popup.getIdSantri(),
                popup.getNis(),
                popup.getNama(),
                popup.getJenisKelamin(),
                idKelas,
                popup.getStatus()
        );

        // Mengisi biodata santri
        santri.setTempatLahir(popup.getTempatLahir());
        santri.setTanggalLahir(popup.getTanggalLahir());
        santri.setNamaAyah(popup.getNamaAyah());
        santri.setNamaIbu(popup.getNamaIbu());
        santri.setNamaWali(popup.getNamaWali());
        santri.setNoHpWali(popup.getNoHpWali());
        santri.setAlamat(popup.getAlamat());
        santri.setTanggalMasuk(popup.getTanggalMasuk());

        // Menggunakan foto lama jika tidak memilih foto baru
        String pathFoto = popup.getFotoLama();
        String pathFotoBaru = null;

        if (popup.getFileFotoDipilih() != null) {
            try {
                pathFotoBaru = PengelolaFoto.simpanFoto(
                        popup.getFileFotoDipilih(),
                        "foto_santri"
                );

                pathFoto = pathFotoBaru;

            } catch (IOException e) {
                JOptionPane.showMessageDialog(
                        view,
                        "Gagal menyimpan foto: " + e.getMessage()
                );
                return;
            }
        }

        santri.setFoto(pathFoto);

        santri.setFoto(pathFoto);

        // Menyimpan perubahan melalui model
        if (santri.ubah()) {

            // Menghapus foto lama jika foto baru berhasil disimpan
            if (popup.getFileFotoDipilih() != null
                    && popup.getFotoLama() != null
                    && !popup.getFotoLama().isEmpty()) {

                PengelolaFoto.hapusFoto(popup.getFotoLama());
            }

            JOptionPane.showMessageDialog(
                    view,
                    "Data santri berhasil diubah."
            );

            tampilDataSantri();

        } else {

            // Menghapus foto baru jika perubahan database gagal
            if (pathFotoBaru != null) {
                PengelolaFoto.hapusFoto(pathFotoBaru);
            }

            JOptionPane.showMessageDialog(
                    view,
                    "Data santri gagal diubah."
            );
        }
    }
    // Memvalidasi format NIS dan nomor HP
private boolean validasiFormatSantri(String nis, String noHp) {

    // NIS hanya boleh berisi angka
    if (!nis.matches("[0-9]+") || nis.length() > 15) {
        JOptionPane.showMessageDialog(
                view,
                "NIS harus berupa angka dan maksimal 15 karakter."
        );
        return false;
    }

    // Nomor HP boleh kosong, tetapi jika diisi harus berupa angka
    if (noHp != null && !noHp.trim().isEmpty()) {

        if (!noHp.matches("[0-9]+") || noHp.length() > 15) {
            JOptionPane.showMessageDialog(
                    view,
                    "Nomor HP harus berupa angka dan maksimal 15 digit."
            );
            return false;
        }
    }

    return true;
}

    // Mengambil daftar kelas untuk popup tambah santri
    public void tampilDaftarKelas(PopUpTambahSantri popup) {
        List<String> daftarKelas = modelKelas.tampilNamaKelas();

        popup.setDaftarKelas(daftarKelas);
    }

    // Menyimpan data santri baru
    public void simpanSantri(PopUpTambahSantri popup) {

        // Validasi data wajib
       if (!validasiDataSantri(
        popup.getNis(),
        popup.getNama(),
        popup.getKelas(),
        popup.getJenisKelamin())) {
    return;
}
       if (!validasiFormatSantri(
        popup.getNis(),
        popup.getNoHpWali())) {
    return;
}
      // Memeriksa NIS duplikat
if (model.cekNIS(popup.getNis(), null)) {
    JOptionPane.showMessageDialog(
            view,
            "NIS sudah digunakan oleh santri lain."
    );
    return;
}
        // Mencari ID kelas berdasarkan nama kelas
        String idKelas = modelKelas.cariIdKelas(popup.getKelas());

        if (idKelas == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Kelas tidak ditemukan atau memiliki data ganda."
            );
            return;
        }
        // Menyimpan foto jika pengguna memilih foto
        String pathFoto = null;

        if (popup.getFileFotoDipilih() != null) {
            try {
                pathFoto = PengelolaFoto.simpanFoto(
                        popup.getFileFotoDipilih(),
                        "foto_santri"
                );

            } catch (IOException e) {
                JOptionPane.showMessageDialog(
                        view,
                        "Gagal menyimpan foto: " + e.getMessage()
                );
                return;
            }
        }
        // Membuat objek model santri
        modelSantri santri = new modelSantri();

        // Membuat UUID untuk identitas santri dan biodata
        santri.setIdSantri(null);
        santri.setIdBiodata(null);

        // Mengisi identitas utama
        santri.setNis(popup.getNis());
        santri.setNama(popup.getNama());
        santri.setIdKelas(idKelas);
        santri.setJenisKelamin(popup.getJenisKelamin());
        santri.setStatus("AKTIF");

        // Mengisi biodata santri
        santri.setTempatLahir(popup.getTempatLahir());
        santri.setTanggalLahir(popup.getTanggalLahir());
        santri.setNamaAyah(popup.getNamaAyah());
        santri.setNamaIbu(popup.getNamaIbu());
        santri.setNamaWali(popup.getNamaWali());
        santri.setNoHpWali(popup.getNoHpWali());
        santri.setAlamat(popup.getAlamat());
        santri.setTanggalMasuk(popup.getTanggalMasuk());
        santri.setFoto(pathFoto);

        // Menyimpan data melalui model
        if (santri.tambah()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Data santri berhasil disimpan."
            );

            tampilDataSantri();

        } else {
            // Menghapus file foto jika penyimpanan database gagal
            if (pathFoto != null) {
                PengelolaFoto.hapusFoto(pathFoto);
            }
            JOptionPane.showMessageDialog(
                    view,
                    "Data santri gagal disimpan. Periksa kembali data dan koneksi database."
            );
        }
    }
}
