package controller;
import models.modelSantri;
import view.PanelDataSantri;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author HP 14s Ryzen
 */
public class controllerSantri {
    private PanelDataSantri view;
    private modelSantri model;

    public controllerSantri(PanelDataSantri view) {
        this.view = view;
        this.model = new modelSantri();
    }

    // Mengambil data santri dari model
    public void tampilDataSantri() {

        List<modelSantri> daftar = model.tampilSemua();

        // Mengirim data ke View untuk ditampilkan
        view.tampilkanDataSantri(daftar);
    }
     // Menangani aksi pada tabel santri
    public void aksiSantri(int baris, String aksi) {

        String idSantri = view.getIdSantri(baris);

        switch (aksi) {

            case "hapus":

                int konfirmasi = JOptionPane.showConfirmDialog(
                        view,
                        "Yakin ingin menghapus data santri ini?",
                        "Konfirmasi Hapus",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {

                    // Menggunakan constructor agar UUID tidak berubah
                    modelSantri santri = new modelSantri(
                            idSantri, null, null, null, null, null
                    );

                    if (santri.hapus()) {
                        JOptionPane.showMessageDialog(
                                view,
                                "Data santri berhasil dihapus."
                        );

                        tampilDataSantri();

                    } else {
                        JOptionPane.showMessageDialog(
                                view,
                                "Data santri gagal dihapus."
                        );
                    }
                }
                break;

            case "ubah":
                // Akan dihubungkan dengan PopUpEditSantri
                break;

            case "detail":
                // Akan dihubungkan dengan tampilan detail santri
                break;
        }
    }
}
