/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import controller.controllerGuru;
import popUp.PopUpTambahGuru;
import util.TableStyle;
import javax.swing.table.DefaultTableModel;
import models.modelGuru;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import javax.swing.DefaultComboBoxModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
// Menggunakan renderer status yang sama dengan tabel Santri
import util.RendererStatus;

/**
 *
 * @author HP 14s Ryzen
 */
public class PanelDataGuru extends javax.swing.JPanel {

    private controllerGuru controller;
// Menyimpan pengaturan penyaringan tabel Guru.
    private TableRowSorter<DefaultTableModel> sorter;

    /**
     * Creates new form DataSantri
     */
    public PanelDataGuru() {
        initComponents();
        // Mengatur desain tabel dari class util.
        TableStyle.aturTabel(tblGuru);

        // Membuat controller dan menghubungkannya dengan panel.
        controller = new controllerGuru(this);

        // Mengatur nama kolom dan model tabel.
        aturModelTabel();
        // Mengatur pencarian dan filter data Guru.
        aturPencarianDanFilter();

        // Menampilkan data guru dari database.
        controller.tampilDataGuru();
    }
    // Mengatur pencarian nama guru dan filter wali kelas serta status.

    private void aturPencarianDanFilter() {

        DefaultTableModel model = (DefaultTableModel) tblGuru.getModel();

        // Mengaktifkan penyaringan pada tabel.
        sorter = new TableRowSorter<>(model);
        tblGuru.setRowSorter(sorter);

        // Mengatur teks pencarian.
        tcari.setEditable(true);
        tcari.setText("");
        tcari.setToolTipText("Cari nama guru");

        // Mengatur pilihan filter wali kelas.
        jComboBox2.removeAllItems();
        jComboBox2.addItem("Semua Wali Kelas");
        jComboBox2.addItem("Tanpa Wali Kelas");

        // Mengatur pilihan filter status.
        jComboBox1.removeAllItems();
        jComboBox1.addItem("Semua Status");
        jComboBox1.addItem("AKTIF");
        jComboBox1.addItem("NONAKTIF");

        // Memperbarui penyaringan ketika teks pencarian berubah.
        tcari.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                terapkanFilter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                terapkanFilter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                terapkanFilter();
            }
        });

        // Memperbarui penyaringan ketika wali kelas dipilih.
        jComboBox2.addActionListener(e -> terapkanFilter());

        // Memperbarui penyaringan ketika status dipilih.
        jComboBox1.addActionListener(e -> terapkanFilter());
    }

// Menggabungkan pencarian nama, wali kelas, dan status.
    private void terapkanFilter() {

        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        String cari = tcari.getText().trim();

        // Mencari berdasarkan nama guru pada kolom indeks 1.
        if (!cari.isEmpty()) {
            filters.add(RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(cari), 1
            ));
        }

        String waliKelas = (String) jComboBox2.getSelectedItem();

        // Memfilter guru berdasarkan wali kelas.
        if (waliKelas != null && !waliKelas.equals("Semua Wali Kelas")) {
            if (waliKelas.equals("Tanpa Wali Kelas")) {
                filters.add(RowFilter.regexFilter("^-$", 2));
            } else {
                filters.add(RowFilter.regexFilter(
                        "^" + java.util.regex.Pattern.quote(waliKelas) + "$", 2
                ));
            }
        }

        String status = (String) jComboBox1.getSelectedItem();

        // Memfilter guru berdasarkan status.
        if (status != null && !status.equals("Semua Status")) {
            filters.add(RowFilter.regexFilter(
                    "^" + status + "$", 4
            ));
        }

        // Menerapkan seluruh filter secara bersamaan.
        sorter.setRowFilter(filters.isEmpty()
                ? null : RowFilter.andFilter(filters));
    }
