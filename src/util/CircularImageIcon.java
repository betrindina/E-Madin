package util;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import javax.swing.Icon;

public class CircularImageIcon implements Icon {

    private BufferedImage gambar;
    private int ukuran;

    public CircularImageIcon(BufferedImage gambar, int ukuran) {
        this.gambar = gambar;
        this.ukuran = ukuran;
    }

    @Override
    public int getIconWidth() {
        return ukuran;
    }

    @Override
    public int getIconHeight() {
        return ukuran;
    }

    @Override
    public void paintIcon(
            java.awt.Component c,
            Graphics g,
            int x,
            int y) {

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            // Membuat area gambar berbentuk lingkaran
            Shape lingkaran = new Ellipse2D.Double(
                    x, y, ukuran, ukuran
            );

            g2.setClip(lingkaran);

            // Menghitung ukuran agar gambar memenuhi lingkaran
            double skala = Math.max(
                    (double) ukuran / gambar.getWidth(),
                    (double) ukuran / gambar.getHeight()
            );

            int lebar = (int) (gambar.getWidth() * skala);
            int tinggi = (int) (gambar.getHeight() * skala);

            // Posisi tengah gambar
            int posisiX = x + (ukuran - lebar) / 2;
            int posisiY = y + (ukuran - tinggi) / 2;

            g2.drawImage(
                    gambar,
                    posisiX,
                    posisiY,
                    lebar,
                    tinggi,
                    null
            );

        } finally {
            g2.dispose();
        }}}
