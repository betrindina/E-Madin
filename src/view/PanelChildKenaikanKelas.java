/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

// Mengimpor model untuk mengambil data dari database
import models.modelPeriodeAjaran;
import models.modelKelas;
import models.modelAnggotaKelas;
import java.util.List;
// Mengimpor model dan komponen tabel
import models.modelSantri;
import javax.swing.table.DefaultTableModel;
import util.TableStyle;
import java.util.List;

public class PanelChildKenaikanKelas extends javax.swing.JPanel {

    // Menyimpan aksi untuk kembali ke panel riwayat
    private Runnable aksiKembaliRiwayat;
    // Membuat objek model untuk mengakses data periode dan kelas
    private modelPeriodeAjaran modelPeriode = new modelPeriodeAjaran();
    private modelKelas modelKelas = new modelKelas();
    private modelAnggotaKelas modelAnggota = new modelAnggotaKelas();
    // Menyimpan model tabel kenaikan kelas
    private DefaultTableModel modelTabel;
// Menyimpan objek panel konfirmasi agar bisa digunakan oleh event lain
    private PanelChildKonfirmasi panelKonfirmasi;

    public PanelChildKenaikanKelas() {
        this(null);
    }
// Timer untuk menjalankan animasi panel ringkasan
    private javax.swing.Timer timerAnimasi;

// Menyimpan lebar panel ringkasan saat animasi berjalan
    private int lebarRingkasan = 0;
// Menentukan lebar maksimal panel ringkasan
    private final int LEBAR_MAKSIMAL = 350;

// Constructor dengan aksi kembali ke riwayat
    public PanelChildKenaikanKelas(Runnable aksiKembaliRiwayat) {
        initComponents();
        // Mengisi dropdown periode dan kelas tujuan
        tampilPeriode();
        
        tampilPeriodeTujuan();
        tampilKelasTujuan();
        // Mengatur model dan desain tabel
        aturModelTabel();


        // Memperbarui kelas asal ketika periode berubah
        cPeriodeAjaran.addActionListener(e -> tampilKelasAsal());
// Memperbarui kelas tujuan ketika periode tujuan berubah
cPeriodeTujuan.addActionListener(e -> tampilKelasTujuan());
        // Menampilkan santri ketika kelas asal berubah
        cAsalKelas.addActionListener(e -> tampilSantri());

        // Memperbarui jumlah ketika checkbox berubah
        modelTabel.addTableModelListener(e -> {
            if (e.getColumn() == 4 || e.getColumn() == javax.swing.event.TableModelEvent.ALL_COLUMNS) {
                perbaruiJumlahPilihan();
            }
        });

        // Memperbarui daftar kelas asal saat periode berubah
        cPeriodeAjaran.addActionListener(e -> tampilKelasAsal());
        // Membuat objek panel konfirmasi
        panelKonfirmasi = new PanelChildKonfirmasi();

// Mengatur panel ringkasan sebagai wadah panel konfirmasi
        panelRingkasan.setLayout(new java.awt.BorderLayout());

// Memasukkan panel konfirmasi ke dalam panel ringkasan
        panelRingkasan.add(panelKonfirmasi, java.awt.BorderLayout.CENTER);

// Mengatur aksi tombol Batal agar panel ringkasan menutup
        panelKonfirmasi.setAksiBatal(() -> animasiPanelRingkasan(false));

// Memperbarui tampilan panel
        panelRingkasan.revalidate();
        panelRingkasan.repaint();
// Mengatur kondisi awal panel ringkasan agar tersembunyi
        aturPanelRingkasan();
// Menutup panel ringkasan ketika tombol Kembali diklik
        btnKembali.addActionListener(e -> animasiPanelRingkasan(false));
        // Menyimpan aksi navigasi dari panel utama
        this.aksiKembaliRiwayat = aksiKembaliRiwayat;

        // Mengatur aksi klik pada tulisan Kembali ke Riwayat
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (PanelChildKenaikanKelas.this.aksiKembaliRiwayat != null) {
                    PanelChildKenaikanKelas.this.aksiKembaliRiwayat.run();
                }
            }
        });

        // Mengatur aksi tombol Kembali
        btnKembali.addActionListener(e -> {
            if (this.aksiKembaliRiwayat != null) {
                this.aksiKembaliRiwayat.run();
            }
        });
    }

    // Mengatur kolom tabel santri untuk proses kenaikan kelas
    private void aturModelTabel() {

        modelTabel = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID Santri",
                    "NIS",
                    "Nama Santri",
                    "Jenis Kelamin",
                    "Pilih"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Hanya kolom checkbox yang bisa diubah
                return column == 4;
            }

            @Override
            public Class<?> getColumnClass(int column) {
                // Menentukan tipe data checkbox
                return column == 4 ? Boolean.class : String.class;
            }
        };

        tblKenaikan.setModel(modelTabel);

        // Mengatur desain tabel
        TableStyle.aturTabel(tblKenaikan);

        // Menyembunyikan kolom ID santri
        tblKenaikan.getColumnModel().getColumn(0).setMinWidth(0);
        tblKenaikan.getColumnModel().getColumn(0).setMaxWidth(0);
        tblKenaikan.getColumnModel().getColumn(0).setPreferredWidth(0);
    }

    // Menampilkan santri berdasarkan periode dan kelas asal
    private void tampilSantri() {

        // Mengosongkan tabel sebelum menampilkan data baru
        modelTabel.setRowCount(0);

        String namaPeriode = (String) cPeriodeAjaran.getSelectedItem();
        String namaKelas = (String) cAsalKelas.getSelectedItem();

        // Memastikan periode dan kelas sudah dipilih
        if (namaPeriode == null || namaKelas == null
                || namaPeriode.equals("-- Pilih Periode --")
                || namaKelas.equals("-- Pilih Kelas Asal --")) {
            return;
        }

        // Mengambil ID periode dan kelas berdasarkan periode
String idPeriode = modelPeriode.cariIdPeriode(namaPeriode);

String idKelas = modelAnggota.cariIdKelasBerdasarkanPeriode(
        idPeriode, namaKelas
);

        // Menampilkan hasil pengecekan di Output NetBeans
System.out.println("Periode: " + namaPeriode);
System.out.println("ID Periode: " + idPeriode);
System.out.println("Kelas Asal: " + namaKelas);
System.out.println("ID Kelas: " + idKelas);
        if (idPeriode == null || idKelas == null) {
            return;
        }

        // Mengambil data santri dari model
        List<modelSantri> daftar
                = modelAnggota.tampilSantriBerdasarkanPeriodeDanKelas(
                        idPeriode, idKelas
                );

        // Memasukkan data santri ke dalam tabel
        for (modelSantri santri : daftar) {
            String jenisKelamin = santri.getJenisKelamin().equals("P")
                    ? "Perempuan" : "Laki-laki";

            modelTabel.addRow(new Object[]{
                santri.getIdSantri(),
                santri.getNis(),
                santri.getNama(),
                jenisKelamin,
                false
            });
        }

        // Memperbarui jumlah santri yang ditampilkan
        perbaruiJumlahPilihan();
    }

    // Memperbarui jumlah santri yang dicentang
    private void perbaruiJumlahPilihan() {
        int jumlahDipilih = 0;

        for (int i = 0; i < modelTabel.getRowCount(); i++) {
            Boolean dipilih = (Boolean) modelTabel.getValueAt(i, 4);

            if (Boolean.TRUE.equals(dipilih)) {
                jumlahDipilih++;
            }
        }

        jLabel2.setText(
                jumlahDipilih + " dari " + modelTabel.getRowCount()
                + " santri dipilih"
        );
    }