// Mengatur nama kolom dan model tabel Guru.

    private void aturModelTabel() {

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID",
                    "Nama Guru",
                    "Wali Kelas",
                    "Telepon",
                    "Status",
                    "Aksi"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Hanya kolom Aksi yang bisa diinteraksikan.
                return column == 5;
            }
        };

       
        tblGuru.setModel(model);

        // Mengatur tombol aksi pada tabel Guru.
      // Menghubungkan tombol aksi tabel dengan controller.
TableStyle.aturKolomAksi(tblGuru, 5, (baris, aksi) -> {

    // Mengambil ID dan nama guru dari baris tabel.
    String idGuru = tblGuru.getModel()
            .getValueAt(baris, 0).toString();

    String namaGuru = tblGuru.getModel()
            .getValueAt(baris, 1).toString();

    // Menjalankan aksi sesuai ikon yang dipilih.
    switch (aksi) {

        case "detail":
            controller.detailGuru(idGuru);
            break;

        case "hapus":
            controller.hapusGuru(idGuru, namaGuru);
            break;

       case "ubah":
    controller.editGuru(idGuru, this);
    break;
    }
});
        // Mengatur lebar kolom Aksi.
        tblGuru.getColumnModel().getColumn(5).setPreferredWidth(130);
        tblGuru.getColumnModel().getColumn(5).setMinWidth(130);
        tblGuru.getColumnModel().getColumn(5).setMaxWidth(130);

        // Mengatur warna status Guru seperti pada tabel Santri
