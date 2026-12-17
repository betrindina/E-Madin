
package util;

import java.awt.Color;
import java.awt.Component;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;

public class RendererFotoNama extends JLabel implements TableCellRenderer {

    private int kolomFoto;
    private Map<String, CircularImageIcon> cacheFoto = new HashMap<>();

    public RendererFotoNama(int kolomFoto) {
        this.kolomFoto = kolomFoto;

        setOpaque(true);
        setHorizontalAlignment(SwingConstants.LEFT);
        setVerticalAlignment(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.RIGHT);
        setIconTextGap(10);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        setText(value == null ? "" : value.toString());
        setIcon(null);

        int barisModel = table.convertRowIndexToModel(row);
        Object path = table.getModel().getValueAt(barisModel, kolomFoto);

        if (path != null && !path.toString().isEmpty()) {
            String lokasiFoto = path.toString();

            try {
                CircularImageIcon icon = cacheFoto.get(lokasiFoto);

                if (icon == null) {
                    File file = new File(
                            System.getProperty("user.dir"),
                            lokasiFoto
                    );

                    BufferedImage gambar = ImageIO.read(file);

                    if (gambar != null) {
                        icon = new CircularImageIcon(gambar, 36);
                        cacheFoto.put(lokasiFoto, icon);
                    }
                }

                setIcon(icon);

            } catch (Exception e) {
                setIcon(null);
            }
        }

        if (isSelected) {
            setBackground(table.getSelectionBackground());
            setForeground(table.getSelectionForeground());
        } else {
            setBackground(table.getBackground());
            setForeground(table.getForeground());
        }

        return this;
    }
}
