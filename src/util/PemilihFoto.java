
package util;

import java.awt.Component;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class PemilihFoto {

    private static final long BATAS_UKURAN = 2 * 1024 * 1024;

    // Memilih dan memvalidasi foto
    public static File pilihFoto(Component parent, JLabel labelFoto) {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Pilih Foto");

        FileNameExtensionFilter filter = new FileNameExtensionFilter(
                "File Gambar (JPG, JPEG, PNG)",
                "jpg", "jpeg", "png"
        );

        chooser.setFileFilter(filter);

        int hasil = chooser.showOpenDialog(parent);

        if (hasil != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File file = chooser.getSelectedFile();

        // Memeriksa ukuran file
        if (file.length() > BATAS_UKURAN) {
            JOptionPane.showMessageDialog(
                    parent,
                    "Ukuran foto maksimal 2 MB."
            );
            return null;
        }

        try {
            BufferedImage gambar = ImageIO.read(file);

            if (gambar == null) {
                JOptionPane.showMessageDialog(
                        parent,
                        "File yang dipilih bukan gambar yang valid."
                );
                return null;
            }

            // Menampilkan preview foto
            labelFoto.setIcon(new CircularImageIcon(gambar, 60));
            labelFoto.setText("");

            return file;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    parent,
                    "Gagal membaca foto: " + e.getMessage()
            );
            return null;
        }
    }

    // Menampilkan foto lama berdasarkan lokasi file
    public static void tampilkanFoto(
            Component parent, String pathFoto, JLabel labelFoto) {

        if (pathFoto == null || pathFoto.isEmpty()) {
            return;
        }

        File file = new File(
                System.getProperty("user.dir"),
                pathFoto
        );
        System.out.println("Path foto: " + file.getAbsolutePath());
System.out.println("File ditemukan: " + file.exists());

        if (!file.exists()) {
            return;
        }

        try {
            BufferedImage gambar = ImageIO.read(file);
System.out.println("Gambar berhasil dibaca: " + (gambar != null));

if (gambar != null) {
    System.out.println("Ukuran gambar: "
            + gambar.getWidth() + " x " + gambar.getHeight());

    labelFoto.setIcon(new CircularImageIcon(gambar, 60));
    labelFoto.setText("");

    System.out.println("Icon berhasil dipasang ke JLabel.");
}
            if (gambar != null) {
                labelFoto.setIcon(
                        new CircularImageIcon(gambar, 60)
                );
                labelFoto.setText("");
            }

        } catch (IOException e) {
            System.out.println(
                    "Gagal menampilkan foto: " + e.getMessage()
            );
        }
    }
}
