
package controller;

import models.modelLaporan;
import models.modelLaporan.HasilLaporan;

import java.sql.Date;
import java.sql.SQLException;

public class controllerLaporan {

    private final modelLaporan model;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public controllerLaporan() {
        this.model = new modelLaporan();
    }

    // =========================================
    // LAPORAN HARIAN
    // =========================================

    public HasilLaporan tampilDetailAbsensi(
            Date tanggalMulai,
            Date tanggalSelesai,
            String aktivitas) throws SQLException {

        validasiTanggal(tanggalMulai, tanggalSelesai);

        return model.tampilDetailAbsensi(
                tanggalMulai,
                tanggalSelesai,
                normalisasiAktivitas(aktivitas)
        );
    }

    public HasilLaporan tampilRekapKehadiran(
            Date tanggalMulai,
            Date tanggalSelesai,
            String aktivitas) throws SQLException {

        validasiTanggal(tanggalMulai, tanggalSelesai);

        return model.tampilRekapKehadiran(
                tanggalMulai,
                tanggalSelesai,
                normalisasiAktivitas(aktivitas)
        );
    }

    public HasilLaporan tampilRekapPerKelas(
            Date tanggalMulai,
            Date tanggalSelesai,
            String aktivitas) throws SQLException {

        validasiTanggal(tanggalMulai, tanggalSelesai);

        return model.tampilRekapPerKelas(
                tanggalMulai,
                tanggalSelesai,
                normalisasiAktivitas(aktivitas)
        );
    }

    // =========================================
    // LAPORAN KEGIATAN
    // =========================================

    public HasilLaporan tampilDetailKegiatan(
            Date tanggalMulai,
            Date tanggalSelesai) throws SQLException {

        validasiTanggal(tanggalMulai, tanggalSelesai);

        return model.tampilDetailKegiatan(
                tanggalMulai,
                tanggalSelesai
        );
    }

    public HasilLaporan tampilRekapKehadiranKegiatan(
            Date tanggalMulai,
            Date tanggalSelesai) throws SQLException {

        validasiTanggal(tanggalMulai, tanggalSelesai);

        return model.tampilRekapKehadiranKegiatan(
                tanggalMulai,
                tanggalSelesai
        );
    }

    public HasilLaporan tampilRekapPerKelasKegiatan(
            Date tanggalMulai,
            Date tanggalSelesai) throws SQLException {

        validasiTanggal(tanggalMulai, tanggalSelesai);

        return model.tampilRekapPerKelasKegiatan(
                tanggalMulai,
                tanggalSelesai
        );
    }

    // =========================================
    // VALIDASI TANGGAL
    // =========================================

    private void validasiTanggal(
            Date tanggalMulai,
            Date tanggalSelesai) {

        if (tanggalMulai == null || tanggalSelesai == null) {
            throw new IllegalArgumentException(
                    "Tanggal mulai dan tanggal selesai wajib diisi."
            );
        }

        if (tanggalMulai.after(tanggalSelesai)) {
            throw new IllegalArgumentException(
                    "Tanggal mulai tidak boleh melewati tanggal selesai."
            );
        }
    }

    // =========================================
    // NORMALISASI AKTIVITAS
    // =========================================

    private String normalisasiAktivitas(String aktivitas) {

        if (aktivitas == null || aktivitas.trim().isEmpty()) {
            return "SEMUA";
        }

        String hasil = aktivitas.trim()
                .replaceAll("\\s+", " ")
                .toUpperCase();

        switch (hasil) {

            case "SEMUA":
            case "SEMUA AKTIVITAS":
                return "SEMUA";

            case "DINIYAH":
                return "DINIYAH";

            case "SAWIR":
                return "SAWIR";

            default:
                throw new IllegalArgumentException(
                        "Aktivitas tidak dikenal: " + aktivitas
                );
        }
    }
}
