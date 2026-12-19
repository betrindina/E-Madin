package view;

import javax.swing.UIManager;
import javax.swing.*;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UnsupportedLookAndFeelException;
import java.awt.CardLayout;
import popUp.popUpLogout;
import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FrameMain extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameMain.class.getName());

    /**
     * Creates new form FrameMain
     */
    public FrameMain() {
        initComponents();
        mulaiJamTanggal();

        //setActiveMenu(btnDashboard);
        pContent.setLayout(new java.awt.CardLayout());
// Mengatur warna tombol sidebar
        aturWarnaSidebar();

// Menampilkan panel dengan layout CardLayout
        pContent.setLayout(new java.awt.CardLayout());
        // Membuat panel
        PanelDashboard dashboard = new PanelDashboard();
        PanelDataSantri dataSantri = new PanelDataSantri();
        PanelAbsensiSantri absensiSantri = new PanelAbsensiSantri();
        PanelDataGuru dataguru = new PanelDataGuru();
        PanelDataKelasUtama dataKelas = new PanelDataKelasUtama();
        PanelJadwalKegiatan jadwalKegiatan = new PanelJadwalKegiatan();
        PanelManajemenPengguna pengguna = new PanelManajemenPengguna();
        PanelLaporan laporan = new PanelLaporan();
        PanelPengaturan pengaturan = new PanelPengaturan();
        PanelIdCardSantri idcard = new PanelIdCardSantri();

// Memasukkan panel ke pContent
        pContent.add(dashboard, "dashboard");
        pContent.add(dataSantri, "santri");
        pContent.add(absensiSantri, "absensiSantri");
        pContent.add(dataguru, "dataguru");
        pContent.add(dataKelas, "kelas");
        pContent.add(jadwalKegiatan, "jadwalKegiatan");
        pContent.add(pengguna, "pengguna");
        pContent.add(laporan, "laporan");
        pContent.add(pengaturan, "pengaturan");
        pContent.add(idcard, "idcard");
// Tampilan awal
        tampilPanel("dashboard");
    }

    private void aturWarnaSidebar() {

        Color warnaNormal = new Color(1, 87, 51);
        Color warnaHover = new Color(46, 125, 50);
        Color warnaSelected = new Color(255, 255, 255);

        Color teksNormal = new Color(255, 255, 255);
        Color teksSelected = new Color(1, 87, 51);

        JToggleButton[] tombolSidebar = {
            btnDashboard,
            btnDataSantri,
            btnDataKelas,
            btnDataGuru,
            btnIdCard,
            btnJadwalKegiatan,
            btnAbsensiSantri,
            btnLaporan,
            btnManajemenPengguna,
            btnPengaturan
        };

        for (JToggleButton tombol : tombolSidebar) {

            // Warna normal
            tombol.setBackground(warnaNormal);
            tombol.setForeground(teksNormal);
            tombol.setOpaque(false);
            tombol.setContentAreaFilled(true);

            // Bentuk tombol sidebar menjadi rounded
            tombol.putClientProperty(
                    "JButton.buttonType", "roundRect"
            );
            // Kembalikan border bawaan FlatLaf agar sudut tombol bisa rounded
            tombol.setBorder(UIManager.getBorder("Button.border"));

            // Pertahankan jarak teks dari sisi kiri
            tombol.setMargin(new java.awt.Insets(0, 10, 0, 0));
            // Styling FlatLaf untuk semua tombol sidebar
            tombol.putClientProperty(
                    "FlatLaf.style",
                    "arc: 15; borderWidth: 0; focusWidth: 0"
            );
            // Jangan hilangkan border FlatLaf
            tombol.setBorderPainted(true);
            tombol.setOpaque(false);
            tombol.setContentAreaFilled(true);

            // Matikan rollover bawaan agar tidak bertabrakan
            // dengan pengaturan warna hover manual
            tombol.setRolloverEnabled(false);

            // Warna saat tombol dipilih
            tombol.addItemListener(e -> {
                if (tombol.isSelected()) {
                    tombol.setBackground(warnaSelected);
                    tombol.setForeground(teksSelected);
                } else {
                    tombol.setBackground(warnaNormal);
                    tombol.setForeground(teksNormal);
                }
            });

            // Hover hijau muda tetap dipertahankan
            tombol.addMouseListener(new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    if (!tombol.isSelected()) {
                        tombol.setBackground(warnaHover);
                    }
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if (!tombol.isSelected()) {
                        tombol.setBackground(warnaNormal);
                    }
                }
            });
        }

        // Tombol Dashboard aktif saat aplikasi pertama dibuka
        btnDashboard.setSelected(true);
    }
    
    // ======================================
