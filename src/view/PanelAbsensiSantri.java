/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.sql.Date;
import java.util.List;
import javax.swing.JButton;

import controller.controllerAbsensi;
import models.modelAbsensi;


public class PanelAbsensiSantri extends javax.swing.JPanel {

    private controllerAbsensi controller;
private String kategoriAktif = "SAWIR";

private PanelAbsensiQR panelQR;
private PanelAbsensiManual panelManual;

    /**
     * Creates new form PanelAbsensiSantri
     */
    public PanelAbsensiSantri() {
    initComponents();

    controller = new controllerAbsensi();

    // Kategori awal
    kategoriAktif = "SAWIR";
    setActiveButton(btnSawir);

    // Tanggal awal hari ini
    tTanggal.setDate(new java.util.Date());

    // Mengatur CardLayout
    pChild.setLayout(new CardLayout());

    // Membuat panel QR dan Manual
    panelQR = new PanelAbsensiQR();
    panelManual = new PanelAbsensiManual();

    pChild.add(panelQR, "QR");
    pChild.add(panelManual, "MANUAL");

    // Mengatur kategori awal
    updateKategoriPanel();

    // Tampilan awal adalah QR
    tampilPanel("QR");
    updateNavStyle(btnAbsensiQR);

    bCatat.setVisible(false);

    jLabel3.setText("QR");
    jLabel4.setText(
        "Scan QR ID Card menggunakan USB Barcode Scanner."
    );

    // Listener perubahan tanggal
    tTanggal.addPropertyChangeListener("date", evt -> {
        updateKategoriPanel();
        refreshRingkasan();
    });

    // Ringkasan awal
    refreshRingkasan();

    pChild.revalidate();
    pChild.repaint();
}
   private void refreshRingkasan() {

    if (controller == null || tTanggal.getDate() == null) {
        return;
    }

    Date tanggal = new Date(
        tTanggal.getDate().getTime()
    );

    List<modelAbsensi> daftar =
        controller.filterAbsensi(kategoriAktif, tanggal);

    int hadir = controller.hitungStatus(daftar, "HADIR");
    int izin = controller.hitungStatus(daftar, "IZIN");
    int sakit = controller.hitungStatus(daftar, "SAKIT");
    int alfa = controller.hitungStatus(daftar, "ALFA");

    lhadir.setText(String.valueOf(hadir));
    lIzin.setText(String.valueOf(izin));
    lSakit.setText(String.valueOf(sakit));
    lAlfa.setText(String.valueOf(alfa));
}

    private void setActiveButton(javax.swing.JButton activeButton) {

        // Warna tombol normal
        Color normalBg = Color.WHITE;
        Color normalText = Color.decode("#015733");

        // Warna tombol aktif
        Color activeBg = Color.decode("#015733");
        Color activeText = Color.WHITE;

        // Semua tombol dikembalikan ke kondisi normal
        JButton[] buttons = {
            btnSawir,
            btnDiniyah,
            btnKegiatan
        };

        for (JButton button : buttons) {
            button.setBackground(normalBg);
            button.setForeground(normalText);
            button.setFont(button.getFont().deriveFont(Font.PLAIN));
        }

        // Tombol yang diklik menjadi aktif
        activeButton.setBackground(activeBg);
        activeButton.setForeground(activeText);
        activeButton.setFont(activeButton.getFont().deriveFont(Font.BOLD));
    }

    private void updateNavStyle(javax.swing.JButton activeBtn) {
        Color hijauCustom = new Color(1, 87, 51);      // #015733
        Color abuCustom = new Color(156, 163, 175);     // #9CA3AF

        if (activeBtn == btnAbsensiQR) {
            btnAbsensiQR.setForeground(hijauCustom);
            btnAbsensiQR.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));

            btnAbsensiManual.setForeground(abuCustom);
            btnAbsensiManual.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        } else if (activeBtn == btnAbsensiManual) {
            btnAbsensiManual.setForeground(hijauCustom);
            btnAbsensiManual.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));

            btnAbsensiQR.setForeground(abuCustom);
            btnAbsensiQR.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        }
    }

    private void tampilPanel(String halaman) {
        CardLayout cl = (CardLayout) pChild.getLayout();
        cl.show(pChild, halaman);

        pChild.revalidate();
        pChild.repaint();
    }
    
   
