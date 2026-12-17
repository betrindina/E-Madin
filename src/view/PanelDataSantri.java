package view;

import popUp.PopUpEditSantri;
import util.TableStyle;
import javax.swing.table.DefaultTableModel;
import util.TableActionRenderer;
import controller.controllerSantri;
import models.modelSantri;
import java.util.List;
import javax.swing.JOptionPane;
import popUp.PopUpTambahSantri;
import util.RendererFotoNama;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import util.RendererStatus;
/**
 *
 * @author HP 14s Ryzen
 */
public class PanelDataSantri extends javax.swing.JPanel {

    /**
     * Creates new form DataSantri
     */
     private controllerSantri controller;
// Mengatur pencarian dan filter tabel
private TableRowSorter<DefaultTableModel> sorter;
    public PanelDataSantri() {
        initComponents();
        // Mengatur desain tabel dari class util
        TableStyle.aturTabel(tblSantri);
// Membuat dan menjalankan controller
        controller = new controllerSantri(this);
         // Mengatur model tabel
    aturModelTabel();
    aturFilter();
     // Menampilkan data dari database
        controller.tampilDataSantri();
    }
 
   // Mengatur nama kolom dan model tabel Santri
private void aturModelTabel() {

    DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{
                "ID",
                "NIS",
                "Nama Santri",
                "Kelas",
                "Jenis Kelamin",
                "Status",
                "Aksi",
                "Foto"
            }
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 6;
        }
    };

    tblSantri.setModel(model);

    // Menampilkan foto dan nama dalam satu kolom
tblSantri.getColumnModel()
        .getColumn(2)
        .setCellRenderer(new RendererFotoNama(7));

// Mengatur warna status Aktif dan Nonaktif
tblSantri.getColumnModel()
        .getColumn(5)
        .setCellRenderer(new RendererStatus());

// Mengatur tinggi baris agar foto terlihat jelas
tblSantri.setRowHeight(48);

    // Menghubungkan tombol aksi dengan controller
    TableStyle.aturKolomAksi(tblSantri, 6, (baris, aksi) -> {
        controller.aksiSantri(baris, aksi);
    });

    // Mengatur lebar kolom Aksi
    tblSantri.getColumnModel().getColumn(6).setPreferredWidth(130);
    tblSantri.getColumnModel().getColumn(6).setMinWidth(130);
    tblSantri.getColumnModel().getColumn(6).setMaxWidth(130);

    // Menyembunyikan kolom ID
    tblSantri.getColumnModel().getColumn(0).setMinWidth(0);
    tblSantri.getColumnModel().getColumn(0).setMaxWidth(0);
    tblSantri.getColumnModel().getColumn(0).setPreferredWidth(0);
    
    // Menyembunyikan kolom Foto
