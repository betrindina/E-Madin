
package controller;

import models.modelAkun;
import models.modelHakAkses;
import view.PanelManajemenPengguna;
import popUp.PopUpTambahPengguna;

import java.awt.Frame;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.UUID;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import popUp.PopUpEditPengguna;
import popUp.PopUpDetailPengguna;
import popUp.popHapus;


public class controllerPengguna {

    private PanelManajemenPengguna view;
    private modelAkun model;
    private modelHakAkses modelHakAkses;
// Menyimpan data akun dan daftar nama hak akses
private List<modelAkun> daftarAkun;
private java.util.Map<Integer, String> daftarPeran;

    // Constructor
    public controllerPengguna(PanelManajemenPengguna view) {
        this.view = view;
        this.model = new modelAkun();
        this.modelHakAkses = new modelHakAkses();
    }

    // Membuka popup tambah pengguna
    public void tambahPengguna() {
        Frame parent = (Frame) SwingUtilities.getWindowAncestor(view);

        PopUpTambahPengguna popup =
                new PopUpTambahPengguna(parent, true);

        // Mengambil daftar hak akses dari Model
        List<modelHakAkses> daftarHakAkses =
                modelHakAkses.tampilSemua();

        popup.setDaftarHakAkses(daftarHakAkses);
        popup.setLocationRelativeTo(view);
        popup.setVisible(true);

        // Memeriksa apakah tombol Simpan ditekan
        if (!popup.isDisimpan()) {
            return;
        }

        String nama = popup.getNama();
        String username = popup.getUsername();
        char[] password = popup.getPassword();
        char[] konfirmasi = popup.getKonfirmasiPassword();
        String status = popup.getStatus();
        modelHakAkses hakAkses = popup.getHakAksesTerpilih();

        try {
            // Validasi input
            if (nama.isEmpty() || username.isEmpty()
                    || password.length == 0
                    || konfirmasi.length == 0) {

                JOptionPane.showMessageDialog(
                        view,
                        "Semua data wajib diisi!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Memastikan hak akses sudah dipilih
            if (hakAkses == null) {
                JOptionPane.showMessageDialog(
                        view,
                        "Silakan pilih hak akses!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Memeriksa kesesuaian password
            if (!Arrays.equals(password, konfirmasi)) {
                JOptionPane.showMessageDialog(
                        view,
                        "Konfirmasi password tidak sesuai!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Memeriksa username yang sudah digunakan
            // Memeriksa username yang sudah digunakan
List<modelAkun> daftarDataAkun = model.tampilSemua();

for (modelAkun data : daftarDataAkun) {
    if (data.getUsername().equalsIgnoreCase(username)) {
        JOptionPane.showMessageDialog(
                view,
                "Username sudah digunakan!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }
}

            // Membuat objek akun
            modelAkun akun = new modelAkun();

            akun.setIdAkun(UUID.randomUUID().toString());
            akun.setNama(nama);
            akun.setUsername(username);
            akun.setPasswordHash(hashPassword(password));
            akun.setIdHakAkses(hakAkses.getIdHakAkses());
            akun.setStatus(status);

            // Menyimpan akun ke database
            if (akun.tambah()) {
                JOptionPane.showMessageDialog(
                        view,
                        "Data pengguna berhasil ditambahkan!"
                );

                // Memperbarui tabel pengguna
                tampilDataPengguna();

            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Data pengguna gagal ditambahkan!",
                        "Gagal",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } finally {
            // Menghapus password dari memori setelah digunakan
            Arrays.fill(password, '\0');
            Arrays.fill(konfirmasi, '\0');
        }
    }

    // Mengenkripsi password menggunakan PBKDF2
    private String hashPassword(char[] password) {
        try {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);

            KeySpec spec = new PBEKeySpec(
                    password,
                    salt,
                    120000,
                    256
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return Base64.getEncoder().encodeToString(salt)
                    + ":"
                    + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal mengenkripsi password: " + e.getMessage()
            );
        }
    }
    // Mengatur pilihan filter hak akses dan status akun
public void aturFilter() {

    // Mengambil daftar hak akses dari Model
    List<modelHakAkses> daftarHak = modelHakAkses.tampilSemua();

    // Mengirim data hak akses ke View
    view.tampilkanPilihanHakAkses(daftarHak);

    // Mengatur pilihan status akun
    view.tampilkanPilihanStatus();
}
// Mengambil seluruh data akun dan hak akses dari Model
public void tampilDataPengguna() {

    // Mengambil seluruh akun
    daftarAkun = model.tampilSemua();

    // Mengambil seluruh hak akses
    List<modelHakAkses> daftarHak = modelHakAkses.tampilSemua();

    // Memasangkan ID hak akses dengan nama peran
    daftarPeran = new java.util.HashMap<>();

    for (modelHakAkses hak : daftarHak) {
        daftarPeran.put(
                hak.getIdHakAkses(),
                hak.getNamaPeran()
        );
    }

    // Menampilkan data akun ke View
    cariAkun("", "Semua Hak Akses", "Semua Status");
}
// Mencari dan memfilter data akun
public void cariAkun(String kataKunci, String hakAkses, String status) {

    List<modelAkun> hasil = new java.util.ArrayList<>();

    kataKunci = kataKunci.trim().toLowerCase();

    for (modelAkun akun : daftarAkun) {

        String namaPeran = daftarPeran.get(
                akun.getIdHakAkses()
        );

        // Memeriksa pencarian nama atau username
        boolean cocokKataKunci
                = akun.getNama().toLowerCase().contains(kataKunci)
                || akun.getUsername().toLowerCase().contains(kataKunci);

        // Memeriksa filter hak akses
        boolean cocokHakAkses
                = hakAkses.equals("Semua Hak Akses")
                || (namaPeran != null && namaPeran.equals(hakAkses));

        // Memeriksa filter status
        boolean cocokStatus
                = status.equals("Semua Status")
                || akun.getStatus().equals(status);

        if (cocokKataKunci && cocokHakAkses && cocokStatus) {
            hasil.add(akun);
        }
    }

    // Menyiapkan data untuk ditampilkan ke tabel
    Object[][] data = new Object[hasil.size()][7];

    int no = 1;

    for (int i = 0; i < hasil.size(); i++) {
        modelAkun akun = hasil.get(i);

      data[i][0] = akun.getIdAkun();
data[i][1] = no++;
data[i][2] = akun.getNama();
data[i][3] = akun.getUsername();
data[i][4] = daftarPeran.get(akun.getIdHakAkses());
data[i][5] = akun.getStatus();
data[i][6] = null;
    }

    view.tampilkanDataPengguna(data);
}
// Menangani aksi edit, detail, dan hapus pengguna
public void aksiPengguna(int baris, String aksi) {

    // Mengambil ID akun berdasarkan baris tabel
    String idAkun = view.getIdAkun(baris);

    // Mencari data akun berdasarkan ID
    modelAkun akun = model.cariBerdasarkanId(idAkun);

    if (akun == null) {
        JOptionPane.showMessageDialog(
                view,
                "Data pengguna tidak ditemukan!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    Frame parent = (Frame) SwingUtilities.getWindowAncestor(view);

    switch (aksi) {

       case "ubah":

    // Mengambil daftar hak akses
    List<modelHakAkses> daftarHak = modelHakAkses.tampilSemua();

    // Membuka popup edit pengguna
    PopUpEditPengguna popupEdit =
            new PopUpEditPengguna(parent, true);

    popupEdit.isiDataPengguna(akun, daftarHak);
    popupEdit.setLocationRelativeTo(view);
    popupEdit.setVisible(true);

    // Memeriksa apakah tombol Simpan ditekan
    if (!popupEdit.isDisimpan()) {
        return;
    }

    // Mengambil data terbaru dari popup
    String nama = popupEdit.getNama();
    String username = popupEdit.getUsername();
    String status = popupEdit.getStatus();

    char[] password = popupEdit.getPassword();
    char[] konfirmasi = popupEdit.getKonfirmasiPassword();

    modelHakAkses hakAkses = popupEdit.getHakAksesTerpilih();

    try {

        // Validasi data wajib
        if (nama.isEmpty() || username.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "Nama dan username wajib diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (hakAkses == null || status == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Hak akses dan status wajib dipilih!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Memeriksa username yang sudah digunakan akun lain
        List<modelAkun> daftarDataAkun = model.tampilSemua();

        for (modelAkun data : daftarDataAkun) {
            if (!data.getIdAkun().equals(akun.getIdAkun())
                    && data.getUsername().equalsIgnoreCase(username)) {

                JOptionPane.showMessageDialog(
                        view,
                        "Username sudah digunakan!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
        }

        // Memeriksa password jika ingin diubah
        if (password.length > 0 || konfirmasi.length > 0) {

            if (!Arrays.equals(password, konfirmasi)) {
                JOptionPane.showMessageDialog(
                        view,
                        "Konfirmasi password tidak sesuai!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            akun.setPasswordHash(hashPassword(password));
        }

        // Memasukkan data baru ke objek akun
        akun.setNama(nama);
        akun.setUsername(username);
        akun.setIdHakAkses(hakAkses.getIdHakAkses());
        akun.setStatus(status);

        // Menyimpan perubahan ke database
        if (akun.ubah()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Data pengguna berhasil diperbarui!"
            );

            // Mengambil ulang data dari database
            tampilDataPengguna();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Data pengguna gagal diperbarui!",
                    "Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    } finally {

        // Membersihkan password dari memori
        Arrays.fill(password, '\0');
        Arrays.fill(konfirmasi, '\0');
    }

    break;
    
        case "detail":
            PopUpDetailPengguna popupDetail =
                    new PopUpDetailPengguna(parent, true);

            popupDetail.isiDetailPengguna(
                    akun,
                    daftarPeran.get(akun.getIdHakAkses())
            );

            popupDetail.setLocationRelativeTo(view);
            popupDetail.setVisible(true);
            break;

  case "hapus":

    // Membuka popup konfirmasi hapus pengguna
    popHapus popupHapus = new popHapus(
            parent,
            true,
            "pengguna"
    );

    // Menampilkan nama pengguna yang akan dihapus
    popupHapus.setNamaData(" pengguna ", akun.getNama());

    popupHapus.setLocationRelativeTo(view);
    popupHapus.setVisible(true);

    // Memeriksa konfirmasi penghapusan
    if (!popupHapus.isDikonfirmasi()) {
        return;
    }

    // Menghapus data pengguna melalui Model
    if (akun.hapus()) {

        JOptionPane.showMessageDialog(
                view,
                "Data pengguna berhasil dihapus!"
        );

        // Memperbarui tabel
        tampilDataPengguna();

    } else {

        JOptionPane.showMessageDialog(
                view,
                "Data pengguna gagal dihapus!",
                "Gagal",
                JOptionPane.ERROR_MESSAGE
        );
    }

    break;
    }
}

}
