
package emadin.util;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.BiConsumer;
import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import javax.swing.ImageIcon;
import java.awt.Image;

public class TableActionEditor extends AbstractCellEditor
        implements TableCellEditor {

    private BiConsumer<Integer, String> aksi;
    private JPanel panel;
    private int baris;

    private JButton btnUbah;
    private JButton btnDetail;
    private JButton btnHapus;

    public TableActionEditor(BiConsumer<Integer, String> aksi) {
        this.aksi = aksi;

        panel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 0)
        );
        panel.setBackground(Color.WHITE);

//        btnUbah = buatTombol("✎", new Color(1, 87, 51));
//        btnDetail = buatTombol("◉", new Color(1, 87, 51));
//        btnHapus = buatTombol("✕", new Color(217, 67, 67));
btnUbah = new JButton(ambilIkon("pensil.png"));
btnDetail = new JButton(ambilIkon("mata.png"));
btnHapus = new JButton(ambilIkon("hapus.png"));
        btnUbah.addActionListener(e -> jalankanAksi("ubah"));
        btnDetail.addActionListener(e -> jalankanAksi("detail"));
        btnHapus.addActionListener(e -> jalankanAksi("hapus"));

        panel.add(btnUbah);
        panel.add(btnDetail);
        panel.add(btnHapus);
    }

    private JButton buatTombol(String ikon, Color warnaIkon) {
        JButton tombol = new JButton(ikon);

        tombol.setFont(new java.awt.Font(
                "Segoe UI Symbol", java.awt.Font.PLAIN, 15
        ));

        tombol.setForeground(warnaIkon);
        tombol.setBackground(Color.WHITE);
        tombol.setBorderPainted(false);
        tombol.setFocusPainted(false);
        tombol.setContentAreaFilled(true);
        tombol.setOpaque(true);
        tombol.setRolloverEnabled(true);

        tombol.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                tombol.setBackground(new Color(232, 245, 235));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                tombol.setBackground(Color.WHITE);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                tombol.setBackground(new Color(210, 231, 216));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                tombol.setBackground(new Color(232, 245, 235));
            }
        });

        return tombol;
    }

    private void jalankanAksi(String namaAksi) {
        fireEditingStopped();

        if (aksi != null) {
            aksi.accept(baris, namaAksi);
        }
    }

    @Override
    public Object getCellEditorValue() {
        return null;
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable tabel, Object nilai,
            boolean isSelected, int row, int column) {

        // Simpan indeks baris model agar tidak salah saat tabel diurutkan
        baris = tabel.convertRowIndexToModel(row);

        return panel;
    }
  // Mengambil gambar ikon dari package emadin.asset
private ImageIcon ambilIkon(String namaFile) {
    java.net.URL lokasi = getClass().getResource(
            "/emadin/asset/" + namaFile
    );

    // Memastikan file ikon ditemukan
    if (lokasi == null) {
        throw new IllegalArgumentException(
                "Ikon tidak ditemukan: /emadin/asset/" + namaFile
        );
    }

    ImageIcon ikon = new ImageIcon(lokasi);

    // Menyesuaikan ukuran ikon agar seragam
    Image gambar = ikon.getImage().getScaledInstance(
            18, 18, Image.SCALE_SMOOTH
    );

    return new ImageIcon(gambar);
}
}
