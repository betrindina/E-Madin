package view;

import controller.controllerLaporan;
import models.modelLaporan.HasilLaporan;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;

import java.io.File;
import java.io.IOException;
import java.io.FileOutputStream;

import java.sql.Date;
import java.util.Calendar;
import java.util.Locale;

import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import javax.swing.table.DefaultTableModel;
import javax.swing.filechooser.FileNameExtensionFilter;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class PanelLaporan extends javax.swing.JPanel {
private final controllerLaporan controller =
        new controllerLaporan();

private JTable tabelLaporan;
private JTable tabelKegiatan;

private DefaultTableModel modelTabelHarian;
private DefaultTableModel modelTabelKegiatan;

private PanelLaporanHarian panelHarian;
private PanelLaporanKegiatan panelKegiatan;
private CardLayout cardLayout;

private String halamanAktif = "HARIAN";

private boolean siap = false;

public PanelLaporan() {

    initComponents();

    inisialisasiPanel();
    inisialisasiComboBox();
    inisialisasiTanggal();
    inisialisasiTabel();
    inisialisasiEvent();

    siap = true;

    tampilkanLaporan();
}

private void inisialisasiPanel() {

    jPanel2.setVisible(true);

    halamanAktif = "HARIAN";

    updateNavStyle(btnLaporanHarian);

    lblJudulLaporan.setText("Harian");
}


// =====================================================
// INISIALISASI COMBOBOX
// =====================================================

private void inisialisasiComboBox() {

    // Pilihan aktivitas
    cAktifitas.removeAllItems();

    cAktifitas.addItem("Semua Aktivitas");
    cAktifitas.addItem("DINIYAH");
    cAktifitas.addItem("SAWIR");

    // Pilihan jenis laporan
    cJenis.removeAllItems();

    cJenis.addItem("Detail Absensi");
    cJenis.addItem("Rekapitulasi Kehadiran");
    cJenis.addItem("Rekapitulasi Per Kelas");

    cAktifitas.setSelectedIndex(0);
    cJenis.setSelectedIndex(0);
}


// =====================================================
// INISIALISASI TANGGAL
// =====================================================

private void inisialisasiTanggal() {

    Calendar kalender = Calendar.getInstance();

    // Tanggal akhir = hari ini
    tTanggalSelesai.setDate(kalender.getTime());

    // Tanggal awal = tanggal 1 bulan ini
    kalender.set(
            Calendar.DAY_OF_MONTH,
            1
    );

    tTanggalMulai.setDate(kalender.getTime());
}


// =====================================================
// MEMBUAT MODEL TABEL
// =====================================================

private DefaultTableModel buatModelTabel() {

    return new DefaultTableModel() {

        @Override
        public boolean isCellEditable(
                int row,
                int column
        ) {
            return false;
        }
    };
}


// =====================================================
// INISIALISASI TABEL
// =====================================================

private void inisialisasiTabel() {
    panelHarian = new PanelLaporanHarian();
    panelKegiatan = new PanelLaporanKegiatan();

    tabelLaporan = cariTabel(panelHarian);
    tabelKegiatan = cariTabel(panelKegiatan);

    if (tabelLaporan == null) {
        tabelLaporan = new JTable();
    }
    if (tabelKegiatan == null) {
        tabelKegiatan = new JTable();
    }

    modelTabelHarian = buatModelTabel();
    modelTabelKegiatan = buatModelTabel();

    tabelLaporan.setModel(modelTabelHarian);
    tabelKegiatan.setModel(modelTabelKegiatan);

    aturTampilanTabel(tabelLaporan);
    aturTampilanTabel(tabelKegiatan);

    pChild.removeAll();
    cardLayout = new CardLayout();
    pChild.setLayout(cardLayout);

    pChild.add(panelHarian, "HARIAN");
    pChild.add(panelKegiatan, "KEGIATAN");

    cardLayout.show(pChild, halamanAktif);
    pChild.revalidate();
    pChild.repaint();
}

private JTable cariTabel(java.awt.Container parent) {
    if (parent == null) {
        return null;
    }
    for (java.awt.Component comp : parent.getComponents()) {
        if (comp instanceof JTable) {
            return (JTable) comp;
        }
        if (comp instanceof java.awt.Container) {
            JTable ditemukan = cariTabel((java.awt.Container) comp);
            if (ditemukan != null) {
                return ditemukan;
            }
        }
    }
    return null;
}
// =====================================================
// EVENT FILTER
// =====================================================

private void inisialisasiEvent() {

    // Filter aktivitas
    cAktifitas.addActionListener(e -> {

        if (siap && halamanAktif.equals("HARIAN")) {
            tampilkanLaporan();
        }
    });

    // Filter jenis laporan
    cJenis.addActionListener(e -> {

        if (siap) {
            tampilkanLaporan();
        }
    });

    // Perubahan tanggal mulai
    tTanggalMulai.addPropertyChangeListener(
            "date",
            e -> {

                if (siap) {
                    tampilkanLaporan();
                }
            }
    );

    // Perubahan tanggal selesai
    tTanggalSelesai.addPropertyChangeListener(
            "date",
            e -> {

                if (siap) {
                    tampilkanLaporan();
                }
            }
    );
}


// =====================================================
// NAVIGASI HALAMAN
// =====================================================

private void tampilPanel(String halaman) {

    if (!halaman.equals("HARIAN")
            && !halaman.equals("KEGIATAN")) {
        return;
    }

    halamanAktif = halaman;

    cardLayout.show(
            pChild,
            halamanAktif
    );

    boolean harian =
            halamanAktif.equals("HARIAN");

    cAktifitas.setEnabled(harian);

    if (harian) {

        updateNavStyle(btnLaporanHarian);

        lblJudulLaporan.setText("Harian");

    } else {

        updateNavStyle(btnLaporanKegiatan);

        lblJudulLaporan.setText("Kegiatan");
    }

    tampilkanLaporan();

    pChild.revalidate();
    pChild.repaint();
}


// =====================================================
// STYLE NAVIGASI
// =====================================================

private void updateNavStyle(
        JButton activeBtn
) {

    Color hijauCustom =
            new Color(1, 87, 51);

    Color abuCustom =
            new Color(156, 163, 175);

    boolean harian =
            activeBtn == btnLaporanHarian;

    btnLaporanHarian.setForeground(
            harian ? hijauCustom : abuCustom
    );

    btnLaporanKegiatan.setForeground(
            harian ? abuCustom : hijauCustom
    );

    btnLaporanHarian.setFont(
            new Font(
                    "Segoe UI",
                    harian ? Font.BOLD : Font.PLAIN,
                    12
            )
    );

    btnLaporanKegiatan.setFont(
            new Font(
                    "Segoe UI",
                    harian ? Font.PLAIN : Font.BOLD,
                    12
            )
    );
}


// =====================================================
// MENGAMBIL TABEL AKTIF
// =====================================================

private JTable getTabelAktif() {

    return halamanAktif.equals("HARIAN")
            ? tabelLaporan
            : tabelKegiatan;
}


// =====================================================
// MENGAMBIL MODEL TABEL AKTIF
// =====================================================

private DefaultTableModel getModelTabelAktif() {

    return halamanAktif.equals("HARIAN")
            ? modelTabelHarian
            : modelTabelKegiatan;
}


// =====================================================
// MENAMPILKAN LAPORAN
// =====================================================

private void tampilkanLaporan() {

    if (!siap) {
        return;
    }

    // Validasi tanggal
    if (tTanggalMulai.getDate() == null
            || tTanggalSelesai.getDate() == null) {
        return;
    }

    // Konversi tanggal ke java.sql.Date
    Date mulai = Date.valueOf(
            new java.text.SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.ROOT
            ).format(tTanggalMulai.getDate())
    );

    Date selesai = Date.valueOf(
            new java.text.SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.ROOT
            ).format(tTanggalSelesai.getDate())
    );

    if (mulai.after(selesai)) {

        JOptionPane.showMessageDialog(
                this,
                "Tanggal mulai tidak boleh "
                + "melebihi tanggal selesai!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    // Validasi pilihan
    if (cAktifitas.getSelectedItem() == null
            || cJenis.getSelectedItem() == null) {
        return;
    }

    String kategori =
            cAktifitas.getSelectedItem().toString();

    String jenis =
            cJenis.getSelectedItem().toString();

    try {

        if (halamanAktif.equals("HARIAN")) {

            tampilkanLaporanHarian(
                    mulai,
                    selesai,
                    kategori,
                    jenis
            );

        } else {

            tampilkanLaporanKegiatan(
                    mulai,
                    selesai,
                    jenis
            );
        }

    } catch (Exception e) {

        getModelTabelAktif().setRowCount(0);

        JOptionPane.showMessageDialog(
                this,
                "Gagal menampilkan laporan:\n"
                + e.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE
        );

        e.printStackTrace();
    }

    getTabelAktif().revalidate();

    getTabelAktif().repaint();
}


// =====================================================
// LAPORAN HARIAN
// =====================================================

private void tampilkanLaporanHarian(
        Date mulai,
        Date selesai,
        String kategori,
        String jenis
) throws Exception {

    HasilLaporan hasil;

    switch (jenis) {

        // Detail Absensi
        case "Detail Absensi":

            hasil = controller.tampilDetailAbsensi(
                    mulai,
                    selesai,
                    kategori
            );

            lblJudulLaporan.setText(
                    "Detail Absensi - " + kategori
            );

            break;

        // Rekapitulasi Kehadiran
        case "Rekapitulasi Kehadiran":

            hasil = controller.tampilRekapKehadiran(
                    mulai,
                    selesai,
                    kategori
            );

            lblJudulLaporan.setText(
                    "Rekapitulasi Kehadiran - "
                    + kategori
            );

            break;

        // Rekapitulasi Per Kelas
        case "Rekapitulasi Per Kelas":

            hasil = controller.tampilRekapPerKelas(
                    mulai,
                    selesai,
                    kategori
            );

            lblJudulLaporan.setText(
                    "Rekapitulasi Per Kelas - "
                    + kategori
            );

            break;

        default:

            throw new IllegalArgumentException(
                    "Jenis laporan tidak dikenal: "
                    + jenis
            );
    }

    isiTabelLaporan(
            modelTabelHarian,
            hasil
    );
}


// =====================================================
// LAPORAN KEGIATAN
// =====================================================

private void tampilkanLaporanKegiatan(
        Date mulai,
        Date selesai,
        String jenis
) throws Exception {

    HasilLaporan hasil;

    switch (jenis) {

        // Detail Absensi Kegiatan
        case "Detail Absensi":

            hasil = controller.tampilDetailKegiatan(
                    mulai,
                    selesai
            );

            lblJudulLaporan.setText(
                    "Detail Absensi Kegiatan"
            );

            break;

        // Rekapitulasi Kehadiran Kegiatan
        case "Rekapitulasi Kehadiran":

            hasil = controller.tampilRekapKehadiranKegiatan(
                    mulai,
                    selesai
            );

            lblJudulLaporan.setText(
                    "Rekapitulasi Kehadiran Kegiatan"
            );

            break;

        // Rekapitulasi Per Kelas Kegiatan
        case "Rekapitulasi Per Kelas":

            hasil = controller.tampilRekapPerKelasKegiatan(
                    mulai,
                    selesai
            );

            lblJudulLaporan.setText(
                    "Rekapitulasi Per Kelas Kegiatan"
            );

            break;

        default:

            throw new IllegalArgumentException(
                    "Jenis laporan tidak dikenal: "
                    + jenis
            );
    }

    isiTabelLaporan(
            modelTabelKegiatan,
            hasil
    );
}


// =====================================================
// MENGISI DATA TABEL
// =====================================================

private void isiTabelLaporan(
        DefaultTableModel model,
        HasilLaporan hasil
) {

    if (hasil == null) {

        throw new IllegalStateException(
                "Hasil laporan tidak tersedia."
        );
    }

    // Menghapus data sebelumnya
    model.setRowCount(0);

    // Mengatur kolom dari model
    model.setColumnIdentifiers(
            hasil.getKolom()
    );

    // Memasukkan data ke tabel
    for (Object[] baris : hasil.getData()) {

        model.addRow(baris);
    }
}


// =====================================================
// EXPORT EXCEL
// =====================================================

private void exportExcel() {

    JTable tabelAktif = getTabelAktif();

    if (tabelAktif.getRowCount() == 0) {

        JOptionPane.showMessageDialog(
                this,
                "Tidak ada data untuk diekspor!",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
        );

        return;
    }

    JFileChooser chooser = new JFileChooser();

    chooser.setDialogTitle(
            "Simpan Laporan Excel"
    );

    chooser.setSelectedFile(
            new File("Laporan_E-Madin.xlsx")
    );

    chooser.setFileFilter(
            new FileNameExtensionFilter(
                    "Excel Workbook (*.xlsx)",
                    "xlsx"
            )
    );

    if (chooser.showSaveDialog(this)
            != JFileChooser.APPROVE_OPTION) {
        return;
    }

    File file = chooser.getSelectedFile();

    if (!file.getName()
            .toLowerCase(Locale.ROOT)
            .endsWith(".xlsx")) {

        file = new File(
                file.getAbsolutePath() + ".xlsx"
        );
    }

    try {

        simpanExcel(tabelAktif, file);

        JOptionPane.showMessageDialog(
                this,
                "Laporan berhasil diekspor!\n"
                + file.getAbsolutePath(),
                "Berhasil",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Gagal mengekspor Excel:\n"
                + e.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE
        );

        e.printStackTrace();
    }
}


// =====================================================
// MEMBUAT FILE EXCEL XLSX
// =====================================================

private void simpanExcel(
        JTable tabel,
        File file
) throws IOException {

    try (ZipOutputStream zip =
            new ZipOutputStream(
                    new FileOutputStream(file)
            )) {

        String deklarasi =
                "<?xml version=\"1.0\" "
                + "encoding=\"UTF-8\" "
                + "standalone=\"yes\"?>";

        // Content Types
        String contentTypes =
                deklarasi
                + "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">"
                + "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>"
                + "<Default Extension=\"xml\" ContentType=\"application/xml\"/>"
                + "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>"
                + "<Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/>"
                + "</Types>";

        tulisEntryZip(
                zip,
                "[Content_Types].xml",
                contentTypes
        );

        // Root Relationships
        String rels =
                deklarasi
                + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" "
                + "Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" "
                + "Target=\"xl/workbook.xml\"/>"
                + "</Relationships>";

        tulisEntryZip(
                zip,
                "_rels/.rels",
                rels
        );

        // Workbook
        String workbook =
                deklarasi
                + "<workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" "
                + "xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">"
                + "<sheets>"
                + "<sheet name=\"Laporan\" sheetId=\"1\" r:id=\"rId1\"/>"
                + "</sheets>"
                + "</workbook>";

        tulisEntryZip(
                zip,
                "xl/workbook.xml",
                workbook
        );

        // Workbook Relationships
        String workbookRels =
                deklarasi
                + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" "
                + "Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" "
                + "Target=\"worksheets/sheet1.xml\"/>"
                + "</Relationships>";

        tulisEntryZip(
                zip,
                "xl/_rels/workbook.xml.rels",
                workbookRels
        );

        // Membuat worksheet
        StringBuilder sheet =
                new StringBuilder();

        sheet.append(deklarasi);

        sheet.append(
                "<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                + "<sheetData>"
        );

        // Header tabel
        sheet.append("<row r=\"1\">");

        for (int c = 0;
                c < tabel.getColumnCount();
                c++) {

            tambahSelExcel(
                    sheet,
                    tabel.getColumnName(c)
            );
        }

        sheet.append("</row>");

        // Isi tabel
        for (int r = 0;
                r < tabel.getRowCount();
                r++) {

            sheet.append("<row>");

            for (int c = 0;
                    c < tabel.getColumnCount();
                    c++) {

                tambahSelExcel(
                        sheet,
                        tabel.getValueAt(r, c)
                );
            }

            sheet.append("</row>");
        }

        sheet.append(
                "</sheetData></worksheet>"
        );

        tulisEntryZip(
                zip,
                "xl/worksheets/sheet1.xml",
                sheet.toString()
        );
    }
}


// =====================================================
// MENAMBAHKAN CELL EXCEL
// =====================================================

private void tambahSelExcel(
        StringBuilder sheet,
        Object nilai
) {

    if (nilai instanceof Number
            && Double.isFinite(
                    ((Number) nilai).doubleValue()
            )) {

        sheet.append("<c><v>")
                .append(nilai)
                .append("</v></c>");

    } else {

        String isi = nilai == null
                ? ""
                : nilai.toString();

        sheet.append(
                "<c t=\"inlineStr\">"
                + "<is><t xml:space=\"preserve\">"
        );

        sheet.append(teksXml(isi));

        sheet.append(
                "</t></is></c>"
        );
    }
}


// =====================================================
// MEMBERSIHKAN TEKS XML
// =====================================================

private String teksXml(String teks) {

    if (teks == null) {
        return "";
    }

    return teks
            .replaceAll(
                    "[^\\x09\\x0A\\x0D\\x20-\\x{D7FF}\\x{E000}-\\x{FFFD}\\x{10000}-\\x{10FFFF}]",
                    ""
            )
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;");
}


// =====================================================
// MENULIS FILE KE ZIP
// =====================================================

private void tulisEntryZip(
        ZipOutputStream zip,
        String nama,
        String isi
) throws IOException {

    zip.putNextEntry(
            new ZipEntry(nama)
    );

    zip.write(
            isi.getBytes(
                    StandardCharsets.UTF_8
            )
    );

    zip.closeEntry();
}
// =====================================================
// MENGATUR TAMPILAN TABEL
// =====================================================

private void aturTampilanTabel(JTable tabel) {

    // Tidak bisa diedit langsung
    tabel.setEnabled(true);

    // Tinggi setiap baris
    tabel.setRowHeight(30);

    // Tampilan header
    tabel.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 12)
    );

    tabel.getTableHeader().setBackground(
            new Color(240, 244, 241)
    );

    tabel.getTableHeader().setForeground(
            new Color(31, 41, 55)
    );

    // Font isi tabel
    tabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
    );

    // Warna isi tabel
    tabel.setBackground(Color.WHITE);

    tabel.setForeground(
            new Color(31, 41, 55)
    );

    // Warna saat baris dipilih
    tabel.setSelectionBackground(
            new Color(220, 240, 230)
    );

    tabel.setSelectionForeground(
            new Color(1, 87, 51)
    );

    // Garis antarbaris dan kolom
    tabel.setShowGrid(true);

    tabel.setGridColor(
            new Color(229, 231, 235)
    );

    // Tinggi header
    tabel.getTableHeader().setPreferredSize(
            new java.awt.Dimension(0, 35)
    );
}