// Mengatur kondisi awal panel ringkasan
    private void aturPanelRingkasan() {
        panelRingkasan.setPreferredSize(new java.awt.Dimension(0, 0));
        panelRingkasan.setMinimumSize(new java.awt.Dimension(0, 0));
        panelRingkasan.setBackground(java.awt.Color.WHITE);

        // Memperbarui tampilan setelah ukuran awal diatur
        jPanel6.revalidate();
        jPanel6.repaint();
    }

// Menjalankan animasi membuka atau menutup panel ringkasan
    private void animasiPanelRingkasan(boolean buka) {

        // Menghentikan animasi sebelumnya jika masih berjalan
        if (timerAnimasi != null && timerAnimasi.isRunning()) {
            timerAnimasi.stop();
        }

        // Menentukan arah perubahan lebar panel
        int tujuan = buka ? LEBAR_MAKSIMAL : 0;

        // Menjalankan animasi secara bertahap
        timerAnimasi = new javax.swing.Timer(5, e -> {

            // Menambah atau mengurangi lebar panel
            if (lebarRingkasan < tujuan) {
                lebarRingkasan = Math.min(lebarRingkasan + 15, tujuan);
            } else if (lebarRingkasan > tujuan) {
                lebarRingkasan = Math.max(lebarRingkasan - 15, tujuan);
            }

            // Memperbarui ukuran panel ringkasan
            panelRingkasan.setPreferredSize(
                    new java.awt.Dimension(lebarRingkasan, 0)
            );

            // Memperbarui layout agar tabel ikut menyesuaikan ruang
            jPanel6.revalidate();
            jPanel6.repaint();

            // Menghentikan timer ketika ukuran sudah tercapai
            if (lebarRingkasan == tujuan) {
                timerAnimasi.stop();
            }
        });

        timerAnimasi.start();
    }

    // Mengisi dropdown periode ajaran
    private void tampilPeriode() {
        cPeriodeAjaran.removeAllItems();
        cPeriodeAjaran.addItem("-- Pilih Periode --");

        // Mengambil seluruh periode dari database
        List<modelPeriodeAjaran> daftar = modelPeriode.tampilSemua();

        for (modelPeriodeAjaran periode : daftar) {
            cPeriodeAjaran.addItem(periode.getNamaPeriode());
        }
    }

  // Mengisi dropdown kelas tujuan berdasarkan periode tujuan
