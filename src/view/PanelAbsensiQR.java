/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.sql.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PanelAbsensiQR extends javax.swing.JPanel {

    private JTextField txtScanner;
    private String kodeScanner = "";
    private String kategoriAktif = "SAWIR";

    private controller.controllerAbsensi controller;

    private Date tanggalAktif
            = new Date(System.currentTimeMillis());

    // Mengatur kategori Sawir, Diniyah, atau Kegiatan
    public void setKategori(String kategori) {

        if (kategori == null) {
            return;
        }

        this.kategoriAktif = kategori.trim().toUpperCase();

        refreshTable();
    }

    // Mengatur tanggal absensi
    public void setTanggal(java.util.Date tanggal) {

        if (tanggal == null) {
            return;
        }

        this.tanggalAktif = new Date(tanggal.getTime());

        refreshTable();
    }

    /**
     * Creates new form PanelAbsensiQR
     */
    public PanelAbsensiQR() {

        initComponents();

        // Inisialisasi controller
        controller = new controller.controllerAbsensi();

        // Membuat input scanner
        txtScanner = new JTextField();

        txtScanner.setFont(
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14)
        );

        txtScanner.setHorizontalAlignment(
                javax.swing.JTextField.CENTER
        );

        txtScanner.setBorder(
                javax.swing.BorderFactory.createTitledBorder(
                        "Input USB Barcode Scanner"
                )
        );

        // Memasang input scanner ke panel
        jPanel12.removeAll();

        jPanel12.setLayout(new BorderLayout());

        jPanel12.add(txtScanner, BorderLayout.CENTER);

        jPanel12.setPreferredSize(
                new java.awt.Dimension(370, 45)
        );

        // Status awal scanner
        lStatus.setText("Scanner Nonaktif");
        lStatus.setForeground(Color.RED);
        lStatus.setOpaque(true);
        lStatus.setBackground(Color.WHITE);

        // Menerima hasil scan ketika scanner mengirim Enter
        txtScanner.addActionListener(e -> {

            String kode = txtScanner.getText().trim();

            if (!kode.isEmpty()) {

                kodeScanner = kode;

                lStatus.setText("Scanner Aktif");
                lStatus.setForeground(new Color(1, 87, 51));
                lStatus.setBackground(new Color(220, 252, 231));

                prosesScan(kodeScanner);

                // Kosongkan input untuk scan berikutnya
                txtScanner.setText("");
            }

            txtScanner.requestFocusInWindow();
        });

        // Mengatur tabel
        aturTabel();

        // Menampilkan data absensi
        refreshTable();

        // Fokus awal ke input scanner
        SwingUtilities.invokeLater(() -> {
            txtScanner.requestFocusInWindow();
        });
    }

    // Mengatur kolom tabel
    private void aturTabel() {

        DefaultTableModel modelTabel = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID Absensi",
                    "ID Santri",
                    "NIS",
                    "Nama Santri",
                    "Kelas",
                    "Status",
                    "Keterangan"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblAbsen.setModel(modelTabel);

        // Sembunyikan kolom ID Absensi
        tblAbsen.getColumnModel().getColumn(0).setMinWidth(0);
        tblAbsen.getColumnModel().getColumn(0).setMaxWidth(0);
        tblAbsen.getColumnModel().getColumn(0).setWidth(0);

        // Sembunyikan kolom ID Santri
        tblAbsen.getColumnModel().getColumn(1).setMinWidth(0);
        tblAbsen.getColumnModel().getColumn(1).setMaxWidth(0);
        tblAbsen.getColumnModel().getColumn(1).setWidth(0);
    }

    // Memuat ulang tabel absensi
    public void refreshTable() {

        if (controller == null || tblAbsen == null) {
            return;
        }

        if (tanggalAktif == null || kategoriAktif == null) {
            return;
        }

        DefaultTableModel modelTabel
                = (DefaultTableModel) tblAbsen.getModel();

        modelTabel.setRowCount(0);

        List<models.modelAbsensi> daftar
                = controller.tampilAbsensi(
                        kategoriAktif,
                        tanggalAktif,
                        null
                );

        for (models.modelAbsensi data : daftar) {

            // Hanya menampilkan santri yang sudah melakukan absensi
            if (data.getIdAbsensi() == null) {
                continue;
            }

            modelTabel.addRow(new Object[]{
                data.getIdAbsensi(),
                data.getIdSantri(),
                data.getNis(),
                data.getNamaSantri(),
                data.getNamaKelas(),
                data.getStatus(),
                data.getKeteranganOtomatis()
            });
        }

        // Jumlah absensi yang tercatat
        jLabel23.setText(
                String.valueOf(modelTabel.getRowCount())
        );
    }

    // Memproses hasil scan QR
    private void prosesScan(String kodeQR) {

        String hasil = controller.tambahAbsensiQR(
                kodeQR,
                kategoriAktif,
                tanggalAktif
        );

        if (hasil == null) {
            hasil = "GAGAL";
        }

        switch (hasil) {

            case "BERHASIL":

                lStatus.setText("Absensi Berhasil");
                lStatus.setForeground(new Color(1, 87, 51));
                lStatus.setBackground(new Color(220, 252, 231));

                refreshTable();

                break;

            case "SUDAH_ABSEN":

                lStatus.setText("Sudah Absen");

                JOptionPane.showMessageDialog(
                        this,
                        "Santri sudah melakukan absensi pada kategori ini.",
                        "Informasi",
                        JOptionPane.INFORMATION_MESSAGE
                );

                break;

            case "QR_TIDAK_DITEMUKAN":

                lStatus.setText("QR Tidak Dikenal");

                JOptionPane.showMessageDialog(
                        this,
                        "Kode QR tidak ditemukan atau santri tidak aktif.",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );

                break;

            case "PENGATURAN_TIDAK_DITEMUKAN":

                lStatus.setText("Pengaturan Tidak Ditemukan");

                JOptionPane.showMessageDialog(
                        this,
                        "Pengaturan Sawir/Diniyah tidak ditemukan.",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );

                break;

            case "JADWAL_TIDAK_DITEMUKAN":

                lStatus.setText("Jadwal Tidak Ditemukan");

                JOptionPane.showMessageDialog(
                        this,
                        "Jadwal kegiatan untuk tanggal tersebut tidak ditemukan.",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );

                break;

            default:

                lStatus.setText("Absensi Gagal");

                JOptionPane.showMessageDialog(
                        this,
                        "Absensi gagal disimpan. Hasil: " + hasil,
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                );

                break;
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
        jPanel3 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        lStatus = new javax.swing.JLabel();
        pCamera = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAbsen = new javax.swing.JTable();

        setMinimumSize(new java.awt.Dimension(1060, 423));
        setPreferredSize(new java.awt.Dimension(1060, 423));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(248, 250, 247));
        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 48, 10, 48));
        jPanel1.setMinimumSize(new java.awt.Dimension(1060, 423));
        jPanel1.setPreferredSize(new java.awt.Dimension(1060, 423));
        jPanel1.setLayout(new java.awt.BorderLayout(0, 10));

        jPanel3.setBackground(new java.awt.Color(248, 250, 247));
        jPanel3.setLayout(new java.awt.BorderLayout(8, 0));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 8, 5));
        jPanel10.setPreferredSize(new java.awt.Dimension(380, 402));
        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(370, 25));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 21)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(31, 41, 55));
        jLabel17.setText("Absensi QR");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel17)
                .addGap(0, 254, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        jPanel10.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jPanel12.setBackground(new java.awt.Color(240, 253, 244));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 370, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setMinimumSize(new java.awt.Dimension(370, 259));

        jLabel19.setForeground(new java.awt.Color(0, 54, 32));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("Scan kartu ID Card menggunakan scanner");

        lStatus.setBackground(new java.awt.Color(1, 87, 51));
        lStatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lStatus.setText("Status");
        lStatus.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(154, 188, 159)));

        pCamera.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pCamera.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Camera attendance viewport.png"))); // NOI18N
        pCamera.setPreferredSize(new java.awt.Dimension(150, 150));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(116, Short.MAX_VALUE)
                .addComponent(pCamera, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(104, 104, 104))
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(lStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(pCamera, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel10.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel10, java.awt.BorderLayout.LINE_START);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 5));
        jPanel11.setLayout(new java.awt.BorderLayout(0, 5));

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 1, 1));
        jPanel14.setPreferredSize(new java.awt.Dimension(652, 60));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 21)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(31, 41, 55));
        jLabel21.setText("Riwayat Absensi Hari Ini");

        jLabel22.setForeground(new java.awt.Color(107, 114, 128));
        jLabel22.setText("Data kehadiran masuk secara berurutan.");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 342, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel11.add(jPanel14, java.awt.BorderLayout.PAGE_START);

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setLayout(new java.awt.BorderLayout(0, 5));

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 0, 1, 0));
        jPanel16.setPreferredSize(new java.awt.Dimension(652, 20));

        jLabel23.setForeground(new java.awt.Color(107, 114, 128));
        jLabel23.setText("0");

        jLabel24.setForeground(new java.awt.Color(107, 114, 128));
        jLabel24.setText("Kehadiran Tercatat Hari Ini");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(jLabel23)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(407, 407, 407))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel15.add(jPanel16, java.awt.BorderLayout.PAGE_END);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setLayout(new java.awt.BorderLayout());

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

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

        jPanel17.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel17, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel15, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel11, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lStatus;
    private javax.swing.JLabel pCamera;
    private javax.swing.JTable tblAbsen;
    // End of variables declaration//GEN-END:variables
}