// =====================================================
// EXPORT PDF
// =====================================================

private void exportPDF(
        File file
) throws IOException {

    JTable tabelAktif = getTabelAktif();

    int jumlahKolom =
            tabelAktif.getColumnCount();

    int jumlahBaris =
            tabelAktif.getRowCount();

    if (jumlahKolom == 0 || jumlahBaris == 0) {

        throw new IOException(
                "Data laporan kosong."
        );
    }

    try (PDDocument document = new PDDocument()) {

        // A4 Landscape
        PDRectangle ukuranHalaman =
                new PDRectangle(
                        PDRectangle.A4.getHeight(),
                        PDRectangle.A4.getWidth()
                );

        float margin = 35;
        float tinggiBaris = 22;
        float tinggiHeader = 28;

        float lebarHalaman =
                ukuranHalaman.getWidth();

        float tinggiHalaman =
                ukuranHalaman.getHeight();

        float lebarTabel =
                lebarHalaman - (margin * 2);

        float lebarKolom =
                lebarTabel / jumlahKolom;

        PDFont normal = new PDType1Font(
                Standard14Fonts.FontName.HELVETICA
        );

        PDFont bold = new PDType1Font(
                Standard14Fonts.FontName.HELVETICA_BOLD
        );

        int baris = 0;
        int nomorHalaman = 1;

        while (baris < jumlahBaris) {

            PDPage halaman =
                    new PDPage(ukuranHalaman);

            document.addPage(halaman);

            try (PDPageContentStream content =
                    new PDPageContentStream(
                            document,
                            halaman
                    )) {

                float y =
                        tinggiHalaman - margin;

                // Judul laporan
                content.beginText();

                content.setFont(bold, 16);

                content.newLineAtOffset(
                        margin,
                        y
                );

                content.showText(
                        teksAman(
                                "LAPORAN "
                                + lblJudulLaporan.getText()
                        )
                );

                content.endText();

                y -= 25;

                // Periode laporan
                content.beginText();

                content.setFont(normal, 9);

                content.newLineAtOffset(
                        margin,
                        y
                );

                content.showText(
                        "Periode: "
                        + tanggalTeks(tTanggalMulai)
                        + " - "
                        + tanggalTeks(tTanggalSelesai)
                );

                content.endText();

                y -= 25;

                // Header tabel
                for (int c = 0;
                        c < jumlahKolom;
                        c++) {

                    float x =
                            margin + c * lebarKolom;

                    content.addRect(
                            x,
                            y - tinggiHeader,
                            lebarKolom,
                            tinggiHeader
                    );

                    content.stroke();

                    String namaKolom =
                            potongTeksPDF(
                                    tabelAktif.getColumnName(c),
                                    bold,
                                    8,
                                    lebarKolom - 8
                            );

                    content.beginText();

                    content.setFont(bold, 8);

                    content.newLineAtOffset(
                            x + 4,
                            y - 17
                    );

                    content.showText(namaKolom);

                    content.endText();
                }

                y -= tinggiHeader;

                // Isi tabel
                while (baris < jumlahBaris
                        && y - tinggiBaris > margin) {

                    for (int c = 0;
                            c < jumlahKolom;
                            c++) {

                        float x =
                                margin + c * lebarKolom;

                        content.addRect(
                                x,
                                y - tinggiBaris,
                                lebarKolom,
                                tinggiBaris
                        );

                        content.stroke();

                        Object nilai =
                                tabelAktif.getValueAt(
                                        baris,
                                        c
                                );

                        String isi = nilai == null
                                ? ""
                                : nilai.toString();

                        isi = potongTeksPDF(
                                isi,
                                normal,
                                8,
                                lebarKolom - 8
                        );

                        content.beginText();

                        content.setFont(normal, 8);

                        content.newLineAtOffset(
                                x + 4,
                                y - 14
                        );

                        content.showText(isi);

                        content.endText();
                    }

                    y -= tinggiBaris;

                    baris++;
                }

                // Nomor halaman
                content.beginText();

                content.setFont(normal, 8);

                content.newLineAtOffset(
                        lebarHalaman - 90,
                        margin - 15
                );

                content.showText(
                        "Halaman " + nomorHalaman
                );

                content.endText();
            }

            nomorHalaman++;
        }

        document.save(file);
    }
}


