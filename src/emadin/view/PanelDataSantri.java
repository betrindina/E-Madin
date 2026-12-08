
package emadin.view;

import emadin.util.TableStyle;
import javax.swing.table.DefaultTableModel;
import emadin.util.TableActionRenderer;

/**
 *
 * @author HP 14s Ryzen
 */
public class PanelDataSantri extends javax.swing.JPanel {

    /**
     * Creates new form DataSantri
     */
    public PanelDataSantri() {
        initComponents();
        // Mengatur desain tabel dari class util
        TableStyle.aturTabel(tblSantri);

        // Nama kolom dan data tabel
        aturModelTabel();
        isiDataContoh();

    }

    // Menampilkan detail data santri
    private void aksiDetail(int baris) {

        String nis = tblSantri.getModel()
                .getValueAt(baris, 0).toString();

        String nama = tblSantri.getModel()
                .getValueAt(baris, 1).toString();

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "NIS : " + nis + "\nNama : " + nama,
                "Detail Santri",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
        );
    }

// Mengubah nama pada data contoh
    private void aksiUbah(int baris) {

        String namaLama = tblSantri.getModel()
                .getValueAt(baris, 1).toString();

        String namaBaru = javax.swing.JOptionPane.showInputDialog(
                this,
                "Masukkan nama santri:",
                namaLama
        );

        if (namaBaru != null && !namaBaru.trim().isEmpty()) {

            tblSantri.getModel()
                    .setValueAt(namaBaru, baris, 1);
        }
    }

// Menghapus data contoh
    private void aksiHapus(int baris) {

        int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data santri ini?",
                "Konfirmasi Hapus",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {

            DefaultTableModel model
                    = (DefaultTableModel) tblSantri.getModel();

            model.removeRow(baris);

            // Memperbarui jumlah santri
            jLabel10.setText(
                    tblSantri.getRowCount() + " Santri"
            );
        }
    }

// Mengatur nama kolom dan model tabel Santri
    private void aturModelTabel() {

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "NIS",
                    "Nama Santri",
                    "Kelas",
                    "Jenis Kelamin",
                    "Status",
                    "Aksi"
                }
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                // Hanya kolom Aksi yang mengaktifkan editor
                return column == 5;
            }
        };

        tblSantri.setModel(model);

        TableStyle.aturKolomAksi(tblSantri, 5, (baris, aksi) -> {

            // Baris sudah berupa indeks model dari TableActionEditor
            String nis = tblSantri.getModel()
                    .getValueAt(baris, 0).toString();

            switch (aksi) {
                case "ubah":
                    PopUpEditSantri popupEdit = new PopUpEditSantri(
                            (java.awt.Frame) javax.swing.SwingUtilities
                                    .getWindowAncestor(this),
                            true
                    );

                    popupEdit.setLocationRelativeTo(this);
                    popupEdit.setVisible(true);
                    break;

                case "detail":
                    // Popup detail akan disambungkan setelah form detail
                    // menggunakan JLabel untuk menampilkan data.
                    System.out.println("Detail santri: " + nis);
                    break;

                case "hapus":
                    int pilihan = javax.swing.JOptionPane.showConfirmDialog(
                            this,
                            "Apakah kamu yakin ingin menghapus data santri ini?",
                            "Hapus Santri",
                            javax.swing.JOptionPane.YES_NO_OPTION,
                            javax.swing.JOptionPane.WARNING_MESSAGE
                    );

                    if (pilihan == javax.swing.JOptionPane.YES_OPTION) {
                        System.out.println("Hapus santri: " + nis);
                    }
                    break;
            }
        });

        // Mengatur lebar kolom Aksi
        tblSantri.getColumnModel()
                .getColumn(5)
                .setPreferredWidth(130);

        tblSantri.getColumnModel()
                .getColumn(5)
                .setMinWidth(130);

        tblSantri.getColumnModel()
                .getColumn(5)
                .setMaxWidth(130);

    }
// Mengisi tabel dengan data contoh sementara

    private void isiDataContoh() {

        DefaultTableModel model
                = (DefaultTableModel) tblSantri.getModel();

        model.addRow(new Object[]{
            "2026005",
            "Betrin Dina",
            "S1B",
            "Perempuan",
            "Aktif",
            null
        });

        model.addRow(new Object[]{
            "2026003",
            "Natasza Amel",
            "S1B",
            "Perempuan",
            "Aktif",
            null
        });

        model.addRow(new Object[]{
            "2026002",
            "Siti Rahasyu",
            "S1A",
            "Perempuan",
            "Aktif",
            null
        });

        // Memperbarui jumlah santri
        jLabel10.setText(
                tblSantri.getRowCount() + " Santri"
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

        jButton2.setBackground(new java.awt.Color(1, 87, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/tambahSantri.png"))); // NOI18N
        jButton2.setText("Tambah Santri");
        jButton2.setIconTextGap(10);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel8.add(jButton2, java.awt.BorderLayout.CENTER);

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

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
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
