/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package popUp;

import models.modelSantri;
import java.util.List;
import java.util.Date;
import java.sql.SQLException;
import java.io.File;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import util.CircularImageIcon;
import util.PemilihFoto;

/**
 *
 * @author HP 14s Ryzen
 */
public class PopUpEditSantri extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PopUpEditSantri.class.getName());
    private String idSantri, fotoLama;
    private java.io.File fileFotoDipilih;
    private boolean disimpan = false;

    /**
     * Creates new form PopUpTambahSantri
     */
    public PopUpEditSantri(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        // Mengatur pilihan jenis kelamin
        tJenisKelamin.removeAllItems();
        tJenisKelamin.addItem("Laki-laki");
        tJenisKelamin.addItem("Perempuan");

        // Mengatur pilihan status
        cStatus.removeAllItems();
        cStatus.addItem("AKTIF");
        cStatus.addItem("NONAKTIF");

        // Menghubungkan tombol
        btnBatal.addActionListener(e -> dispose());
    }

    public String getIdSantri() {
        return idSantri;
    }

    public String getNis() {
        return tNIS.getText().trim();
    }

    public String getNama() {
        return tNama.getText().trim();
    }

    public String getKelas() {
        return cKelas.getSelectedItem() == null
                ? "" : cKelas.getSelectedItem().toString();
    }

    public String getJenisKelamin() {
        return tJenisKelamin.getSelectedIndex() == 0 ? "L" : "P";
    }

    public String getStatus() {
        return cStatus.getSelectedItem() == null
                ? "" : cStatus.getSelectedItem().toString();
    }

    public String getTempatLahir() {
        return cTempatLahir.getText().trim();
    }

    public java.sql.Date getTanggalLahir() {
        return dtanggalLahir.getDate() == null ? null
                : new java.sql.Date(dtanggalLahir.getDate().getTime());
    }

    public String getNamaAyah() {
        return tNamaAyah.getText().trim();
    }

    public String getNamaIbu() {
        return tNamaIbu.getText().trim();
    }

    public String getNamaWali() {
        return tNamaWali.getText().trim();
    }

    public String getNoHpWali() {
        return tNomorTelpon.getText().trim();
    }

    public String getAlamat() {
        return tAlamat.getText().trim();
    }

    public java.sql.Date getTanggalMasuk() {
        return dTanggalMasuk.getDate() == null ? null
                : new java.sql.Date(dTanggalMasuk.getDate().getTime());
    }

    public String getFotoLama() {
        return fotoLama;
    }

// Mengambil file foto baru yang dipilih
    public java.io.File getFileFotoDipilih() {
        return fileFotoDipilih;
    }

    public boolean isDisimpan() {
        return disimpan;
    }