tblGuru.getColumnModel().getColumn(4)
        .setCellRenderer(new RendererStatus());

        // Menyembunyikan kolom ID.
        tblGuru.getColumnModel().getColumn(0).setMinWidth(0);
        tblGuru.getColumnModel().getColumn(0).setMaxWidth(0);
        tblGuru.getColumnModel().getColumn(0).setPreferredWidth(0);
        
        
    }

    public void tampilkanDataGuru(List<modelGuru> daftar) {
        // Mengambil model tabel yang sedang digunakan.
        DefaultTableModel model = (DefaultTableModel) tblGuru.getModel();

        // Mengosongkan tabel sebelum mengisi data terbaru.
        model.setRowCount(0);
// Memasukkan data guru ke dalam tabel.
        for (modelGuru data : daftar) {
            model.addRow(new Object[]{
                data.getIdGuru(),
                data.getNama(),
                data.getNamaKelas() == null ? "-" : data.getNamaKelas(),
                data.getTelepon(),
                data.getStatus(),
                null
            });

        }
// Mengambil daftar wali kelas yang tersedia untuk filter.
        TreeSet<String> daftarWaliKelas = new TreeSet<>();

        for (modelGuru data : daftar) {
            if (data.getNamaKelas() != null
                    && !data.getNamaKelas().isEmpty()) {
                daftarWaliKelas.add(data.getNamaKelas());
            }
        }

// Memperbarui pilihan ComboBox wali kelas.
        String pilihanWali = (String) jComboBox2.getSelectedItem();

        jComboBox2.removeAllItems();
        jComboBox2.addItem("Semua Wali Kelas");
        jComboBox2.addItem("Tanpa Wali Kelas");

        for (String namaKelas : daftarWaliKelas) {
            jComboBox2.addItem(namaKelas);
        }

        jComboBox2.setSelectedItem(pilihanWali == null
                ? "Semua Wali Kelas" : pilihanWali);

// Memperbarui hasil penyaringan.
        terapkanFilter();
        // Menghitung jumlah seluruh guru, guru aktif, dan wali kelas.
        int totalGuru = daftar.size();
        int totalAktif = 0;
        int totalWaliKelas = 0;

        for (modelGuru data : daftar) {

            // Menghitung guru dengan status aktif.
            if ("AKTIF".equalsIgnoreCase(data.getStatus())) {
                totalAktif++;
            }

            // Menghitung guru yang sudah menjadi wali kelas.
            if (data.getNamaKelas() != null
                    && !data.getNamaKelas().isEmpty()) {
                totalWaliKelas++;
            }
        }

// Memperbarui angka pada kartu statistik.
        jLabel9.setText(String.valueOf(totalGuru));
        jLabel13.setText(String.valueOf(totalAktif));
        jLabel17.setText(String.valueOf(totalWaliKelas));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        tcari = new javax.swing.JTextField();
        jPanel22 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jPanel23 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGuru = new javax.swing.JTable();

        setMaximumSize(new java.awt.Dimension(1060, 648));
        setMinimumSize(new java.awt.Dimension(1060, 648));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 48, 1, 48));
        jPanel1.setMaximumSize(new java.awt.Dimension(1060, 96));
        jPanel1.setMinimumSize(new java.awt.Dimension(1060, 96));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel8.setMinimumSize(new java.awt.Dimension(136, 96));
        jPanel8.setPreferredSize(new java.awt.Dimension(136, 96));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jLabel1.setMaximumSize(new java.awt.Dimension(37, 27));
        jLabel1.setMinimumSize(new java.awt.Dimension(37, 27));
        jLabel1.setPreferredSize(new java.awt.Dimension(37, 27));
        jPanel8.add(jLabel1, java.awt.BorderLayout.PAGE_END);

        jLabel2.setMaximumSize(new java.awt.Dimension(37, 33));
        jLabel2.setMinimumSize(new java.awt.Dimension(37, 33));
        jLabel2.setPreferredSize(new java.awt.Dimension(37, 33));
        jPanel8.add(jLabel2, java.awt.BorderLayout.PAGE_START);

        jButton2.setBackground(new java.awt.Color(1, 87, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/tambahSantri.png"))); // NOI18N
        jButton2.setText("Tambah Guru");
        jButton2.setIconTextGap(10);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel8.add(jButton2, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jPanel9.setLayout(new java.awt.BorderLayout());

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/DataGuru.png"))); // NOI18N
        jPanel9.add(jLabel4, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel9, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 48, 1, 1));
        jPanel2.setMaximumSize(new java.awt.Dimension(1060, 80));
        jPanel2.setMinimumSize(new java.awt.Dimension(1060, 80));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(107, 114, 128));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Keterangan Data Guru.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel3)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel3.setMaximumSize(new java.awt.Dimension(48, 472));
        jPanel3.setMinimumSize(new java.awt.Dimension(48, 472));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 48, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 472, Short.MAX_VALUE)
        );

        add(jPanel3, java.awt.BorderLayout.LINE_END);

        jPanel4.setMaximumSize(new java.awt.Dimension(48, 472));
        jPanel4.setMinimumSize(new java.awt.Dimension(48, 472));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 48, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 472, Short.MAX_VALUE)
        );

        add(jPanel4, java.awt.BorderLayout.LINE_START);

        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setMinimumSize(new java.awt.Dimension(964, 100));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jLabel5.setMaximumSize(new java.awt.Dimension(37, 14));
        jLabel5.setMinimumSize(new java.awt.Dimension(37, 14));
        jLabel5.setPreferredSize(new java.awt.Dimension(37, 14));
        jPanel6.add(jLabel5, java.awt.BorderLayout.PAGE_END);

        jPanel10.setLayout(new java.awt.GridLayout(1, 3, 12, 0));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(7, 15, 7, 15));
        jPanel11.setMinimumSize(new java.awt.Dimension(312, 86));
        jPanel11.setLayout(new java.awt.BorderLayout());

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/totalGuru.png"))); // NOI18N
        jPanel11.add(jLabel6, java.awt.BorderLayout.LINE_END);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.BorderLayout());

        jLabel7.setForeground(new java.awt.Color(107, 114, 128));
        jLabel7.setText("Data Guru");
        jLabel7.setMaximumSize(new java.awt.Dimension(82, 16));
        jLabel7.setMinimumSize(new java.awt.Dimension(82, 16));
        jLabel7.setPreferredSize(new java.awt.Dimension(82, 16));
        jPanel12.add(jLabel7, java.awt.BorderLayout.PAGE_START);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(107, 114, 128));
        jLabel8.setText("Guru terdaftar");
        jPanel12.add(jLabel8, java.awt.BorderLayout.PAGE_END);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        jLabel9.setText("14");
        jLabel9.setMaximumSize(new java.awt.Dimension(82, 37));
        jLabel9.setMinimumSize(new java.awt.Dimension(82, 37));
        jLabel9.setPreferredSize(new java.awt.Dimension(82, 37));
        jPanel12.add(jLabel9, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel11);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(7, 15, 7, 15));
        jPanel13.setMinimumSize(new java.awt.Dimension(312, 86));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Guru Aktif.png"))); // NOI18N
        jPanel13.add(jLabel10, java.awt.BorderLayout.LINE_END);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setLayout(new java.awt.BorderLayout());

        jLabel11.setForeground(new java.awt.Color(107, 114, 128));
        jLabel11.setText("Guru Aktif");
        jLabel11.setMaximumSize(new java.awt.Dimension(82, 16));
        jLabel11.setMinimumSize(new java.awt.Dimension(82, 16));
        jLabel11.setPreferredSize(new java.awt.Dimension(82, 16));
        jPanel14.add(jLabel11, java.awt.BorderLayout.PAGE_START);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(107, 114, 128));
        jLabel12.setText("Aktif Mengajar");
        jPanel14.add(jLabel12, java.awt.BorderLayout.PAGE_END);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        jLabel13.setText("12");
        jLabel13.setMaximumSize(new java.awt.Dimension(82, 37));
        jLabel13.setMinimumSize(new java.awt.Dimension(82, 37));
        jLabel13.setPreferredSize(new java.awt.Dimension(82, 37));
        jPanel14.add(jLabel13, java.awt.BorderLayout.CENTER);

        jPanel13.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel13);

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createEmptyBorder(7, 15, 7, 15));
        jPanel15.setMinimumSize(new java.awt.Dimension(312, 86));
        jPanel15.setLayout(new java.awt.BorderLayout());

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Wali Kelas.png"))); // NOI18N
        jPanel15.add(jLabel14, java.awt.BorderLayout.LINE_END);

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setLayout(new java.awt.BorderLayout());

        jLabel15.setForeground(new java.awt.Color(107, 114, 128));
        jLabel15.setText("Wali Kelas");
        jLabel15.setMaximumSize(new java.awt.Dimension(82, 16));
        jLabel15.setMinimumSize(new java.awt.Dimension(82, 16));
        jLabel15.setPreferredSize(new java.awt.Dimension(82, 16));
        jPanel16.add(jLabel15, java.awt.BorderLayout.PAGE_START);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(107, 114, 128));
        jLabel16.setText("Penanggung Jawab Kelas");
        jPanel16.add(jLabel16, java.awt.BorderLayout.PAGE_END);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        jLabel17.setText("12");
        jLabel17.setMaximumSize(new java.awt.Dimension(82, 37));
        jLabel17.setMinimumSize(new java.awt.Dimension(82, 37));
        jLabel17.setPreferredSize(new java.awt.Dimension(82, 37));
        jPanel16.add(jLabel17, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel16, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel15);

        jPanel6.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel6, java.awt.BorderLayout.PAGE_START);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 16, 16, 16));
        jPanel17.setLayout(new java.awt.BorderLayout());

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setPreferredSize(new java.awt.Dimension(964, 70));
        jPanel18.setLayout(new java.awt.BorderLayout());

        jLabel18.setBackground(new java.awt.Color(255, 255, 255));
        jLabel18.setMaximumSize(new java.awt.Dimension(964, 16));
        jLabel18.setMinimumSize(new java.awt.Dimension(964, 16));
        jLabel18.setName(""); // NOI18N
        jLabel18.setPreferredSize(new java.awt.Dimension(16, 16));
        jPanel18.add(jLabel18, java.awt.BorderLayout.PAGE_END);

        jLabel19.setBackground(new java.awt.Color(255, 255, 255));
        jLabel19.setMaximumSize(new java.awt.Dimension(964, 17));
        jLabel19.setMinimumSize(new java.awt.Dimension(964, 17));
        jLabel19.setPreferredSize(new java.awt.Dimension(37, 17));
        jPanel18.add(jLabel19, java.awt.BorderLayout.PAGE_START);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setMinimumSize(new java.awt.Dimension(964, 37));
        jPanel19.setLayout(new java.awt.BorderLayout());

        jPanel20.setMinimumSize(new java.awt.Dimension(655, 37));
        jPanel20.setPreferredSize(new java.awt.Dimension(655, 37));
        jPanel20.setLayout(new java.awt.BorderLayout());

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel21.setMinimumSize(new java.awt.Dimension(320, 37));
        jPanel21.setPreferredSize(new java.awt.Dimension(320, 37));
        jPanel21.setLayout(new java.awt.BorderLayout());

        jLabel20.setBackground(new java.awt.Color(255, 255, 255));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/cari.png"))); // NOI18N
        jLabel20.setMaximumSize(new java.awt.Dimension(30, 16));
        jLabel20.setMinimumSize(new java.awt.Dimension(30, 16));
        jLabel20.setPreferredSize(new java.awt.Dimension(30, 16));
        jPanel21.add(jLabel20, java.awt.BorderLayout.LINE_START);

        tcari.setEditable(false);
        tcari.setBackground(new java.awt.Color(255, 255, 255));
        tcari.setForeground(new java.awt.Color(107, 114, 128));
        tcari.setText("Cari nama atau NIS santri");
        tcari.setBorder(null);
        tcari.addActionListener(this::tcariActionPerformed);
        jPanel21.add(tcari, java.awt.BorderLayout.CENTER);

        jPanel20.add(jPanel21, java.awt.BorderLayout.LINE_START);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setPreferredSize(new java.awt.Dimension(155, 37));
        jPanel22.setLayout(new java.awt.BorderLayout());

        jLabel21.setBackground(new java.awt.Color(255, 255, 255));
        jLabel21.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel21.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel21.setPreferredSize(new java.awt.Dimension(13, 16));
        jPanel22.add(jLabel21, java.awt.BorderLayout.LINE_END);

        jLabel22.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel22.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel22.setPreferredSize(new java.awt.Dimension(13, 16));
        jPanel22.add(jLabel22, java.awt.BorderLayout.LINE_START);

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel22.add(jComboBox2, java.awt.BorderLayout.CENTER);

        jPanel20.add(jPanel22, java.awt.BorderLayout.CENTER);

        jPanel23.setPreferredSize(new java.awt.Dimension(155, 37));
        jPanel23.setLayout(new java.awt.BorderLayout());

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel23.add(jComboBox1, java.awt.BorderLayout.CENTER);

        jPanel20.add(jPanel23, java.awt.BorderLayout.LINE_END);

        jPanel19.add(jPanel20, java.awt.BorderLayout.LINE_START);

        jPanel18.add(jPanel19, java.awt.BorderLayout.CENTER);

        jPanel17.add(jPanel18, java.awt.BorderLayout.PAGE_START);

        jPanel7.setLayout(new java.awt.BorderLayout());

        tblGuru.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblGuru);

        jPanel7.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel17.add(jPanel7, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel17, java.awt.BorderLayout.CENTER);

        add(jPanel5, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tcariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tcariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tcariActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        PopUpTambahGuru popup = new PopUpTambahGuru(
                (java.awt.Frame) javax.swing.SwingUtilities
                        .getWindowAncestor(this),
                true
        );

        controller.tampilDaftarKelas(popup);

        popup.setLocationRelativeTo(this);
        popup.setVisible(true);

        if (popup.isDisimpan()) {
            controller.simpanGuru(popup);
        }
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblGuru;
    private javax.swing.JTextField tcari;
    // End of variables declaration//GEN-END:variables
}
