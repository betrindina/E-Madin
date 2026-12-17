
package util;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.FontMetrics;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableCellRenderer;

public class RendererStatus extends DefaultTableCellRenderer {
 private Color warnaBadge;
    private Color warnaTeks;
    
    public RendererStatus() {
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
        setFont(new Font("Segoe UI", Font.BOLD, 11));
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        String status = value == null
                ? "" : value.toString().toUpperCase();

        setText(status);

        if (status.equals("AKTIF")) {
            warnaBadge = new Color(220, 252, 231);
            warnaTeks = new Color(22, 163, 74);

        } else if (status.equals("NONAKTIF")) {
            warnaBadge = new Color(254, 226, 226);
            warnaTeks = new Color(220, 38, 38);

        } else {
            warnaBadge = new Color(243, 244, 246);
            warnaTeks = new Color(75, 85, 99);
        }

        setBackground(isSelected
                ? table.getSelectionBackground()
                : table.getBackground());

        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Background sel tabel
            g2.setColor(getBackground());
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Menghitung ukuran badge mengikuti teks
            FontMetrics fm = g2.getFontMetrics(getFont());

            int lebarTeks = fm.stringWidth(getText());
            int lebarBadge = lebarTeks + 18;
            int tinggiBadge = 22;

            int x = (getWidth() - lebarBadge) / 2;
            int y = (getHeight() - tinggiBadge) / 2;

            // Menggambar badge oval
            g2.setColor(warnaBadge);
            g2.fillRoundRect(
                    x, y, lebarBadge, tinggiBadge,
                    20, 20
            );

            // Menggambar tulisan status
            g2.setFont(getFont());
            g2.setColor(warnaTeks);

            int posisiX = (getWidth() - lebarTeks) / 2;
            int posisiY = (getHeight() - fm.getHeight()) / 2
                    + fm.getAscent();

            g2.drawString(getText(), posisiX, posisiY);

        } finally {
            g2.dispose();
        }
    }
}
