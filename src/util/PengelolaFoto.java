
package util;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import javax.imageio.ImageIO;

public class PengelolaFoto {

    private static final long BATAS_UKURAN = 2 * 1024 * 1024;

    // Folder foto yang diperbolehkan
    private static final String[] FOLDER_FOTO = {
        "foto_santri",
        "foto_guru",
        "foto_pengguna"
    };

    // Menyimpan foto dan mengembalikan path relatif
    public static String simpanFoto(File fileAsli, String namaFolder)
            throws IOException {

        if (fileAsli == null || !fileAsli.isFile()) {
            throw new IOException("File foto tidak ditemukan.");
        }

        // Memastikan folder tujuan termasuk folder foto aplikasi
        if (!folderDiizinkan(namaFolder)) {
            throw new IOException("Folder foto tidak diizinkan.");
        }

        // Validasi ukuran foto
        if (fileAsli.length() > BATAS_UKURAN) {
            throw new IOException("Ukuran foto maksimal 2 MB.");
        }

        // Validasi ekstensi file
        String namaFile = fileAsli.getName();
        int posisiTitik = namaFile.lastIndexOf(".");

        if (posisiTitik < 0) {
            throw new IOException("Format foto tidak valid.");
        }

        String ekstensi = namaFile.substring(posisiTitik).toLowerCase();

        if (!ekstensi.equals(".jpg")
                && !ekstensi.equals(".jpeg")
                && !ekstensi.equals(".png")) {
            throw new IOException("Format foto harus JPG, JPEG, atau PNG.");
        }

        // Memastikan file benar-benar gambar
        BufferedImage gambar = ImageIO.read(fileAsli);

        if (gambar == null) {
            throw new IOException("File bukan gambar yang valid.");
        }

        // Menentukan lokasi penyimpanan
        Path folderTujuan = Paths.get(
                System.getProperty("user.dir"),
                namaFolder
        );

        Files.createDirectories(folderTujuan);

        // Membuat nama file unik
        String namaBaru = UUID.randomUUID().toString() + ekstensi;
        Path fileTujuan = folderTujuan.resolve(namaBaru);

        // Menyalin foto ke folder tujuan
        Files.copy(fileAsli.toPath(), fileTujuan);

        // Mengembalikan path relatif untuk database
        return namaFolder + "/" + namaBaru;
    }

    // Menghapus foto berdasarkan path relatif
    public static boolean hapusFoto(String pathFoto) {

        if (pathFoto == null || pathFoto.trim().isEmpty()) {
            return false;
        }

        try {
            Path folderProject = Paths.get(
                    System.getProperty("user.dir")
            ).toAbsolutePath().normalize();

            Path fileFoto = folderProject.resolve(pathFoto)
                    .normalize();

            // Mencegah path keluar dari folder project
            if (!fileFoto.startsWith(folderProject)) {
                return false;
            }

            // Memastikan foto berada di folder yang diizinkan
            Path folderFoto = fileFoto.getParent();

            if (folderFoto == null
                    || !folderFoto.getParent().equals(folderProject)
                    || !folderDiizinkan(
                            folderFoto.getFileName().toString())) {
                return false;
            }

            return Files.deleteIfExists(fileFoto);

        } catch (IOException | RuntimeException e) {
            System.out.println("Gagal menghapus foto: " + e.getMessage());
            return false;
        }
    }

    // Memeriksa nama folder foto
    private static boolean folderDiizinkan(String namaFolder) {

        for (String folder : FOLDER_FOTO) {
            if (folder.equals(namaFolder)) {
                return true;
            }
        }

        return false;
    }
}
