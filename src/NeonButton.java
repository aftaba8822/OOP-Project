import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class NeonButton extends JButton {
    private Color baseColor1 = new Color(236, 72, 153); // Pink
    private Color baseColor2 = new Color(139, 92, 246); // Violet
    private boolean isHovered = false;

    public NeonButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 14));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isHovered) {
            // Glow Effect
            g2.setColor(new Color(236, 72, 153, 100));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

            GradientPaint gp = new GradientPaint(0, 0, baseColor1, getWidth(), getHeight(), baseColor2);
            g2.setPaint(gp);
            g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 30, 30);
        } else {
            // Normal State (Glassy)
            g2.setColor(new Color(255, 255, 255, 30));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

            g2.setColor(new Color(255, 255, 255, 100));
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
        }

        // Text
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getAscent()) / 2 - 4;
        g2.setColor(Color.WHITE);
        g2.drawString(getText(), x, y);
    }
}
