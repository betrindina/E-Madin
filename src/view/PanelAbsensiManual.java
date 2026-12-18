/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.util.regex.Pattern;
import java.util.List;
import java.sql.Date;
import java.util.ArrayList;
import controller.controllerAbsensi;
import models.modelAbsensi;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.swing.JOptionPane;

public class PanelAbsensiManual extends javax.swing.JPanel {

   private String kategoriAktif = "SAWIR";

private TableRowSorter<DefaultTableModel> sorter;
private DefaultTableModel tabel;

private final controllerAbsensi controller = new controllerAbsensi();

private List<modelAbsensi> daftarAbsensi = new ArrayList<>();

    /**
     * Creates new form PanelAbsensiQR
     */
   public PanelAbsensiManual() {
    initComponents();

    tTanggal.setDate(new java.util.Date());

    cStatus.removeAllItems();
    cStatus.addItem("Semua Status");
    cStatus.addItem("Hadir");
    cStatus.addItem("Izin");
    cStatus.addItem("Sakit");
    cStatus.addItem("Alfa");

    loadTable();
}

   public void setKategori(String kategori) {
    this.kategoriAktif = kategori.toUpperCase();
    loadTable();
}

    private void loadTable() {

    tabel = new DefaultTableModel(
            new Object[]{
                "ID Absensi",
                "ID Santri",
                "NIS",
                "Nama Santri",
                "Kelas",
                "Status",
                "Keterangan"
            }, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblAbsen.setModel(tabel);

    sorter = new TableRowSorter<>(tabel);
    tblAbsen.setRowSorter(sorter);

    // Periksa tanggal
    if (tTanggal.getDate() == null) {
        return;
    }

    Date tanggal = new Date(tTanggal.getDate().getTime());

    // Ambil data absensi berdasarkan kategori dan tanggal
    daftarAbsensi = controller.filterAbsensi(
            kategoriAktif,
            tanggal
    );

    // Isi pilihan kelas berdasarkan data yang ditemukan
    isiPilihanKelas();

    // Masukkan data ke tabel
    for (modelAbsensi data : daftarAbsensi) {

       tabel.addRow(new Object[]{
    data.getIdAbsensi(),
    data.getIdSantri(),
    data.getNis(),
    data.getNamaSantri(),
    data.getNamaKelas(),
    data.getStatus() == null ? "" : data.getStatus(),
    data.getKeteranganOtomatis()
        });
    }

    // Sembunyikan kolom ID Absensi dan ID Santri
    tblAbsen.getColumnModel().getColumn(0).setMinWidth(0);
    tblAbsen.getColumnModel().getColumn(0).setMaxWidth(0);
    tblAbsen.getColumnModel().getColumn(0).setWidth(0);

    tblAbsen.getColumnModel().getColumn(1).setMinWidth(0);
    tblAbsen.getColumnModel().getColumn(1).setMaxWidth(0);
    tblAbsen.getColumnModel().getColumn(1).setWidth(0);

    // Terapkan filter pencarian, kelas, dan status
    terapkanFilter();
}
    
    public void refreshTable() {
    loadTable();
}

   
private void terapkanFilter() {

    if (sorter == null) {
        return;
    }

    // Ambil kata pencarian
    String keyword = tCari.getText() == null
            ? ""
            : tCari.getText().trim();

    if (keyword.equalsIgnoreCase("Cari nama atau NIS santri")) {
        keyword = "";
    }

    // Ambil kelas yang dipilih
    String kelas = cKelas.getSelectedItem() == null
            ? "Semua Kelas"
            : cKelas.getSelectedItem().toString().trim();

    // Ambil status yang dipilih
    String status = cStatus.getSelectedItem() == null
            ? "Semua Status"
            : cStatus.getSelectedItem().toString().trim();

    final String cari = keyword.toLowerCase();
    final String filterKelas = kelas;
    final String filterStatus = status;

    sorter.setRowFilter(new RowFilter<Object, Object>() {

        @Override
        public boolean include(
                Entry<? extends Object, ? extends Object> entry) {

            // Kolom tabel:
            // 0 = ID Absensi
            // 1 = ID Santri
            // 2 = NIS
            // 3 = Nama Santri
            // 4 = Kelas
            // 5 = Status
            // 6 = Keterangan

            String nis = entry.getStringValue(2);
            String nama = entry.getStringValue(3);
            String namaKelas = entry.getStringValue(4);
            String statusData = entry.getStringValue(5);

            // Filter pencarian NIS atau nama
            if (!cari.isEmpty()) {

                String dataCari = (nis + " " + nama).toLowerCase();

                if (!dataCari.contains(cari)) {
                    return false;
                }
            }

            // Filter kelas
            if (!filterKelas.equalsIgnoreCase("Semua Kelas")) {

                if (namaKelas == null
                        || !namaKelas.trim().equalsIgnoreCase(filterKelas)) {
                    return false;
                }
            }

            // Filter status
            if (!filterStatus.equalsIgnoreCase("Semua Status")) {

                if (statusData == null
                        || !statusData.trim().equalsIgnoreCase(filterStatus)) {
                    return false;
                }
            }

            return true;
        }
    });
}

   
   
public modelAbsensi getAbsensiTerpilih() {

    int barisDipilih = tblAbsen.getSelectedRow();

    // Jika tidak ada baris yang dipilih
    if (barisDipilih == -1) {
        return null;
    }

    // Mengubah indeks baris tampilan ke indeks model tabel
    int barisModel = tblAbsen.convertRowIndexToModel(barisDipilih);

    // Mengambil ID Absensi dari kolom pertama
    Object nilaiID = tabel.getValueAt(barisModel, 0);

    if (nilaiID == null) {
        return null;
    }

    String idAbsensi = nilaiID.toString();

    // Mengambil data lengkap berdasarkan ID Absensi
    return controller.cariAbsensi(idAbsensi);
}


public void setTanggal(java.util.Date tanggal) {
    if (tanggal != null) {
        tTanggal.setDate(tanggal);
        loadTable();
    }
}


private void isiPilihanKelas() {

    // Simpan pilihan kelas sebelumnya
    String kelasTerpilih = cKelas.getSelectedItem() == null
            ? "Semua Kelas"
            : cKelas.getSelectedItem().toString();

    Set<String> daftarKelas = new LinkedHashSet<>();

    for (modelAbsensi data : daftarAbsensi) {
        if (data.getNamaKelas() != null
                && !data.getNamaKelas().trim().isEmpty()) {

            daftarKelas.add(data.getNamaKelas().trim());
        }
    }

    cKelas.removeAllItems();
    cKelas.addItem("Semua Kelas");

    for (String kelas : daftarKelas) {
        cKelas.addItem(kelas);
    }

    // Kembalikan pilihan sebelumnya jika masih tersedia
    cKelas.setSelectedItem(kelasTerpilih);

    // Jika kelas sebelumnya tidak ada, pilih Semua Kelas
    if (cKelas.getSelectedItem() == null) {
        cKelas.setSelectedIndex(0);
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

        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        tCari = new javax.swing.JTextField();
        jPanel22 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        cKelas = new javax.swing.JComboBox<>();
        jLabel23 = new javax.swing.JLabel();
        jPanel23 = new javax.swing.JPanel();
        cStatus = new javax.swing.JComboBox<>();
        tTanggal = new com.toedter.calendar.JDateChooser();
        jLabel21 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAbsen = new javax.swing.JTable();

        setMinimumSize(new java.awt.Dimension(1060, 423));
        setPreferredSize(new java.awt.Dimension(1060, 423));
        setLayout(new java.awt.BorderLayout());

        jPanel2.setPreferredSize(new java.awt.Dimension(1060, 82));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1060, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 82, Short.MAX_VALUE)
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel6.setMinimumSize(new java.awt.Dimension(48, 323));
        jPanel6.setPreferredSize(new java.awt.Dimension(48, 323));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 48, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 341, Short.MAX_VALUE)
        );