// MENAMPILKAN JAM DAN TANGGAL
// ======================================
private void mulaiJamTanggal() {

    // Format jam
    SimpleDateFormat formatJam =
            new SimpleDateFormat("HH:mm:ss");

    // Format tanggal bahasa Indonesia
    SimpleDateFormat formatTanggal =
            new SimpleDateFormat(
                    "EEEE, dd MMMM yyyy",
                    new Locale("id", "ID")
            );

    // Timer memperbarui jam setiap 1 detik
    Timer timer = new Timer(1000, e -> {

        Date sekarang = new Date();

        lJam.setText(formatJam.format(sekarang));
        lTanggal.setText(formatTanggal.format(sekarang));

    });

    // Tampilkan waktu langsung saat aplikasi dibuka
    Date sekarang = new Date();

    lJam.setText(formatJam.format(sekarang));
    lTanggal.setText(formatTanggal.format(sekarang));

    // Jalankan timer
    timer.start();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    private void tampilPanel(String namaPanel) {

        CardLayout cl = (CardLayout) pContent.getLayout();

        cl.show(pContent, namaPanel);

        pContent.revalidate();
        pContent.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ButtonSidebarGroup = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        pSideBar = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        btnDashboard = new javax.swing.JToggleButton();
        btnDataSantri = new javax.swing.JToggleButton();
        btnDataKelas = new javax.swing.JToggleButton();
        btnDataGuru = new javax.swing.JToggleButton();
        btnIdCard = new javax.swing.JToggleButton();
        btnJadwalKegiatan = new javax.swing.JToggleButton();
        btnAbsensiSantri = new javax.swing.JToggleButton();
        btnLaporan = new javax.swing.JToggleButton();
        jPanel4 = new javax.swing.JPanel();
        btnPengaturan = new javax.swing.JToggleButton();
        btnManajemenPengguna = new javax.swing.JToggleButton();
        jPanel7 = new javax.swing.JPanel();
        btnLogout = new javax.swing.JToggleButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        pTopBar = new javax.swing.JPanel();
        lJam = new javax.swing.JLabel();
        lTanggal = new javax.swing.JLabel();
        pContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new java.awt.BorderLayout());

        pSideBar.setBackground(new java.awt.Color(1, 87, 51));
        pSideBar.setPreferredSize(new java.awt.Dimension(220, 720));
        pSideBar.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(1, 87, 51));

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Logo E Madin.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("E-MADIN");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Madrasah Roudlotuth Tholibath");

        jPanel8.setBackground(new java.awt.Color(1, 87, 51));
        jPanel8.setMinimumSize(new java.awt.Dimension(230, 518));

        btnDashboard.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnDashboard);
        btnDashboard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Dashboard.png"))); // NOI18N
        btnDashboard.setText("Dashboard");
        btnDashboard.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboard.setIconTextGap(15);
        btnDashboard.setPreferredSize(new java.awt.Dimension(188, 34));
        btnDashboard.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Dashboard On.png"))); // NOI18N
        btnDashboard.addActionListener(this::btnDashboardActionPerformed);
        jPanel8.add(btnDashboard);

        btnDataSantri.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnDataSantri);
        btnDataSantri.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDataSantri.setForeground(new java.awt.Color(255, 255, 255));
        btnDataSantri.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Data Santri.png"))); // NOI18N
        btnDataSantri.setText("Data Santri");
        btnDataSantri.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnDataSantri.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDataSantri.setIconTextGap(15);
        btnDataSantri.setPreferredSize(new java.awt.Dimension(188, 34));
        btnDataSantri.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Data Santri On.png"))); // NOI18N
        btnDataSantri.addActionListener(this::btnDataSantriActionPerformed);
        jPanel8.add(btnDataSantri);

        btnDataKelas.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnDataKelas);
        btnDataKelas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDataKelas.setForeground(new java.awt.Color(255, 255, 255));
        btnDataKelas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Data Kelas.png"))); // NOI18N
        btnDataKelas.setText("Data Kelas");
        btnDataKelas.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnDataKelas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDataKelas.setIconTextGap(15);
        btnDataKelas.setPreferredSize(new java.awt.Dimension(188, 34));
        btnDataKelas.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Data Kelas On.png"))); // NOI18N
        btnDataKelas.addActionListener(this::btnDataKelasActionPerformed);
        jPanel8.add(btnDataKelas);

        btnDataGuru.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnDataGuru);
        btnDataGuru.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDataGuru.setForeground(new java.awt.Color(255, 255, 255));
        btnDataGuru.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Data Guru.png"))); // NOI18N
        btnDataGuru.setText("Data Guru");
        btnDataGuru.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnDataGuru.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDataGuru.setIconTextGap(15);
        btnDataGuru.setPreferredSize(new java.awt.Dimension(188, 34));
        btnDataGuru.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Data Guru On.png"))); // NOI18N
        btnDataGuru.addActionListener(this::btnDataGuruActionPerformed);
        jPanel8.add(btnDataGuru);

        btnIdCard.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnIdCard);
        btnIdCard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnIdCard.setForeground(new java.awt.Color(255, 255, 255));
        btnIdCard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon ID Card Santri.png"))); // NOI18N
        btnIdCard.setText("ID Card Santri");
        btnIdCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnIdCard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnIdCard.setIconTextGap(15);
        btnIdCard.setPreferredSize(new java.awt.Dimension(188, 34));
        btnIdCard.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon ID CARD On.png"))); // NOI18N
        btnIdCard.addActionListener(this::btnIdCardActionPerformed);
        jPanel8.add(btnIdCard);

        btnJadwalKegiatan.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnJadwalKegiatan);
        btnJadwalKegiatan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnJadwalKegiatan.setForeground(new java.awt.Color(255, 255, 255));
        btnJadwalKegiatan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Jadwal Kegiatan.png"))); // NOI18N
        btnJadwalKegiatan.setText("Jadwal Kegiatan");
        btnJadwalKegiatan.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnJadwalKegiatan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnJadwalKegiatan.setIconTextGap(15);
        btnJadwalKegiatan.setPreferredSize(new java.awt.Dimension(188, 34));
        btnJadwalKegiatan.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Jadwal Kegiatan On.png"))); // NOI18N
        btnJadwalKegiatan.addActionListener(this::btnJadwalKegiatanActionPerformed);
        jPanel8.add(btnJadwalKegiatan);

        btnAbsensiSantri.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnAbsensiSantri);
        btnAbsensiSantri.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAbsensiSantri.setForeground(new java.awt.Color(255, 255, 255));
        btnAbsensiSantri.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Absensi Santri.png"))); // NOI18N
        btnAbsensiSantri.setText("Absensi Santri");
        btnAbsensiSantri.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnAbsensiSantri.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAbsensiSantri.setIconTextGap(15);
        btnAbsensiSantri.setPreferredSize(new java.awt.Dimension(188, 34));
        btnAbsensiSantri.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Absensi Santri On.png"))); // NOI18N
        btnAbsensiSantri.addActionListener(this::btnAbsensiSantriActionPerformed);
        jPanel8.add(btnAbsensiSantri);

        btnLaporan.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnLaporan);
        btnLaporan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLaporan.setForeground(new java.awt.Color(255, 255, 255));
        btnLaporan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Laporan.png"))); // NOI18N
        btnLaporan.setText("Laporan");
        btnLaporan.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnLaporan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLaporan.setIconTextGap(15);
        btnLaporan.setPreferredSize(new java.awt.Dimension(188, 34));
        btnLaporan.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Laporan On.png"))); // NOI18N
        btnLaporan.addActionListener(this::btnLaporanActionPerformed);
        jPanel8.add(btnLaporan);

        jPanel4.setBackground(new java.awt.Color(1, 87, 51));
        jPanel4.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(255, 255, 255)));

        btnPengaturan.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnPengaturan);
        btnPengaturan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPengaturan.setForeground(new java.awt.Color(255, 255, 255));
        btnPengaturan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Pengaturan.png"))); // NOI18N
        btnPengaturan.setText("Pengaturan");
        btnPengaturan.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnPengaturan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPengaturan.setIconTextGap(15);
        btnPengaturan.setPreferredSize(new java.awt.Dimension(188, 34));
        btnPengaturan.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Pengaturan On.png"))); // NOI18N
        btnPengaturan.addActionListener(this::btnPengaturanActionPerformed);

        btnManajemenPengguna.setBackground(new java.awt.Color(1, 87, 51));
        ButtonSidebarGroup.add(btnManajemenPengguna);
        btnManajemenPengguna.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnManajemenPengguna.setForeground(new java.awt.Color(255, 255, 255));
        btnManajemenPengguna.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Manajemen Pengguna.png"))); // NOI18N
        btnManajemenPengguna.setText("Manajemen Pengguna");
        btnManajemenPengguna.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnManajemenPengguna.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnManajemenPengguna.setIconTextGap(15);
        btnManajemenPengguna.setPreferredSize(new java.awt.Dimension(188, 34));
        btnManajemenPengguna.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Manajemen Pengguna On.png"))); // NOI18N
        btnManajemenPengguna.addActionListener(this::btnManajemenPenggunaActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnManajemenPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnPengaturan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnManajemenPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(btnPengaturan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jPanel8.add(jPanel4);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(5, 5, 5)
                        .addComponent(jLabel8))
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 518, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pSideBar.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel7.setBackground(new java.awt.Color(1, 87, 51));

        btnLogout.setBackground(new java.awt.Color(254, 226, 226));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(185, 28, 28));
        btnLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/emadin/asset/Icon Log Out.png"))); // NOI18N
        btnLogout.setText("Log Out");
        btnLogout.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));
        btnLogout.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLogout.setIconTextGap(15);
        btnLogout.setPreferredSize(new java.awt.Dimension(188, 34));
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        jPanel5.setBackground(new java.awt.Color(37, 111, 80));
        jPanel5.setPreferredSize(new java.awt.Dimension(188, 59));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("TAHUN AJARAN");
        jLabel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("2026/2027");
        jLabel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 230, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel7Layout.createSequentialGroup()
                    .addGap(21, 21, 21)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(21, 21, 21)))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 117, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel7Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pSideBar.add(jPanel7, java.awt.BorderLayout.PAGE_END);

        jPanel1.add(pSideBar, java.awt.BorderLayout.LINE_START);

        jPanel2.setLayout(new java.awt.BorderLayout());

        pTopBar.setBackground(new java.awt.Color(255, 255, 255));
        pTopBar.setPreferredSize(new java.awt.Dimension(1060, 72));

        lJam.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lJam.setForeground(new java.awt.Color(60, 63, 65));
        lJam.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lJam.setText("00 : 00");
        lJam.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lJam.setPreferredSize(new java.awt.Dimension(205, 26));

        lTanggal.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lTanggal.setForeground(new java.awt.Color(60, 63, 65));
        lTanggal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lTanggal.setText("Rabu,21 Oktober 2026");
        lTanggal.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lTanggal.setPreferredSize(new java.awt.Dimension(205, 26));

        javax.swing.GroupLayout pTopBarLayout = new javax.swing.GroupLayout(pTopBar);
        pTopBar.setLayout(pTopBarLayout);
        pTopBarLayout.setHorizontalGroup(
            pTopBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTopBarLayout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(pTopBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pTopBarLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lJam, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(797, Short.MAX_VALUE))
        );
        pTopBarLayout.setVerticalGroup(
            pTopBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTopBarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lJam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jPanel2.add(pTopBar, java.awt.BorderLayout.PAGE_START);

        pContent.setBackground(new java.awt.Color(248, 250, 247));

        javax.swing.GroupLayout pContentLayout = new javax.swing.GroupLayout(pContent);
        pContent.setLayout(pContentLayout);
        pContentLayout.setHorizontalGroup(
            pContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1060, Short.MAX_VALUE)
        );
        pContentLayout.setVerticalGroup(
            pContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 654, Short.MAX_VALUE)
        );

        jPanel2.add(pContent, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // TODO add your handling code here:
        tampilPanel("dashboard");
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnDataSantriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataSantriActionPerformed
        // TODO add your handling code here:
        tampilPanel("santri");
    }//GEN-LAST:event_btnDataSantriActionPerformed

    private void btnDataKelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataKelasActionPerformed
        // TODO add your handling code here:
        tampilPanel("kelas");
    }//GEN-LAST:event_btnDataKelasActionPerformed

    private void btnDataGuruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataGuruActionPerformed
        // TODO add your handling code here:
        tampilPanel("dataguru");
    }//GEN-LAST:event_btnDataGuruActionPerformed

    private void btnIdCardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIdCardActionPerformed
        // TODO add your handling code here:
        tampilPanel("idcard");
    }//GEN-LAST:event_btnIdCardActionPerformed

    private void btnJadwalKegiatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJadwalKegiatanActionPerformed
        // TODO add your handling code here:
        tampilPanel("jadwalKegiatan");
    }//GEN-LAST:event_btnJadwalKegiatanActionPerformed

    private void btnAbsensiSantriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbsensiSantriActionPerformed
        // TODO add your handling code here:
        tampilPanel("absensiSantri");
    }//GEN-LAST:event_btnAbsensiSantriActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        // TODO add your handling code here:
        tampilPanel("laporan");
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnManajemenPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManajemenPenggunaActionPerformed
        // TODO add your handling code here:
        tampilPanel("pengguna");
    }//GEN-LAST:event_btnManajemenPenggunaActionPerformed

    private void btnPengaturanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPengaturanActionPerformed
        // TODO add your handling code here:
        tampilPanel("pengaturan");
    }//GEN-LAST:event_btnPengaturanActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here: 
    popUpLogout popup = new popUpLogout(this, true);
    popup.setLocationRelativeTo(this);
    popup.setVisible(true);
    }//GEN-LAST:event_btnLogoutActionPerformed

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
            UIManager.put("Button.arc", 15);
            UIManager.put("TextComponent.arc", 15);
            UIManager.put("Button.borderWidth", 1);
            UIManager.put("Component.borderWidth", 1);
            UIManager.put("Component.focusWidth", 0);
            UIManager.put("Component.innerFocusWidth", 0);

            UIManager.setLookAndFeel(new FlatLightLaf());

        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrameMain().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup ButtonSidebarGroup;
    private javax.swing.JToggleButton btnAbsensiSantri;
    private javax.swing.JToggleButton btnDashboard;
    private javax.swing.JToggleButton btnDataGuru;
    private javax.swing.JToggleButton btnDataKelas;
    private javax.swing.JToggleButton btnDataSantri;
    private javax.swing.JToggleButton btnIdCard;
    private javax.swing.JToggleButton btnJadwalKegiatan;
    private javax.swing.JToggleButton btnLaporan;
    private javax.swing.JToggleButton btnLogout;
    private javax.swing.JToggleButton btnManajemenPengguna;
    private javax.swing.JToggleButton btnPengaturan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lJam;
    private javax.swing.JLabel lTanggal;
    private javax.swing.JPanel pContent;
    private javax.swing.JPanel pSideBar;
    private javax.swing.JPanel pTopBar;
    // End of variables declaration//GEN-END:variables
}
