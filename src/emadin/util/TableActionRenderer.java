
package emadin.util;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class TableActionRenderer extends JPanel
        implements TableCellRenderer {

    public TableActionRenderer() {

        // Mengatur posisi tiga ikon di dalam kolom Aksi
        setLayout(new FlowLayout(
                FlowLayout.CENTER, 8, 0
        ));

        setBackground(Color.WHITE);

        // Membuat tombol menggunakan gambar ikon dari package asset
        JButton btnUbah = new JButton(
                ambilIkon("pensil.png")
        );

        JButton btnDetail = new JButton(
                ambilIkon("mata.png")
        );

        JButton btnHapus = new JButton(
                ambilIkon("hapus.png")
        );

        // Mengatur tampilan tombol agar hanya ikon yang terlihat
        aturTombol(btnUbah);
        aturTombol(btnDetail);
        aturTombol(btnHapus);

        // Menampilkan ketiga tombol pada panel renderer
        add(btnUbah);
        add(btnDetail);
        add(btnHapus);
    }

    // Mengatur tampilan tombol ikon
    private void aturTombol(JButton tombol) {

        tombol.setBorderPainted(false);
        tombol.setContentAreaFilled(false);
        tombol.setFocusPainted(false);
        tombol.setOpaque(false);
    }

    // Menampilkan renderer pada setiap sel kolom Aksi
    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        // Memberi warna latar ketika baris dipilih
        if (isSelected) {
            setBackground(new Color(232, 245, 235));
        } else {
            setBackground(Color.WHITE);
        }

        return this;
    }

    // Membaca dan menyesuaikan ukuran gambar ikon
    private ImageIcon ambilIkon(String namaFile) {

        URL lokasi = getClass().getResource(
                "/emadin/asset/" + namaFile
        );

        // Memastikan file ikon ditemukan
        if (lokasi == null) {
            throw new IllegalArgumentException(
                    "Ikon tidak ditemukan: /emadin/asset/"
                    + namaFile
            );
        }

        ImageIcon ikon = new ImageIcon(lokasi);

        Image gambar = ikon.getImage().getScaledInstance(
                18, 18, Image.SCALE_SMOOTH
        );

        return new ImageIcon(gambar);
    }
}