// Mengisi dropdown kelas tujuan
private void tampilKelasTujuan() {
    cTujuanKelas.removeAllItems();
    cTujuanKelas.addItem("-- Pilih Kelas Tujuan --");

    // Mengambil seluruh nama kelas aktif
    List<String> daftar = modelKelas.tampilNamaKelasAktif();

    for (String namaKelas : daftar) {
        cTujuanKelas.addItem(namaKelas);
    }
}

    // Mengisi dropdown kelas asal berdasarkan periode
    private void tampilKelasAsal() {
        cAsalKelas.removeAllItems();
        cAsalKelas.addItem("-- Pilih Kelas Asal --");

        // Mengambil periode yang dipilih
        String namaPeriode = (String) cPeriodeAjaran.getSelectedItem();

        if (namaPeriode == null || namaPeriode.equals("-- Pilih Periode --")) {
            return;
        }

        // Mencari ID periode
        String idPeriode = modelPeriode.cariIdPeriode(namaPeriode);

        if (idPeriode == null) {
            return;
        }

        // Mengambil kelas asal berdasarkan periode
        List<String> daftar = modelAnggota.tampilNamaKelasBerdasarkanPeriode(idPeriode);

        for (String namaKelas : daftar) {
            cAsalKelas.addItem(namaKelas);
        }
    }

    private void tampilPeriodeTujuan() {
        cPeriodeTujuan.removeAllItems();
        cPeriodeTujuan.addItem("-- Pilih Periode Tujuan --");

        List<modelPeriodeAjaran> daftar = modelPeriode.tampilSemua();

        for (modelPeriodeAjaran periode : daftar) {
            cPeriodeTujuan.addItem(periode.getNamaPeriode());
        }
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
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        panelRingkasan = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        btnLanjutkan = new javax.swing.JButton();
        jPanel19 = new javax.swing.JPanel();
        btnKembali = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        cPeriodeAjaran = new javax.swing.JComboBox<>();
        jPanel15 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        cAsalKelas = new javax.swing.JComboBox<>();
        jPanel12 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        cPeriodeTujuan = new javax.swing.JComboBox<>();
        jPanel24 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        cTujuanKelas = new javax.swing.JComboBox<>();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        tCari = new javax.swing.JTextField();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKenaikan = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1060, 450));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 20, 15, 20));
        jPanel1.setLayout(new java.awt.BorderLayout(0, 8));

        jPanel2.setPreferredSize(new java.awt.Dimension(1020, 17));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/← Kembali ke Riwayat.png"))); // NOI18N
        jPanel2.add(jLabel4, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 5, 0));
        jPanel3.setLayout(new java.awt.BorderLayout(0, 10));

        jPanel4.setPreferredSize(new java.awt.Dimension(1018, 50));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Judul Kenaikan Kelas.png"))); // NOI18N
        jPanel4.add(jLabel1, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new java.awt.BorderLayout());

        panelRingkasan.setMinimumSize(new java.awt.Dimension(0, 10));
        panelRingkasan.setPreferredSize(new java.awt.Dimension(0, 0));
        jPanel6.add(panelRingkasan, java.awt.BorderLayout.LINE_END);

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setLayout(new java.awt.BorderLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8));
        jPanel7.setPreferredSize(new java.awt.Dimension(1020, 47));
        jPanel7.setLayout(new java.awt.BorderLayout(8, 0));

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 1, 6, 1));
        jPanel16.setPreferredSize(new java.awt.Dimension(135, 37));
        jPanel16.setLayout(new java.awt.BorderLayout());

        jPanel18.setBackground(new java.awt.Color(230, 243, 233));
        jPanel18.setLayout(new java.awt.BorderLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(1, 87, 51));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("3 dari 24 santri dipilih");
        jPanel18.add(jLabel2, java.awt.BorderLayout.CENTER);

        jPanel16.add(jPanel18, java.awt.BorderLayout.CENTER);

        jPanel7.add(jPanel16, java.awt.BorderLayout.LINE_START);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setLayout(new java.awt.BorderLayout(5, 0));

        btnLanjutkan.setText("Lanjutkan");
        btnLanjutkan.addActionListener(this::btnLanjutkanActionPerformed);
        jPanel17.add(btnLanjutkan, java.awt.BorderLayout.LINE_END);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setLayout(new java.awt.BorderLayout());

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);
        jPanel19.add(btnKembali, java.awt.BorderLayout.LINE_END);

        jPanel17.add(jPanel19, java.awt.BorderLayout.CENTER);

        jPanel7.add(jPanel17, java.awt.BorderLayout.CENTER);

        jPanel21.add(jPanel7, java.awt.BorderLayout.PAGE_END);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 8, 0, 8));
        jPanel5.setPreferredSize(new java.awt.Dimension(1020, 44));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new java.awt.GridLayout(1, 5, 10, 0));

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(225, 233, 226)));
        jPanel13.setPreferredSize(new java.awt.Dimension(315, 34));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));
        jPanel10.setLayout(new java.awt.BorderLayout(5, 0));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Mini Calendar Icon.png"))); // NOI18N
        jPanel10.add(jLabel5, java.awt.BorderLayout.LINE_START);

        cPeriodeAjaran.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cPeriodeAjaran.setBorder(null);
        jPanel10.add(cPeriodeAjaran, java.awt.BorderLayout.CENTER);

        jPanel13.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel13);

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(225, 233, 226)));
        jPanel15.setLayout(new java.awt.BorderLayout(5, 0));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));
        jPanel11.setLayout(new java.awt.BorderLayout());

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Mini Icon Kelas.png"))); // NOI18N
        jPanel11.add(jLabel3, java.awt.BorderLayout.LINE_START);

        cAsalKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cAsalKelas.setBorder(null);
        jPanel11.add(cAsalKelas, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel11, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel15);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));
        jPanel12.setLayout(new java.awt.BorderLayout(5, 0));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Mini Calendar Icon.png"))); // NOI18N
        jPanel12.add(jLabel6, java.awt.BorderLayout.LINE_START);

        cPeriodeTujuan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cPeriodeTujuan.setBorder(null);
        jPanel12.add(cPeriodeTujuan, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel12);

        jPanel24.setBackground(new java.awt.Color(255, 255, 255));
        jPanel24.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));
        jPanel24.setLayout(new java.awt.BorderLayout());

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Mini Icon Kelas.png"))); // NOI18N
        jPanel24.add(jLabel8, java.awt.BorderLayout.LINE_START);

        cTujuanKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cTujuanKelas.setBorder(null);
        jPanel24.add(cTujuanKelas, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel24);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(225, 233, 226)));
        jPanel22.setPreferredSize(new java.awt.Dimension(315, 34));
        jPanel22.setLayout(new java.awt.BorderLayout());

        jPanel23.setBackground(new java.awt.Color(255, 255, 255));
        jPanel23.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));
        jPanel23.setLayout(new java.awt.BorderLayout(5, 0));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Mini cari kelas.png"))); // NOI18N
        jPanel23.add(jLabel7, java.awt.BorderLayout.LINE_START);

        tCari.setText("jTextField1");
        tCari.setBorder(null);
        jPanel23.add(tCari, java.awt.BorderLayout.CENTER);

        jPanel22.add(jPanel23, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel22);

        jPanel5.add(jPanel8, java.awt.BorderLayout.CENTER);

        jPanel21.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 2, 8));
        jPanel9.setLayout(new java.awt.BorderLayout());

        tblKenaikan.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblKenaikan);

        jPanel9.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel21.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel21, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLanjutkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLanjutkanActionPerformed
        // TODO add your handling code here:
      // Mengambil periode dan kelas yang dipilih