// =====================================================
// MEMOTONG TEKS PDF SESUAI LEBAR KOLOM
// =====================================================

private String potongTeksPDF(
        String teks,
        PDFont font,
        float ukuran,
        float lebarMaksimal
) throws IOException {

    String isi = teksAman(teks);

    if (font.getStringWidth(isi)
            / 1000 * ukuran <= lebarMaksimal) {

        return isi;
    }

    while (!isi.isEmpty()) {

        isi = isi.substring(
                0,
                isi.length() - 1
        );

        String hasil = isi + "...";

        if (font.getStringWidth(hasil)
                / 1000 * ukuran <= lebarMaksimal) {

            return hasil;
        }
    }

    return "";
}


// =====================================================
// FORMAT TANGGAL
// =====================================================

private String tanggalTeks(
        com.toedter.calendar.JDateChooser chooser
) {

    if (chooser.getDate() == null) {
        return "-";
    }

    return new java.text.SimpleDateFormat(
            "dd-MM-yyyy"
    ).format(chooser.getDate());
}


// =====================================================
// MEMBERSIHKAN TEKS PDF
// =====================================================

private String teksAman(String teks) {

    if (teks == null) {
        return "";
    }

    return teks.replaceAll(
            "[^\\u0020-\\u007E]",
            "?"
    );
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        switchabsensiGroup = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnLaporanHarian = new javax.swing.JButton();
        btnLaporanKegiatan = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblJudulLaporan = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        bExport = new javax.swing.JButton();
        bCetak = new javax.swing.JButton();
        betrin = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        tTanggalMulai = new com.toedter.calendar.JDateChooser();
        jPanel11 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        tTanggalSelesai = new com.toedter.calendar.JDateChooser();
        jPanel12 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        cAktifitas = new javax.swing.JComboBox<>();
        jPanel13 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        cJenis = new javax.swing.JComboBox<>();
        pChild = new javax.swing.JPanel();

        setMinimumSize(new java.awt.Dimension(1060, 648));
        setPreferredSize(new java.awt.Dimension(1060, 648));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(248, 250, 247));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(248, 250, 247));
        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 48, 1, 1));
        jPanel2.setPreferredSize(new java.awt.Dimension(1060, 35));

        jLabel1.setForeground(new java.awt.Color(156, 163, 175));
        jLabel1.setText("/");

        btnLaporanHarian.setBackground(new java.awt.Color(248, 250, 247));
        btnLaporanHarian.setForeground(new java.awt.Color(156, 163, 175));
        btnLaporanHarian.setText("Laporan Harian");
        btnLaporanHarian.setBorder(null);
        btnLaporanHarian.addActionListener(this::btnLaporanHarianActionPerformed);

        btnLaporanKegiatan.setBackground(new java.awt.Color(248, 250, 247));
        btnLaporanKegiatan.setForeground(new java.awt.Color(156, 163, 175));
        btnLaporanKegiatan.setText("Laporan Kegiatan");
        btnLaporanKegiatan.setBorder(null);
        btnLaporanKegiatan.addActionListener(this::btnLaporanKegiatanActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnLaporanHarian)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLaporanKegiatan)
                .addContainerGap(883, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(btnLaporanKegiatan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLaporanHarian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 3, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(248, 250, 247));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(248, 250, 247));
        jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 48, 1, 48));
        jPanel4.setPreferredSize(new java.awt.Dimension(1060, 90));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(31, 41, 55));
        jLabel2.setText("Laporan");

        lblJudulLaporan.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblJudulLaporan.setForeground(new java.awt.Color(31, 41, 55));
        lblJudulLaporan.setText("Harian");

        jLabel4.setForeground(new java.awt.Color(107, 114, 128));
        jLabel4.setText("Rekap data kehadiran santri secara cepat dan akurat.");

        bExport.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bExport.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/export.png"))); // NOI18N
        bExport.setText("Export Excel");
        bExport.setIconTextGap(10);
        bExport.setMaximumSize(new java.awt.Dimension(132, 36));
        bExport.setMinimumSize(new java.awt.Dimension(132, 36));
        bExport.addActionListener(this::bExportActionPerformed);

        bCetak.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bCetak.setForeground(new java.awt.Color(31, 41, 55));
        bCetak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/printer.png"))); // NOI18N
        bCetak.setText("Cetak PDF");
        bCetak.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(229, 231, 235)));
        bCetak.setMaximumSize(new java.awt.Dimension(120, 36));
        bCetak.setMinimumSize(new java.awt.Dimension(120, 36));
        bCetak.addActionListener(this::bCetakActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblJudulLaporan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 409, Short.MAX_VALUE)
                .addComponent(bCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bExport, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblJudulLaporan)
                    .addComponent(bExport, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(62, 62, 62))
        );

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        betrin.setBackground(new java.awt.Color(248, 250, 247));
        betrin.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(248, 250, 247));
        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 48, 8, 48));
        jPanel5.setMinimumSize(new java.awt.Dimension(1060, 66));
        jPanel5.setPreferredSize(new java.awt.Dimension(1060, 66));
        jPanel5.setLayout(new java.awt.GridLayout(1, 4, 15, 0));

        jPanel10.setLayout(new java.awt.BorderLayout());

        jLabel21.setText("Tanggal Mulai");
        jLabel21.setMaximumSize(new java.awt.Dimension(70, 20));
        jLabel21.setMinimumSize(new java.awt.Dimension(70, 20));
        jLabel21.setPreferredSize(new java.awt.Dimension(70, 20));
        jPanel10.add(jLabel21, java.awt.BorderLayout.PAGE_START);
        jPanel10.add(tTanggalMulai, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel10);

        jPanel11.setLayout(new java.awt.BorderLayout());

        jLabel22.setText("Tanggal Sampai");
        jLabel22.setMaximumSize(new java.awt.Dimension(70, 20));
        jLabel22.setMinimumSize(new java.awt.Dimension(70, 20));
        jLabel22.setPreferredSize(new java.awt.Dimension(70, 20));
        jPanel11.add(jLabel22, java.awt.BorderLayout.PAGE_START);
        jPanel11.add(tTanggalSelesai, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel11);

        jPanel12.setLayout(new java.awt.BorderLayout());

        jLabel23.setText("Aktivitas");
        jLabel23.setMaximumSize(new java.awt.Dimension(70, 20));
        jLabel23.setMinimumSize(new java.awt.Dimension(70, 20));
        jLabel23.setPreferredSize(new java.awt.Dimension(70, 20));
        jPanel12.add(jLabel23, java.awt.BorderLayout.PAGE_START);

        cAktifitas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel12.add(cAktifitas, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel12);

        jPanel13.setLayout(new java.awt.BorderLayout());

        jLabel24.setText("Jenis Laporan");
        jLabel24.setMaximumSize(new java.awt.Dimension(70, 20));
        jLabel24.setMinimumSize(new java.awt.Dimension(70, 20));
        jLabel24.setPreferredSize(new java.awt.Dimension(70, 20));
        jPanel13.add(jLabel24, java.awt.BorderLayout.PAGE_START);

        cJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel13.add(cJenis, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel13);

        betrin.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        pChild.setPreferredSize(new java.awt.Dimension(1060, 457));

        javax.swing.GroupLayout pChildLayout = new javax.swing.GroupLayout(pChild);
        pChild.setLayout(pChildLayout);
        pChildLayout.setHorizontalGroup(
            pChildLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1134, Short.MAX_VALUE)
        );
        pChildLayout.setVerticalGroup(
            pChildLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 457, Short.MAX_VALUE)
        );

        betrin.add(pChild, java.awt.BorderLayout.CENTER);

        jPanel3.add(betrin, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void bCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bCetakActionPerformed
        // TODO add your handling code here:

   // Menentukan tabel yang sedang aktif
    JTable tabelAktif = halamanAktif.equals("HARIAN")
            ? tabelLaporan
            : tabelKegiatan;

    // Periksa data tabel
    if (tabelAktif.getRowCount() == 0) {

        JOptionPane.showMessageDialog(
                this,
                "Tidak ada data laporan untuk dicetak!",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
        );

        return;
    }

    // Dialog penyimpanan PDF
    JFileChooser chooser = new JFileChooser();

    chooser.setDialogTitle("Simpan Laporan PDF");

    chooser.setSelectedFile(
            new File("Laporan_E-Madin.pdf")
    );

    chooser.setFileFilter(
            new FileNameExtensionFilter(
                    "PDF Document (*.pdf)",
                    "pdf"
            )
    );

    if (chooser.showSaveDialog(this)
            != JFileChooser.APPROVE_OPTION) {

        return;
    }

    File file = chooser.getSelectedFile();

    // Tambahkan ekstensi PDF
    if (!file.getName().toLowerCase().endsWith(".pdf")) {

        file = new File(
                file.getAbsolutePath() + ".pdf"
        );
    }

    // Proses cetak PDF
    try {

        exportPDF(file);

        JOptionPane.showMessageDialog(
                this,
                "PDF berhasil disimpan:\n"
                + file.getAbsolutePath(),
                "Berhasil",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Gagal membuat PDF:\n"
                + e.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE
        );

        e.printStackTrace();
    }
    }//GEN-LAST:event_bCetakActionPerformed

    private void btnLaporanHarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanHarianActionPerformed
        // TODO add your handling code here:
        tampilPanel("HARIAN");
        
    }//GEN-LAST:event_btnLaporanHarianActionPerformed

    private void btnLaporanKegiatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanKegiatanActionPerformed
        // TODO add your handling code here:
        tampilPanel("KEGIATAN");

    }//GEN-LAST:event_btnLaporanKegiatanActionPerformed

    private void bExportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bExportActionPerformed
        // TODO add your handling code here:
        
 exportExcel();

    }//GEN-LAST:event_bExportActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bCetak;
    private javax.swing.JButton bExport;
    private javax.swing.JPanel betrin;
    private javax.swing.JButton btnLaporanHarian;
    private javax.swing.JButton btnLaporanKegiatan;
    private javax.swing.JComboBox<String> cAktifitas;
    private javax.swing.JComboBox<String> cJenis;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel lblJudulLaporan;
    private javax.swing.JPanel pChild;
    private javax.swing.ButtonGroup switchabsensiGroup;
    private com.toedter.calendar.JDateChooser tTanggalMulai;
    private com.toedter.calendar.JDateChooser tTanggalSelesai;
    // End of variables declaration//GEN-END:variables
}
