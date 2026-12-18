
package controller;

import models.modelKenaikanKelas;
import models.modelPeriodeAjaran;
import models.modelKelas;
import java.util.List;
import javax.swing.JOptionPane;

public class controllerKenaikanKelas {

    private modelKenaikanKelas model;
    private modelPeriodeAjaran modelPeriode;
    private modelKelas modelKelas;

    // Constructor
    public controllerKenaikanKelas() {
        this.model = new modelKenaikanKelas();
        this.modelPeriode = new modelPeriodeAjaran();
        this.modelKelas = new modelKelas();
    }

    // Memproses kenaikan kelas santri
    public boolean prosesKenaikan(
            String periodeAsal,
            String periodeTujuan,
            String kelasAsal,
            String kelasTujuan,
            List<String> daftarIdSantri,
            String idAkun) {

        // Memvalidasi pilihan periode dan kelas
        if (periodeAsal == null || periodeTujuan == null
                || kelasAsal == null || kelasTujuan == null
                || idAkun == null || daftarIdSantri == null
                || daftarIdSantri.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Data kenaikan kelas belum lengkap.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Memastikan periode asal dan tujuan berbeda
        if (periodeAsal.equals(periodeTujuan)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Periode tujuan harus berbeda dari periode asal.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Memastikan kelas asal dan tujuan berbeda
        if (kelasAsal.equals(kelasTujuan)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Kelas tujuan tidak boleh sama dengan kelas asal.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Mencari ID periode asal dan tujuan
        String idPeriodeAsal =
                modelPeriode.cariIdPeriode(periodeAsal);

        String idPeriodeTujuan =
                modelPeriode.cariIdPeriode(periodeTujuan);

        if (idPeriodeAsal == null || idPeriodeTujuan == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Periode ajaran tidak ditemukan.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Mencari ID kelas sesuai periode masing-masing
        String idKelasAsal =
                modelKelas.cariIdKelasBerdasarkanPeriode(
                        kelasAsal, idPeriodeAsal
                );

        String idKelasTujuan =
                modelKelas.cariIdKelasBerdasarkanPeriode(
                        kelasTujuan, idPeriodeTujuan
                );

        if (idKelasAsal == null || idKelasTujuan == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Kelas asal atau kelas tujuan tidak ditemukan.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Memanggil proses transaksi pada model
        boolean berhasil = model.prosesKenaikan(
                idPeriodeAsal,
                idPeriodeTujuan,
                idAkun,
                idKelasAsal,
                idKelasTujuan,
                daftarIdSantri
        );

        if (berhasil) {
            JOptionPane.showMessageDialog(
                    null,
                    "Kenaikan kelas berhasil diproses.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return true;

        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Kenaikan kelas gagal diproses. "
                    + "Periksa kembali data dan koneksi database.",
                    "Peringatan",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }
}
