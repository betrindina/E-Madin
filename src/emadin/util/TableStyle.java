
package emadin.util;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.table.JTableHeader;

public class TableStyle {

   // Header tabel: hijau sedikit lebih tegas
private static final Color WARNA_HEADER =
        new Color(210, 231, 216);

// Teks header: hijau tua E-MADIN
private static final Color WARNA_TEKST_HEADER =
        new Color(1, 87, 51);

// Baris yang dipilih: hijau sangat muda
private static final Color WARNA_SELEKSI =
        new Color(232, 245, 235);

    // Mengatur desain JTable yang digunakan bersama
    public static void aturTabel(JTable tabel) {

        tabel.setRowHeight(42);
        tabel.setShowGrid(false);
        tabel.setIntercellSpacing(
                new Dimension(0, 1)
        );

        tabel.setSelectionBackground(WARNA_SELEKSI);
        tabel.setSelectionForeground(
                new Color(30, 50, 40)
        );

        tabel.setFillsViewportHeight(true);

        JTableHeader header = tabel.getTableHeader();

        header.setBackground(WARNA_HEADER);
        header.setForeground(WARNA_TEKST_HEADER);
        header.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        header.setPreferredSize(
                new Dimension(0, 40)
        );

        header.setReorderingAllowed(false);
    }

   // Mengatur ikon pada kolom Aksi
public static void aturKolomAksi(
        JTable tabel,
        int indeksKolom,
        java.util.function.BiConsumer<Integer, String> aksi) {

    // Menampilkan ikon aksi
    tabel.getColumnModel()
            .getColumn(indeksKolom)
            .setCellRenderer(new TableActionRenderer());

    // Menangani klik ikon
    tabel.getColumnModel()
            .getColumn(indeksKolom)
            .setCellEditor(new TableActionEditor(aksi));
}
}