private void updateKategoriPanel() {

    if (panelQR != null) {

        panelQR.setKategori(kategoriAktif);

        if (tTanggal.getDate() != null) {
            panelQR.setTanggal(tTanggal.getDate());
        }
    }

    if (panelManual != null) {

        panelManual.setKategori(kategoriAktif);

        if (tTanggal.getDate() != null) {
            panelManual.setTanggal(tTanggal.getDate());
        }
    }
}
    
    private void pilihKategori(String kategori, JButton tombol) {

    kategoriAktif = kategori;

    // Mengubah tampilan tombol kategori aktif
    setActiveButton(tombol);

    // Memperbarui kategori pada panel QR dan Manual
    updateKategoriPanel();

    // Memperbarui ringkasan
    refreshRingkasan();

    pChild.revalidate();
    pChild.repaint();
}
    
    private Date getTanggalAktif() {

    if (tTanggal.getDate() == null) {
        return null;
    }

    return new Date(tTanggal.getDate().getTime());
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
        btnAbsensiQR = new javax.swing.JButton();
        btnAbsensiManual = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        bCatat = new javax.swing.JButton();
        tTanggal = new com.toedter.calendar.JDateChooser();
        btnKegiatan = new javax.swing.JButton();
        btnDiniyah = new javax.swing.JButton();
        btnSawir = new javax.swing.JButton();
        betrin = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        lhadir = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        lIzin = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        lSakit = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        lAlfa = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        pChild = new javax.swing.JPanel();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(248, 250, 247));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(248, 250, 247));
        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 48, 1, 1));
        jPanel2.setPreferredSize(new java.awt.Dimension(1060, 35));

        jLabel1.setForeground(new java.awt.Color(156, 163, 175));
        jLabel1.setText("/");

        btnAbsensiQR.setBackground(new java.awt.Color(248, 250, 247));
        btnAbsensiQR.setForeground(new java.awt.Color(156, 163, 175));
        btnAbsensiQR.setText("Absensi QR");
        btnAbsensiQR.setBorder(null);
        btnAbsensiQR.addActionListener(this::btnAbsensiQRActionPerformed);

        btnAbsensiManual.setBackground(new java.awt.Color(248, 250, 247));
        btnAbsensiManual.setForeground(new java.awt.Color(156, 163, 175));
        btnAbsensiManual.setText("Absensi Manual");
        btnAbsensiManual.setBorder(null);
        btnAbsensiManual.addActionListener(this::btnAbsensiManualActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAbsensiQR)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAbsensiManual)
                .addContainerGap(838, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(btnAbsensiManual, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAbsensiQR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
        jLabel2.setText("Absensi");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(31, 41, 55));
        jLabel3.setText("QR");

        jLabel4.setForeground(new java.awt.Color(107, 114, 128));
        jLabel4.setText("Scan QR ID Card dengan kamera.");

        bCatat.setBackground(new java.awt.Color(1, 87, 51));
        bCatat.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        bCatat.setForeground(new java.awt.Color(255, 255, 255));
        bCatat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Plus.png"))); // NOI18N
        bCatat.setText("Catat Kehadiran");
        bCatat.setIconTextGap(10);
        bCatat.addActionListener(this::bCatatActionPerformed);

        tTanggal.setBackground(new java.awt.Color(255, 255, 255));
        tTanggal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(229, 231, 235)));

        btnKegiatan.setForeground(new java.awt.Color(31, 41, 55));
        btnKegiatan.setText("Kegiatan");
        btnKegiatan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(229, 231, 235)));
        btnKegiatan.addActionListener(this::btnKegiatanActionPerformed);

        btnDiniyah.setForeground(new java.awt.Color(31, 41, 55));
        btnDiniyah.setText("Diniyah");
        btnDiniyah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(229, 231, 235)));
        btnDiniyah.addActionListener(this::btnDiniyahActionPerformed);

        btnSawir.setForeground(new java.awt.Color(31, 41, 55));
        btnSawir.setText("Sawir");
        btnSawir.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(229, 231, 235)));
        btnSawir.addActionListener(this::btnSawirActionPerformed);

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
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 133, Short.MAX_VALUE)
                .addComponent(btnSawir, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDiniyah, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bCatat, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(tTanggal, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(jLabel3)
                        .addComponent(bCatat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnDiniyah, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSawir, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(1, 1, 1)
                .addComponent(jLabel4)
                .addGap(62, 62, 62))
        );

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        betrin.setBackground(new java.awt.Color(248, 250, 247));
        betrin.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(248, 250, 247));
        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 48, 8, 48));
        jPanel5.setLayout(new java.awt.GridLayout(1, 4, 10, 0));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel6.setPreferredSize(new java.awt.Dimension(252, 100));

        jLabel5.setForeground(new java.awt.Color(107, 114, 128));
        jLabel5.setText("Hadir");

        lhadir.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        lhadir.setForeground(new java.awt.Color(31, 41, 55));
        lhadir.setText("000");

        jLabel7.setForeground(new java.awt.Color(107, 114, 128));
        jLabel7.setText("Santri Hadir");

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Hadir.png"))); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lhadir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(14, 14, 14))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jLabel5)
                .addGap(2, 2, 2)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(lhadir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel7))
        );

        jPanel5.add(jPanel6);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel7.setPreferredSize(new java.awt.Dimension(252, 100));

        jLabel9.setForeground(new java.awt.Color(107, 114, 128));
        jLabel9.setText("Dengan Keterangan Izin");

        lIzin.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        lIzin.setForeground(new java.awt.Color(31, 41, 55));
        lIzin.setText("000");

        jLabel11.setForeground(new java.awt.Color(107, 114, 128));
        jLabel11.setText("Izin");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Izin.png"))); // NOI18N

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lIzin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addGap(14, 14, 14))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jLabel11)
                .addGap(2, 2, 2)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(lIzin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel9))
        );

        jPanel5.add(jPanel7);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel8.setPreferredSize(new java.awt.Dimension(252, 100));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Sakit.png"))); // NOI18N

        jLabel14.setForeground(new java.awt.Color(107, 114, 128));
        jLabel14.setText("Sakit");

        lSakit.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        lSakit.setForeground(new java.awt.Color(31, 41, 55));
        lSakit.setText("000");

        jLabel16.setForeground(new java.awt.Color(107, 114, 128));
        jLabel16.setText("Dengan Keterangan Sakit");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lSakit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addGap(14, 14, 14))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(jLabel14)
                .addGap(2, 2, 2)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(lSakit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel16))
        );

        jPanel5.add(jPanel8);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel9.setPreferredSize(new java.awt.Dimension(252, 100));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Alfa.png"))); // NOI18N

        jLabel18.setForeground(new java.awt.Color(107, 114, 128));
        jLabel18.setText("Alfa");

        lAlfa.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        lAlfa.setForeground(new java.awt.Color(31, 41, 55));
        lAlfa.setText("000");

        jLabel20.setForeground(new java.awt.Color(107, 114, 128));
        jLabel20.setText("Tanpa Keterangan");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lAlfa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(jLabel17)
                .addGap(14, 14, 14))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(jLabel18)
                .addGap(2, 2, 2)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(lAlfa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel20))
        );

        jPanel5.add(jPanel9);

        betrin.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        javax.swing.GroupLayout pChildLayout = new javax.swing.GroupLayout(pChild);
        pChild.setLayout(pChildLayout);
        pChildLayout.setHorizontalGroup(
            pChildLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1134, Short.MAX_VALUE)
        );
        pChildLayout.setVerticalGroup(
            pChildLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 414, Short.MAX_VALUE)
        );

        betrin.add(pChild, java.awt.BorderLayout.CENTER);

        jPanel3.add(betrin, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAbsensiQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbsensiQRActionPerformed
        // TODO add your handling code here:
        
    tampilPanel("QR");

    updateNavStyle(btnAbsensiQR);

    // Tombol catat disembunyikan pada mode QR
    bCatat.setVisible(false);

    jLabel3.setText("QR");
    jLabel4.setText(
        "Scan QR ID Card menggunakan USB Barcode Scanner."
    );

    updateKategoriPanel();
    
    }//GEN-LAST:event_btnAbsensiQRActionPerformed

    private void btnAbsensiManualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbsensiManualActionPerformed
        // TODO add your handling code here:
        
    tampilPanel("MANUAL");

    updateNavStyle(btnAbsensiManual);

    // Tombol catat hanya muncul pada mode Manual
    bCatat.setVisible(true);

    jLabel3.setText("Manual");
    jLabel4.setText(
        "Catat kehadiran santri secara manual."
    );

    updateKategoriPanel();
    
    }//GEN-LAST:event_btnAbsensiManualActionPerformed

    private void btnDiniyahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiniyahActionPerformed
        // TODO add your handling code here:

     pilihKategori("DINIYAH", btnDiniyah);

    }//GEN-LAST:event_btnDiniyahActionPerformed

    private void btnKegiatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKegiatanActionPerformed
        // TODO add your handling code here:
          pilihKategori("KEGIATAN", btnKegiatan);
    }//GEN-LAST:event_btnKegiatanActionPerformed

    private void btnSawirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSawirActionPerformed
        // TODO add your handling code here:
