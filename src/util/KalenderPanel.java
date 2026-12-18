/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package util;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.FlowLayout;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.DayOfWeek;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class KalenderPanel extends javax.swing.JPanel {

    private YearMonth bulan;
    private LocalDate tanggalDipilih;

    private JLabel lblBulan;
    private JPanel pTanggal;

    // Menyimpan tanggal yang memiliki kegiatan
    private final Set<LocalDate> tanggalKegiatan = new HashSet<>();

    // Warna kalender
    private final Color HIJAU = Color.decode("#00613E");
    private final Color PUTIH = Color.WHITE;
    private final Color TEKS = Color.decode("#263238");
    private final Color ABU = Color.decode("#667085");
    private final Color MERAH = Color.decode("#DC2626");
    private final Color HIJAU_LUAR = Color.decode("#A0B5A5");

    public KalenderPanel() {

        bulan = YearMonth.now();
        tanggalDipilih = LocalDate.now();

        setLayout(new BorderLayout(10, 15));
        setBackground(PUTIH);
        setPreferredSize(new Dimension(400, 463));

        setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        buatHeader();

        pTanggal = new JPanel(
            new GridLayout(7, 7, 5, 5)
        );

        pTanggal.setBackground(PUTIH);

        add(pTanggal, BorderLayout.CENTER);

        tampilkanKalender();
    }

    // Menerima tanggal kegiatan dari database
    public void setTanggalKegiatan(Set<LocalDate> daftarTanggal) {

        tanggalKegiatan.clear();

        if (daftarTanggal != null) {
            tanggalKegiatan.addAll(daftarTanggal);
        }

        tampilkanKalender();
    }

    // Mengambil bulan dan tahun yang sedang ditampilkan
    public YearMonth getBulan() {
        return bulan;
    }

    // Mengambil tanggal yang sedang dipilih
    public LocalDate getTanggalDipilih() {
        return tanggalDipilih;
    }

    private void buatHeader() {

        JPanel pHeader = new JPanel(new BorderLayout());
        pHeader.setBackground(PUTIH);

        lblBulan = new JLabel();

        lblBulan.setFont(
            new Font("SansSerif", Font.BOLD, 17)
        );

        lblBulan.setForeground(TEKS);

        JButton btnSebelumnya = new JButton("‹");
        JButton btnBerikutnya = new JButton("›");

        aturTombolNavigasi(btnSebelumnya);
        aturTombolNavigasi(btnBerikutnya);

        // Navigasi bulan sebelumnya
        btnSebelumnya.addActionListener(e -> {

            YearMonth bulanLama = bulan;

            bulan = bulan.minusMonths(1);

            tampilkanKalender();

            firePropertyChange(
                "bulanBerubah",
                bulanLama,
                bulan
            );
        });

        // Navigasi bulan berikutnya
        btnBerikutnya.addActionListener(e -> {

            YearMonth bulanLama = bulan;

            bulan = bulan.plusMonths(1);

            tampilkanKalender();

            firePropertyChange(
                "bulanBerubah",
                bulanLama,
                bulan
            );
        });

        JPanel pNavigasi = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 5, 0)
        );

        pNavigasi.setBackground(PUTIH);
        pNavigasi.add(btnSebelumnya);
        pNavigasi.add(btnBerikutnya);

        pHeader.add(lblBulan, BorderLayout.WEST);
        pHeader.add(pNavigasi, BorderLayout.EAST);

        add(pHeader, BorderLayout.NORTH);
    }

    private void aturTombolNavigasi(JButton tombol) {

        tombol.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );

        tombol.setForeground(ABU);
        tombol.setBackground(PUTIH);
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setContentAreaFilled(false);

        tombol.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    private void tampilkanKalender() {

        pTanggal.removeAll();

        // Nama bulan dan tahun
        lblBulan.setText(
            bulan.format(
                DateTimeFormatter.ofPattern(
                    "MMMM yyyy",
                    new Locale("id", "ID")
                )
            )
        );

        // Header nama hari
        String[] hari = {
            "Sen", "Sel", "Rab",
            "Kam", "Jum", "Sab", "Min"
        };

        for (int i = 0; i < hari.length; i++) {

            JLabel label = new JLabel(
                hari[i],
                SwingConstants.CENTER
            );

            label.setFont(
                new Font("SansSerif", Font.BOLD, 11)
            );

            label.setForeground(i == 6 ? MERAH : ABU);

            pTanggal.add(label);
        }

        // Menghitung tanggal awal kalender
        LocalDate tanggalAwal = bulan.atDay(1);

        int offset =
            tanggalAwal.getDayOfWeek().getValue() - 1;

        LocalDate tanggalMulai =
            tanggalAwal.minusDays(offset);

        // Membuat 42 kotak tanggal
        for (int i = 0; i < 42; i++) {

            LocalDate tanggalIni =
                tanggalMulai.plusDays(i);

            boolean adaKegiatan =
                tanggalKegiatan.contains(tanggalIni);

            boolean bulanAktif =
                YearMonth.from(tanggalIni).equals(bulan);

            boolean hariMinggu =
                tanggalIni.getDayOfWeek() == DayOfWeek.SUNDAY;

            boolean dipilih =
                tanggalIni.equals(tanggalDipilih);

            // Panel setiap tanggal
            JPanel pTanggalItem = new JPanel(
                new BorderLayout(0, 0)
            );

            pTanggalItem.setBackground(PUTIH);

            // Tombol angka tanggal
            JButton tombol = new JButton(
                String.valueOf(tanggalIni.getDayOfMonth())
            );

            tombol.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
            );

            tombol.setFocusPainted(false);
            tombol.setBorderPainted(false);
            tombol.setContentAreaFilled(false);

            tombol.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            if (!bulanAktif) {
                tombol.setForeground(HIJAU_LUAR);
            } else if (hariMinggu) {
                tombol.setForeground(MERAH);
            } else {
                tombol.setForeground(TEKS);
            }

            // Tanggal terpilih
            if (dipilih) {
                pTanggalItem.setBackground(HIJAU);
                tombol.setForeground(PUTIH);

                tombol.setFont(
                    new Font("SansSerif", Font.BOLD, 12)
                );
            }

            pTanggalItem.add(tombol, BorderLayout.CENTER);

            // Titik hijau jika ada kegiatan
            if (adaKegiatan) {

                JLabel titik = new JLabel("●");

                titik.setHorizontalAlignment(
                    SwingConstants.CENTER
                );

                titik.setFont(
                    new Font("SansSerif", Font.BOLD, 9)
                );

                titik.setForeground(
                    dipilih ? PUTIH : HIJAU
                );

                pTanggalItem.add(titik, BorderLayout.SOUTH);
            }

            // Klik tanggal
            tombol.addActionListener(e -> {

                YearMonth bulanLama = bulan;

                tanggalDipilih = tanggalIni;
                bulan = YearMonth.from(tanggalIni);

                // Memberitahu PanelJadwalKegiatan
                // jika bulan berubah
                if (!bulanLama.equals(bulan)) {

                    firePropertyChange(
                        "bulanBerubah",
                        bulanLama,
                        bulan
                    );
                }

                firePropertyChange(
                    "tanggalDipilih",
                    null,
                    tanggalDipilih
                );

                tampilkanKalender();
            });

            pTanggal.add(pTanggalItem);
        }

        pTanggal.revalidate();
        pTanggal.repaint();
    }
}
