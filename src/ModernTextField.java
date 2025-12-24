import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class ModernTextField extends JTextField {
    private boolean isFocused = false;

    public ModernTextField(String placeholder) {
        setOpaque(false);
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
        setCaretColor(Color.WHITE);

        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Background
        g2.setColor(new Color(255, 255, 255, 20));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

        // Bottom Border Animation
        if (isFocused) {
            g2.setColor(new Color(236, 72, 153)); // Pink
            g2.setStroke(new BasicStroke(2f));
        } else {
            g2.setColor(new Color(255, 255, 255, 100));
            g2.setStroke(new BasicStroke(1f));
        }
        g2.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);

        super.paintComponent(g);
    }
}