// Mengisi form dengan data santri yang akan diedit

    public void isiDataSantri(modelSantri data, List<String> daftarKelas) {

        idSantri = data.getIdSantri();
        fotoLama = data.getFoto();

         // Menampilkan foto lama santri
    PemilihFoto.tampilkanFoto(this, fotoLama, jLabel2);
    
        tNIS.setText(data.getNis());
        tNama.setText(data.getNama());

        cKelas.removeAllItems();
        for (String kelas : daftarKelas) {
            cKelas.addItem(kelas);
        }
        cKelas.setSelectedItem(data.getNamaKelas());

        tJenisKelamin.setSelectedIndex(
                "P".equals(data.getJenisKelamin()) ? 1 : 0
        );

        cStatus.setSelectedItem(data.getStatus());

        cTempatLahir.setText(data.getTempatLahir());
        tNamaAyah.setText(data.getNamaAyah());
        tNamaIbu.setText(data.getNamaIbu());
        tNamaWali.setText(data.getNamaWali());
        tNomorTelpon.setText(data.getNoHpWali());
        tAlamat.setText(data.getAlamat());

        if (data.getTanggalLahir() != null) {
            dtanggalLahir.setDate(
                    new Date(data.getTanggalLahir().getTime())
            );
        }

        if (data.getTanggalMasuk() != null) {
            dTanggalMasuk.setDate(
                    new Date(data.getTanggalMasuk().getTime())
            );
        }
    }

    private void simpanForm() {

        if (getNis().isEmpty()
                || getNama().isEmpty()
                || getKelas().isEmpty()
                || getJenisKelamin().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "NIS, nama, kelas, dan jenis kelamin wajib diisi."
            );
            return;
        }

        disimpan = true;
        dispose();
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
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        btnUbah = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        tNIS = new javax.swing.JTextField();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        tNama = new javax.swing.JTextField();
        jPanel16 = new javax.swing.JPanel();
        jPanel36 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        cKelas = new javax.swing.JComboBox<>();
        jPanel37 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        cStatus = new javax.swing.JComboBox<>();
        jPanel19 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        tJenisKelamin = new javax.swing.JComboBox<>();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jPanel24 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        cTempatLahir = new javax.swing.JTextField();
        jPanel25 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        jPanel27 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        dtanggalLahir = new com.toedter.calendar.JDateChooser();
        jPanel28 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        tNamaAyah = new javax.swing.JTextField();
        jPanel29 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        tNamaIbu = new javax.swing.JTextField();
        jPanel30 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        tNamaWali = new javax.swing.JTextField();
        jPanel31 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        tNomorTelpon = new javax.swing.JTextField();
        jPanel32 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tAlamat = new javax.swing.JTextArea();
        jPanel33 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        dTanggalMasuk = new com.toedter.calendar.JDateChooser();
        jPanel34 = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 10, 20));
        jPanel1.setMinimumSize(new java.awt.Dimension(637, 648));
        jPanel1.setPreferredSize(new java.awt.Dimension(637, 648));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setMinimumSize(new java.awt.Dimension(600, 100));
        jPanel2.setPreferredSize(new java.awt.Dimension(600, 100));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Edit Santri.png"))); // NOI18N
        jPanel2.add(jLabel1, java.awt.BorderLayout.LINE_START);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/x.png"))); // NOI18N
        jPanel2.add(jLabel4, java.awt.BorderLayout.LINE_END);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setLayout(new java.awt.GridLayout(8, 2, 15, 0));

        jPanel4.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel4.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel5.setMinimumSize(new java.awt.Dimension(60, 60));
        jPanel5.setPreferredSize(new java.awt.Dimension(60, 60));
        jPanel5.setLayout(new java.awt.CardLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/TambahFoto.png"))); // NOI18N
        jPanel5.add(jLabel2, "card2");

        jPanel4.add(jPanel5, java.awt.BorderLayout.LINE_START);

        btnUbah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/upload - Copy.png"))); // NOI18N
        btnUbah.setText("Ubah Foto");
        btnUbah.setPreferredSize(new java.awt.Dimension(126, 36));
        btnUbah.addActionListener(this::btnUbahActionPerformed);

        jLabel3.setForeground(new java.awt.Color(107, 114, 128));
        jLabel3.setText("JPG atau PNG. Maksimal 2 MB.");
        jLabel3.setMaximumSize(new java.awt.Dimension(37, 13));
        jLabel3.setMinimumSize(new java.awt.Dimension(37, 13));
        jLabel3.setPreferredSize(new java.awt.Dimension(37, 13));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel4.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel4);

        jPanel7.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel7.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel7.setLayout(new java.awt.BorderLayout());

        jPanel8.setLayout(new java.awt.CardLayout());
        jPanel7.add(jPanel8, java.awt.BorderLayout.LINE_START);

        jPanel9.setLayout(new java.awt.BorderLayout());
        jPanel7.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel7);

        jPanel10.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel10.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel11.setLayout(new java.awt.CardLayout());
        jPanel10.add(jPanel11, java.awt.BorderLayout.LINE_START);

        jPanel12.setLayout(new java.awt.BorderLayout());

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel5.setText("NIS *");
        jLabel5.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel5.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel5.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel12.add(jLabel5, java.awt.BorderLayout.PAGE_START);
        jPanel12.add(tNIS, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel10);

        jPanel13.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel13.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel14.setLayout(new java.awt.CardLayout());
        jPanel13.add(jPanel14, java.awt.BorderLayout.LINE_START);

        jPanel15.setLayout(new java.awt.BorderLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel6.setText("Nama Lengkap *");
        jLabel6.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel6.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel6.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel15.add(jLabel6, java.awt.BorderLayout.PAGE_START);
        jPanel15.add(tNama, java.awt.BorderLayout.CENTER);

        jPanel13.add(jPanel15, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel13);

        jPanel16.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel16.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel16.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        jPanel36.setLayout(new java.awt.BorderLayout());

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel17.setText("Kelas *");
        jLabel17.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel17.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel17.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel36.add(jLabel17, java.awt.BorderLayout.PAGE_START);

        cKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel36.add(cKelas, java.awt.BorderLayout.CENTER);

        jPanel16.add(jPanel36);

        jPanel37.setLayout(new java.awt.BorderLayout());

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel18.setText("Status");
        jLabel18.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel18.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel18.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel37.add(jLabel18, java.awt.BorderLayout.PAGE_START);

        cStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel37.add(cStatus, java.awt.BorderLayout.CENTER);

        jPanel16.add(jPanel37);

        jPanel3.add(jPanel16);

        jPanel19.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel19.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel19.setLayout(new java.awt.BorderLayout());

        jPanel20.setLayout(new java.awt.CardLayout());
        jPanel19.add(jPanel20, java.awt.BorderLayout.LINE_START);

        jPanel21.setLayout(new java.awt.BorderLayout());

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel8.setText("Jenis Kelamin *");
        jLabel8.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel8.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel8.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel21.add(jLabel8, java.awt.BorderLayout.PAGE_START);

        tJenisKelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel21.add(tJenisKelamin, java.awt.BorderLayout.CENTER);

        jPanel19.add(jPanel21, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel19);

        jPanel22.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel22.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel22.setLayout(new java.awt.BorderLayout());

        jPanel23.setLayout(new java.awt.CardLayout());
        jPanel22.add(jPanel23, java.awt.BorderLayout.LINE_START);

        jPanel24.setLayout(new java.awt.BorderLayout());

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel9.setText("Tempat Lahir");
        jLabel9.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel9.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel9.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel24.add(jLabel9, java.awt.BorderLayout.PAGE_START);
        jPanel24.add(cTempatLahir, java.awt.BorderLayout.CENTER);

        jPanel22.add(jPanel24, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel22);

        jPanel25.setMinimumSize(new java.awt.Dimension(100, 63));
        jPanel25.setPreferredSize(new java.awt.Dimension(600, 63));
        jPanel25.setLayout(new java.awt.BorderLayout());

        jPanel26.setLayout(new java.awt.CardLayout());
        jPanel25.add(jPanel26, java.awt.BorderLayout.LINE_START);

        jPanel27.setLayout(new java.awt.BorderLayout());

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel10.setText("Tanggal Lahir");
        jLabel10.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel10.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel10.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel27.add(jLabel10, java.awt.BorderLayout.PAGE_START);
        jPanel27.add(dtanggalLahir, java.awt.BorderLayout.CENTER);

        jPanel25.add(jPanel27, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel25);

        jPanel28.setLayout(new java.awt.BorderLayout());

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel11.setText("Nama Ayah");
        jLabel11.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel11.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel11.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel28.add(jLabel11, java.awt.BorderLayout.PAGE_START);
        jPanel28.add(tNamaAyah, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel28);

        jPanel29.setLayout(new java.awt.BorderLayout());

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel12.setText("Nama Ibu");
        jLabel12.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel12.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel12.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel29.add(jLabel12, java.awt.BorderLayout.PAGE_START);
        jPanel29.add(tNamaIbu, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel29);

        jPanel30.setLayout(new java.awt.BorderLayout());

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel13.setText("Nama Wali");
        jLabel13.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel13.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel13.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel30.add(jLabel13, java.awt.BorderLayout.PAGE_START);
        jPanel30.add(tNamaWali, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel30);

        jPanel31.setLayout(new java.awt.BorderLayout());

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel14.setText("Nomor Telpon Wali");
        jLabel14.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel14.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel14.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel31.add(jLabel14, java.awt.BorderLayout.PAGE_START);
        jPanel31.add(tNomorTelpon, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel31);

        jPanel32.setLayout(new java.awt.BorderLayout());

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel15.setText("Alamat");
        jLabel15.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel15.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel15.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel32.add(jLabel15, java.awt.BorderLayout.PAGE_START);

        tAlamat.setColumns(20);
        tAlamat.setRows(5);
        jScrollPane1.setViewportView(tAlamat);

        jPanel32.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel32);

        jPanel33.setLayout(new java.awt.BorderLayout());

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel16.setText("Tanggal Masuk");
        jLabel16.setMaximumSize(new java.awt.Dimension(31, 23));
        jLabel16.setMinimumSize(new java.awt.Dimension(31, 23));
        jLabel16.setPreferredSize(new java.awt.Dimension(31, 23));
        jPanel33.add(jLabel16, java.awt.BorderLayout.PAGE_START);
        jPanel33.add(dTanggalMasuk, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel33);

        jPanel34.setLayout(new java.awt.BorderLayout());
        jPanel3.add(jPanel34);

        btnSimpan.setBackground(new java.awt.Color(1, 87, 51));
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/save.png"))); // NOI18N
        btnSimpan.setText("Simpan Perubahan");
        btnSimpan.setIconTextGap(10);
        btnSimpan.setPreferredSize(new java.awt.Dimension(133, 36));
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnBatal.setText("Batal");
        btnBatal.setPreferredSize(new java.awt.Dimension(133, 36));

        javax.swing.GroupLayout jPanel35Layout = new javax.swing.GroupLayout(jPanel35);
        jPanel35.setLayout(jPanel35Layout);
        jPanel35Layout.setHorizontalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel35Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel35Layout.setVerticalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel35Layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        jPanel3.add(jPanel35);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // TODO add your handling code here:
        // Memilih foto dan menampilkan preview
        File foto = PemilihFoto.pilihFoto(this, jLabel2);

        if (foto != null) {
            fileFotoDipilih = foto;
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
       // Memvalidasi dan menyimpan status form
    simpanForm();
    }//GEN-LAST:event_btnSimpanActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                PopUpEditSantri dialog = new PopUpEditSantri(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cKelas;
    private javax.swing.JComboBox<String> cStatus;
    private javax.swing.JTextField cTempatLahir;
    private com.toedter.calendar.JDateChooser dTanggalMasuk;
    private com.toedter.calendar.JDateChooser dtanggalLahir;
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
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
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea tAlamat;
    private javax.swing.JComboBox<String> tJenisKelamin;
    private javax.swing.JTextField tNIS;
    private javax.swing.JTextField tNama;
    private javax.swing.JTextField tNamaAyah;
    private javax.swing.JTextField tNamaIbu;
    private javax.swing.JTextField tNamaWali;
    private javax.swing.JTextField tNomorTelpon;
    // End of variables declaration//GEN-END:variables
}