tblSantri.getColumnModel().getColumn(7).setMinWidth(0);
tblSantri.getColumnModel().getColumn(7).setMaxWidth(0);
tblSantri.getColumnModel().getColumn(7).setPreferredWidth(0);
}
// Mengatur pencarian dan filter data santri
private void aturFilter() {

    DefaultTableModel model = (DefaultTableModel) tblSantri.getModel();

    // Mengaktifkan pengurutan dan penyaringan tabel
    sorter = new TableRowSorter<>(model);
    tblSantri.setRowSorter(sorter);

    // Mengatur pilihan filter kelas dan status
    jComboBox2.removeAllItems();
    jComboBox2.addItem("Semua Kelas");

    jComboBox1.removeAllItems();
    jComboBox1.addItem("Semua Status");
    jComboBox1.addItem("AKTIF");
    jComboBox1.addItem("NONAKTIF");

    // Mengaktifkan pencarian
    jTextField1.setEditable(true);
    jTextField1.setText("");

    // Mencari berdasarkan nama atau NIS
    jTextField1.getDocument().addDocumentListener(new DocumentListener() {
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

    // Filter kelas
    jComboBox2.addActionListener(e -> terapkanFilter());

    // Filter status
    jComboBox1.addActionListener(e -> terapkanFilter());
}
// Menerapkan pencarian dan filter secara bersamaan
private void terapkanFilter() {

    List<RowFilter<Object, Object>> filters = new ArrayList<>();

    String pencarian = jTextField1.getText().trim();

    // Filter pencarian berdasarkan NIS atau nama
    if (!pencarian.isEmpty()) {
        filters.add(RowFilter.regexFilter(
                "(?i)" + java.util.regex.Pattern.quote(pencarian),
                1, 2
        ));
    }

    // Filter berdasarkan kelas
    String kelas = jComboBox2.getSelectedItem() == null
            ? "Semua Kelas" : jComboBox2.getSelectedItem().toString();

    if (!kelas.equals("Semua Kelas")) {
        filters.add(RowFilter.regexFilter(
                "^" + java.util.regex.Pattern.quote(kelas) + "$",
                3
        ));
    }

    // Filter berdasarkan status
    String status = jComboBox1.getSelectedItem() == null
            ? "Semua Status" : jComboBox1.getSelectedItem().toString();

    if (!status.equals("Semua Status")) {
        filters.add(RowFilter.regexFilter(
                "^" + java.util.regex.Pattern.quote(status) + "$",
                5
        ));
    }

    sorter.setRowFilter(filters.isEmpty()
            ? null : RowFilter.andFilter(filters));
}
// Menampilkan data santri dari controller ke JTable
    public void tampilkanDataSantri(List<modelSantri> daftar) {

        DefaultTableModel model = (DefaultTableModel) tblSantri.getModel();

        // Mengosongkan tabel sebelum menampilkan data
        model.setRowCount(0);

        for (modelSantri data : daftar) {
String jenisKelamin = data.getJenisKelamin().equals("P")
        ? "Perempuan" : "Laki-laki";


            model.addRow(new Object[]{
    data.getIdSantri(),
    data.getNis(),
    data.getNama(),
    data.getNamaKelas(),
   jenisKelamin,
    data.getStatus(),
    null,
                    data.getFoto()
});
        }
// Mengisi pilihan kelas berdasarkan data santri
String kelasTerpilih = jComboBox2.getSelectedItem() == null
        ? "Semua Kelas" : jComboBox2.getSelectedItem().toString();

Set<String> daftarKelas = new HashSet<>();

for (modelSantri data : daftar) {
    if (data.getNamaKelas() != null
            && !data.getNamaKelas().isEmpty()) {
        daftarKelas.add(data.getNamaKelas());
    }
}

jComboBox2.removeAllItems();
jComboBox2.addItem("Semua Kelas");

for (String kelas : daftarKelas) {
    jComboBox2.addItem(kelas);
}

jComboBox2.setSelectedItem(
        daftarKelas.contains(kelasTerpilih)
                ? kelasTerpilih : "Semua Kelas"
);
        // Memperbarui jumlah data santri
        jLabel10.setText(tblSantri.getRowCount() + " Santri");
    }

// Mengambil ID santri berdasarkan baris tabel
public String getIdSantri(int baris) {
     int barisModel = tblSantri.convertRowIndexToModel(baris);
    return tblSantri.getModel().getValueAt(baris, 0).toString();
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
        btnTambahSantri = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPanel13 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jPanel14 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel15 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblSantri = new javax.swing.JTable();

        setMaximumSize(new java.awt.Dimension(1060, 648));
        setMinimumSize(new java.awt.Dimension(1060, 648));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(240, 253, 244));
        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 48, 1, 48));
        jPanel1.setMaximumSize(new java.awt.Dimension(1060, 96));
        jPanel1.setMinimumSize(new java.awt.Dimension(1060, 96));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(240, 253, 244));
        jPanel8.setMinimumSize(new java.awt.Dimension(136, 96));
        jPanel8.setPreferredSize(new java.awt.Dimension(136, 96));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jLabel1.setBackground(new java.awt.Color(240, 253, 244));
        jLabel1.setMaximumSize(new java.awt.Dimension(37, 27));
        jLabel1.setMinimumSize(new java.awt.Dimension(37, 27));
        jLabel1.setPreferredSize(new java.awt.Dimension(37, 27));
        jPanel8.add(jLabel1, java.awt.BorderLayout.PAGE_END);

        jLabel2.setBackground(new java.awt.Color(240, 253, 244));
        jLabel2.setMaximumSize(new java.awt.Dimension(37, 33));
        jLabel2.setMinimumSize(new java.awt.Dimension(37, 33));
        jLabel2.setPreferredSize(new java.awt.Dimension(37, 33));
        jPanel8.add(jLabel2, java.awt.BorderLayout.PAGE_START);

        btnTambahSantri.setBackground(new java.awt.Color(1, 87, 51));
        btnTambahSantri.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTambahSantri.setForeground(new java.awt.Color(255, 255, 255));
        btnTambahSantri.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/tambahSantri.png"))); // NOI18N
        btnTambahSantri.setText("Tambah Santri");
        btnTambahSantri.setIconTextGap(10);
        btnTambahSantri.addActionListener(this::btnTambahSantriActionPerformed);
        jPanel8.add(btnTambahSantri, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jPanel9.setBackground(new java.awt.Color(240, 253, 244));
        jPanel9.setLayout(new java.awt.BorderLayout());

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/tulisanDataSantri.png"))); // NOI18N
        jPanel9.add(jLabel4, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel9, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(240, 253, 244));
        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 48, 1, 1));
        jPanel2.setMaximumSize(new java.awt.Dimension(1060, 80));
        jPanel2.setMinimumSize(new java.awt.Dimension(1060, 80));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(107, 114, 128));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Data notice.png"))); // NOI18N
        jLabel3.setText("jLabel3");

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

        jPanel3.setBackground(new java.awt.Color(240, 253, 244));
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

        jPanel4.setBackground(new java.awt.Color(240, 253, 244));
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

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 16, 16, 16));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setMinimumSize(new java.awt.Dimension(964, 70));
        jPanel6.setPreferredSize(new java.awt.Dimension(964, 70));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setMaximumSize(new java.awt.Dimension(964, 16));
        jLabel5.setMinimumSize(new java.awt.Dimension(964, 16));
        jLabel5.setName(""); // NOI18N
        jLabel5.setPreferredSize(new java.awt.Dimension(16, 16));
        jPanel6.add(jLabel5, java.awt.BorderLayout.PAGE_END);

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setMaximumSize(new java.awt.Dimension(964, 17));
        jLabel6.setMinimumSize(new java.awt.Dimension(964, 17));
        jLabel6.setPreferredSize(new java.awt.Dimension(37, 17));
        jPanel6.add(jLabel6, java.awt.BorderLayout.PAGE_START);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setMinimumSize(new java.awt.Dimension(964, 37));
        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel11.setMinimumSize(new java.awt.Dimension(655, 37));
        jPanel11.setPreferredSize(new java.awt.Dimension(655, 37));
        jPanel11.setLayout(new java.awt.BorderLayout());

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel12.setMinimumSize(new java.awt.Dimension(320, 37));
        jPanel12.setPreferredSize(new java.awt.Dimension(320, 37));
        jPanel12.setLayout(new java.awt.BorderLayout());

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/cari.png"))); // NOI18N
        jLabel9.setMaximumSize(new java.awt.Dimension(30, 16));
        jLabel9.setMinimumSize(new java.awt.Dimension(30, 16));
        jLabel9.setPreferredSize(new java.awt.Dimension(30, 16));
        jPanel12.add(jLabel9, java.awt.BorderLayout.LINE_START);

        jTextField1.setEditable(false);
        jTextField1.setBackground(new java.awt.Color(255, 255, 255));
        jTextField1.setForeground(new java.awt.Color(107, 114, 128));
        jTextField1.setText("Cari nama atau NIS santri");
        jTextField1.setBorder(null);
        jTextField1.addActionListener(this::jTextField1ActionPerformed);
        jPanel12.add(jTextField1, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel12, java.awt.BorderLayout.LINE_START);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setPreferredSize(new java.awt.Dimension(155, 37));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel7.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel7.setPreferredSize(new java.awt.Dimension(13, 16));
        jPanel13.add(jLabel7, java.awt.BorderLayout.LINE_END);

        jLabel8.setMaximumSize(new java.awt.Dimension(13, 16));
        jLabel8.setMinimumSize(new java.awt.Dimension(13, 16));
        jLabel8.setPreferredSize(new java.awt.Dimension(13, 16));
        jPanel13.add(jLabel8, java.awt.BorderLayout.LINE_START);

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel13.add(jComboBox2, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel13, java.awt.BorderLayout.CENTER);

        jPanel14.setPreferredSize(new java.awt.Dimension(155, 37));
        jPanel14.setLayout(new java.awt.BorderLayout());

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel14.add(jComboBox1, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel14, java.awt.BorderLayout.LINE_END);

        jPanel10.add(jPanel11, java.awt.BorderLayout.LINE_START);

        jPanel15.setBackground(new java.awt.Color(231, 242, 233));
        jPanel15.setMinimumSize(new java.awt.Dimension(85, 37));
        jPanel15.setPreferredSize(new java.awt.Dimension(85, 37));
        jPanel15.setLayout(new java.awt.BorderLayout());

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("222 Santri");
        jPanel15.add(jLabel10, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel15, java.awt.BorderLayout.LINE_END);

        jPanel6.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel6, java.awt.BorderLayout.PAGE_START);

        jPanel7.setLayout(new java.awt.BorderLayout());

        tblSantri.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblSantri);

        jPanel7.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel7, java.awt.BorderLayout.CENTER);

        add(jPanel5, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahSantriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahSantriActionPerformed
        // TODO add your handling code here:
        // Membuka popup tambah santri
    PopUpTambahSantri popup = new PopUpTambahSantri(
            (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this),
            true
    );
 // Mengambil daftar kelas dari database
    controller.tampilDaftarKelas(popup);
    popup.setLocationRelativeTo(this);
    popup.setVisible(true);

    // Menyimpan data jika tombol Simpan ditekan
    if (popup.isDisimpan()) {
        controller.simpanSantri(popup);
    }
    }//GEN-LAST:event_btnTambahSantriActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTambahSantri;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tblSantri;
    // End of variables declaration//GEN-END:variables
}