String periode = (String) cPeriodeAjaran.getSelectedItem();
String periodeTujuan = (String) cPeriodeTujuan.getSelectedItem();
String kelasAsal = (String) cAsalKelas.getSelectedItem();
String kelasTujuan = (String) cTujuanKelas.getSelectedItem();

        // Memastikan seluruh pilihan sudah ditentukan
        if (periode == null || periodeTujuan == null
                || kelasAsal == null || kelasTujuan == null
                || periode.equals("-- Pilih Periode --")
                || periodeTujuan.equals("-- Pilih Periode Tujuan --")
                || kelasAsal.equals("-- Pilih Kelas Asal --")
                || kelasTujuan.equals("-- Pilih Kelas Tujuan --")) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih periode, periode tujuan, kelas asal, dan kelas tujuan.",
                    "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Memastikan kelas asal dan tujuan tidak sama
        if (kelasAsal.equals(kelasTujuan)) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Kelas tujuan tidak boleh sama dengan kelas asal.",
                    "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Menghitung jumlah santri yang dicentang
        int jumlahSantri = 0;

        for (int i = 0; i < modelTabel.getRowCount(); i++) {
            Boolean dipilih = (Boolean) modelTabel.getValueAt(i, 4);

            if (Boolean.TRUE.equals(dipilih)) {
                jumlahSantri++;
            }
        }

        // Memastikan minimal satu santri dipilih
        if (jumlahSantri == 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Pilih minimal satu santri untuk melanjutkan.",
                    "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Menampilkan ringkasan pada panel konfirmasi
panelKonfirmasi.tampilkanRingkasan(
        periode,
        periodeTujuan,
        kelasAsal,
        kelasTujuan,
        jumlahSantri
);

        // Membuka panel ringkasan dengan animasi
        animasiPanelRingkasan(true);

    }//GEN-LAST:event_btnLanjutkanActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnKembaliActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnLanjutkan;
    private javax.swing.JComboBox<String> cAsalKelas;
    private javax.swing.JComboBox<String> cPeriodeAjaran;
    private javax.swing.JComboBox<String> cPeriodeTujuan;
    private javax.swing.JComboBox<String> cTujuanKelas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelRingkasan;
    private javax.swing.JTextField tCari;
    private javax.swing.JTable tblKenaikan;
    // End of variables declaration//GEN-END:variables
}