        add(jPanel6, java.awt.BorderLayout.LINE_END);

        jPanel7.setMinimumSize(new java.awt.Dimension(48, 323));
        jPanel7.setPreferredSize(new java.awt.Dimension(48, 323));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 48, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 341, Short.MAX_VALUE)
        );

        add(jPanel7, java.awt.BorderLayout.LINE_START);

        jPanel3.setLayout(new java.awt.BorderLayout());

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

        tCari.setBackground(new java.awt.Color(255, 255, 255));
        tCari.setForeground(new java.awt.Color(107, 114, 128));
        tCari.setText("Cari nama atau NIS santri");
        tCari.setBorder(null);
        tCari.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tCariFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tCariFocusLost(evt);
            }
        });
        tCari.addActionListener(this::tCariActionPerformed);
        tCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tCariKeyReleased(evt);
            }
        });
        jPanel21.add(tCari, java.awt.BorderLayout.CENTER);

        jPanel20.add(jPanel21, java.awt.BorderLayout.LINE_START);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setPreferredSize(new java.awt.Dimension(155, 37));
        jPanel22.setLayout(new java.awt.BorderLayout());

        jLabel22.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel22.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel22.setPreferredSize(new java.awt.Dimension(13, 16));
        jPanel22.add(jLabel22, java.awt.BorderLayout.LINE_START);

        cKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua Kelas", "S I", "S II", "S III", "Q 1", "Q II", "Q III" }));
        cKelas.addActionListener(this::cKelasActionPerformed);
        jPanel22.add(cKelas, java.awt.BorderLayout.CENTER);

        jLabel23.setBackground(new java.awt.Color(255, 255, 255));
        jLabel23.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel23.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel23.setPreferredSize(new java.awt.Dimension(13, 16));
        jPanel22.add(jLabel23, java.awt.BorderLayout.LINE_END);

        jPanel20.add(jPanel22, java.awt.BorderLayout.CENTER);

        jPanel23.setPreferredSize(new java.awt.Dimension(155, 37));
        jPanel23.setLayout(new java.awt.BorderLayout());

        cStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua Status", "Sakit", "Izin", "Alfa" }));
        cStatus.addActionListener(this::cStatusActionPerformed);
        jPanel23.add(cStatus, java.awt.BorderLayout.CENTER);

        jPanel20.add(jPanel23, java.awt.BorderLayout.LINE_END);

        tTanggal.addPropertyChangeListener(this::tTanggalPropertyChange);

        jLabel21.setBackground(new java.awt.Color(255, 255, 255));
        jLabel21.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel21.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel21.setPreferredSize(new java.awt.Dimension(13, 16));

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(52, Short.MAX_VALUE))
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel18.add(jPanel19, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel18, java.awt.BorderLayout.PAGE_START);

        jPanel4.setLayout(new java.awt.BorderLayout());

        tblAbsen.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblAbsen);

        jPanel4.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel4, java.awt.BorderLayout.CENTER);

        add(jPanel3, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tCariActionPerformed

    private void tCariFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tCariFocusGained
        // TODO add your handling code here:
        if (tCari.getText().equals("Cari nama atau NIS santri")) {
            tCari.setText("");
        }
        terapkanFilter();
    }//GEN-LAST:event_tCariFocusGained

    private void tCariFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tCariFocusLost
        // TODO add your handling code here:
        if (tCari.getText().trim().isEmpty()) {
        tCari.setText("Cari nama atau NIS santri");
    }

    terapkanFilter();
    }//GEN-LAST:event_tCariFocusLost

    private void tCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tCariKeyReleased
        // TODO add your handling code here:
        terapkanFilter();
    }//GEN-LAST:event_tCariKeyReleased

    private void cKelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cKelasActionPerformed
        // TODO add your handling code here:
        terapkanFilter();
    }//GEN-LAST:event_cKelasActionPerformed

    private void cStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cStatusActionPerformed
        // TODO add your handling code here:
        terapkanFilter();
    }//GEN-LAST:event_cStatusActionPerformed

    private void tTanggalPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_tTanggalPropertyChange
        // TODO add your handling code here:
        if ("date".equals(evt.getPropertyName())) {
        loadTable();
    }
    }//GEN-LAST:event_tTanggalPropertyChange

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cKelas;
    private javax.swing.JComboBox<String> cStatus;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField tCari;
    private com.toedter.calendar.JDateChooser tTanggal;
    private javax.swing.JTable tblAbsen;
    // End of variables declaration//GEN-END:variables
}