pilihKategori("SAWIR", btnSawir);

    }//GEN-LAST:event_btnSawirActionPerformed

    private void bCatatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bCatatActionPerformed
        // TODO add your handling code here:

    // Pastikan tombol hanya digunakan pada mode Manual
    if (panelManual == null) {
        return;
    }

    Date tanggal = getTanggalAktif();

    if (tanggal == null) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Silakan pilih tanggal absensi terlebih dahulu."
        );
        return;
    }

    Integer idPengaturan = null;
    String idJadwal = null;

    // Mengambil ID sesuai kategori
    if (kategoriAktif.equalsIgnoreCase("SAWIR")
            || kategoriAktif.equalsIgnoreCase("DINIYAH")) {

        idPengaturan = controller.cariIdPengaturan(kategoriAktif);

        if (idPengaturan == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Pengaturan " + kategoriAktif + " tidak ditemukan."
            );
            return;
        }

    } else if (kategoriAktif.equalsIgnoreCase("KEGIATAN")) {

        idJadwal = controller.cariIdJadwalKegiatan(tanggal);

        if (idJadwal == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Jadwal kegiatan untuk tanggal tersebut tidak ditemukan."
            );
            return;
        }

    }

    // Mengecek apakah ada baris tabel yang dipilih
    modelAbsensi dataEdit = panelManual.getAbsensiTerpilih();

    // Membuka popup
    java.awt.Frame parent = (java.awt.Frame)
            javax.swing.SwingUtilities.getWindowAncestor(this);

    popUp.PopUpCatatanKehadiran popup =
            new popUp.PopUpCatatanKehadiran(
                    parent,
                    true,
                    kategoriAktif,
                    idPengaturan,
                    idJadwal,
                    dataEdit
            );

    // Jika tambah, gunakan tanggal yang dipilih di panel utama
    if (dataEdit == null) {
        popup.setTanggalAwal(tanggal);
    }

    popup.setVisible(true);

    // Memperbarui tabel dan ringkasan setelah popup ditutup
    panelManual.refreshTable();
    refreshRingkasan();

    }//GEN-LAST:event_bCatatActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bCatat;
    private javax.swing.JPanel betrin;
    private javax.swing.JButton btnAbsensiManual;
    private javax.swing.JButton btnAbsensiQR;
    private javax.swing.JButton btnDiniyah;
    private javax.swing.JButton btnKegiatan;
    private javax.swing.JButton btnSawir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lAlfa;
    private javax.swing.JLabel lIzin;
    private javax.swing.JLabel lSakit;
    private javax.swing.JLabel lhadir;
    private javax.swing.JPanel pChild;
    private javax.swing.ButtonGroup switchabsensiGroup;
    private com.toedter.calendar.JDateChooser tTanggal;
    // End of variables declaration//GEN-END:variables
}
