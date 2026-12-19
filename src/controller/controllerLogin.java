package controller;

import javax.swing.JOptionPane;
import models.modelAkun;
import models.modelHakAkses;
import view.FrameLogin;
import view.FrameMain;

public class controllerLogin {

    private FrameLogin view;

    public controllerLogin(FrameLogin view) {
        this.view = view;
    }

    // Memproses login pengguna
    public void prosesLogin() {
        String username = view.getUsername();
        char[] password = view.getPassword();

        // Memeriksa input kosong
        if (username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(
                    view,
                    "Username dan password harus diisi!"
            );
            return;
        }

        // Mencari akun berdasarkan username
        modelAkun akun = new modelAkun()
                .cariBerdasarkanUsername(username);

        if (akun == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Username tidak ditemukan!"
            );
            return;
        }

        // Memeriksa status akun
        if (!"AKTIF".equalsIgnoreCase(akun.getStatus())) {
            JOptionPane.showMessageDialog(
                    view,
                    "Akun tidak aktif. Silakan hubungi admin!"
            );
            return;
        }

        // Memverifikasi password
        if (!akun.verifikasiPassword(password)) {
            JOptionPane.showMessageDialog(
                    view,
                    "Password yang dimasukkan salah!"
            );
            return;
        }

        // Mengambil nama peran berdasarkan ID hak akses
        modelHakAkses hakAkses = new modelHakAkses(
                0, "", ""
        ).cariBerdasarkanId(akun.getIdHakAkses());

        if (hakAkses == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Hak akses akun tidak ditemukan!"
            );
            return;
        }

        // Membuka halaman utama sesuai hak akses
        FrameMain frame = new FrameMain(
                akun,
                hakAkses.getNamaPeran()
        );

        frame.setVisible(true);
        view.dispose();
    }
}