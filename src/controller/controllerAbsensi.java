
package controller;

import java.sql.Date;
import java.util.Collections;
import java.util.List;
import models.modelAbsensi;

public class controllerAbsensi {

    private final modelAbsensi model;

    public controllerAbsensi() {
        model = new modelAbsensi();
    }

    // =========================
    // MENAMPILKAN DATA ABSENSI
    // =========================

    public List<modelAbsensi> tampilAbsensi(
            String kategori,
            Date tanggal,
            String metode
    ) {

        if (kategori == null || tanggal == null) {
            return Collections.emptyList();
        }

        kategori = kategori.trim().toUpperCase();

        if (!kategori.equals("SAWIR")
                && !kategori.equals("DINIYAH")
                && !kategori.equals("KEGIATAN")) {
            return Collections.emptyList();
        }

        if (metode != null) {

            metode = metode.trim().toUpperCase();

            if (!metode.equals("MANUAL")
                    && !metode.equals("QR")) {
                return Collections.emptyList();
            }
        }

        return model.tampilAbsensi(kategori, tanggal, metode);
    }

    // =========================
    // FILTER ABSENSI
    // =========================

    public List<modelAbsensi> filterAbsensi(
            String kategori,
            Date tanggal
    ) {
        return tampilAbsensi(kategori, tanggal, null);
    }

    // =========================
    // MENGHITUNG STATUS ABSENSI
    // =========================

    public int hitungStatus(
            List<modelAbsensi> daftar,
            String status
    ) {

        int jumlah = 0;

        if (daftar == null || status == null) {
            return 0;
        }

        for (modelAbsensi data : daftar) {

            if (data.getStatus() != null
                    && data.getStatus().equalsIgnoreCase(status)) {
                jumlah++;
            }
        }

        return jumlah;
    }

    // =========================
    // MENAMBAHKAN ABSENSI MANUAL
    // =========================

    public boolean tambahAbsensi(modelAbsensi data) {

        if (data == null || !validasiData(data)) {
            return false;
        }

        data.setMetode("MANUAL");

        return data.tambahAbsensi();
    }

    // =========================
    // MENGUBAH ABSENSI MANUAL
    // =========================

    public boolean ubahAbsensi(modelAbsensi data) {

        if (data == null
                || data.getIdAbsensi() == null
                || data.getIdAbsensi().trim().isEmpty()
                || !validasiData(data)) {
            return false;
        }

        data.setMetode("MANUAL");

        return data.ubahAbsensi();
    }

    // =========================
    // MENCARI ABSENSI BERDASARKAN ID
    // =========================

    public modelAbsensi cariAbsensi(String id) {

        if (id == null || id.trim().isEmpty()) {
            return null;
        }

        return model.cariAbsensi(id);
    }

    // =========================
    // MENCARI ID PENGATURAN
    // =========================

    public Integer cariIdPengaturan(String kategori) {

        if (kategori == null) {
            return null;
        }

        kategori = kategori.trim().toUpperCase();

        if (!kategori.equals("SAWIR")
                && !kategori.equals("DINIYAH")) {
            return null;
        }

        return model.cariIdPengaturan(kategori);
    }

    // =========================
    // MENCARI ID JADWAL KEGIATAN
    // =========================

    public String cariIdJadwalKegiatan(Date tanggal) {

        if (tanggal == null) {
            return null;
        }

        return model.cariIdJadwalKegiatan(tanggal);
    }

    // =========================
    // PROSES ABSENSI QR
    // =========================

    public String tambahAbsensiQR(
            String kodeQR,
            String kategori,
            Date tanggal
    ) {

        // 1. Validasi input

        if (kodeQR == null || kodeQR.trim().isEmpty()) {
            return "QR_KOSONG";
        }

        if (kategori == null || tanggal == null) {
            return "DATA_TIDAK_LENGKAP";
        }

        kategori = kategori.trim().toUpperCase();

        if (!kategori.equals("SAWIR")
                && !kategori.equals("DINIYAH")
                && !kategori.equals("KEGIATAN")) {
            return "KATEGORI_TIDAK_VALID";
        }

        // 2. Cari santri berdasarkan kode QR

        modelAbsensi santri = model.cariSantriByKodeQR(kodeQR);

        if (santri == null) {
            return "QR_TIDAK_DITEMUKAN";
        }

        // 3. Periksa apakah santri sudah absen

        List<modelAbsensi> daftar =
                model.tampilAbsensi(kategori, tanggal, null);

        for (modelAbsensi data : daftar) {

            if (santri.getIdSantri().equals(data.getIdSantri())
                    && data.getIdAbsensi() != null) {

                return "SUDAH_ABSEN";
            }
        }

        // 4. Siapkan data absensi

        modelAbsensi absensi = new modelAbsensi();

        absensi.setIdSantri(santri.getIdSantri());
        absensi.setTanggal(tanggal);
        absensi.setKategori(kategori);
        absensi.setStatus("HADIR");
        absensi.setMetode("QR");
        absensi.setKeterangan(null);

        // 5. Tentukan relasi sesuai kategori

        if (kategori.equals("SAWIR")
                || kategori.equals("DINIYAH")) {

            Integer idPengaturan = cariIdPengaturan(kategori);

            if (idPengaturan == null) {
                return "PENGATURAN_TIDAK_DITEMUKAN";
            }

            absensi.setIdPengaturan(idPengaturan);
            absensi.setIdJadwal(null);

        } else if (kategori.equals("KEGIATAN")) {

            String idJadwal = cariIdJadwalKegiatan(tanggal);

            if (idJadwal == null) {
                return "JADWAL_TIDAK_DITEMUKAN";
            }

            absensi.setIdJadwal(idJadwal);
            absensi.setIdPengaturan(null);
        }

        // 6. Validasi data

        if (!validasiData(absensi)) {
            return "DATA_TIDAK_VALID";
        }

        // 7. Simpan absensi

        if (absensi.tambahAbsensi()) {
            return "BERHASIL";
        }

        return "GAGAL";
    }

    // =========================
    // VALIDASI DATA ABSENSI
    // =========================

    private boolean validasiData(modelAbsensi data) {

        if (data.getIdSantri() == null
                || data.getIdSantri().trim().isEmpty()) {
            return false;
        }

        if (data.getTanggal() == null) {
            return false;
        }

        if (data.getKategori() == null
                || data.getStatus() == null) {
            return false;
        }

        String kategori = data.getKategori().trim().toUpperCase();
        String status = data.getStatus().trim().toUpperCase();

        if (!status.equals("HADIR")
                && !status.equals("IZIN")
                && !status.equals("SAKIT")
                && !status.equals("ALFA")) {
            return false;
        }

        data.setKategori(kategori);
        data.setStatus(status);

        if (kategori.equals("SAWIR")
                || kategori.equals("DINIYAH")) {

            return data.getIdPengaturan() != null
                    && data.getIdJadwal() == null;
        }

        if (kategori.equals("KEGIATAN")) {

            return data.getIdJadwal() != null
                    && !data.getIdJadwal().trim().isEmpty()
                    && data.getIdPengaturan() == null;
        }

        return false;
    }
}
