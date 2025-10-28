import javax.swing.*;
import java.awt.*;

public class Utils {

    // 🎨 Disney Color Palette
    public static final Color COLOR1 = Color.decode("#F9DBBD");
    public static final Color COLOR2 = Color.decode("#FEE2E2");
    public static final Color COLOR3 = Color.decode("#C1FBA4");
    public static final Color COLOR4 = Color.decode("#A0E7E5");
    public static final Color COLOR5 = Color.decode("#B4F8C8");

    public static final Color[] COLORS = {COLOR1, COLOR2, COLOR3, COLOR4, COLOR5};

    // 🖌 Shared Font
    public static final Font CHAT_FONT = new Font("Comic Sans MS", Font.PLAIN, 14);
    public static final Font TITLE_FONT = new Font("Comic Sans MS", Font.BOLD, 16);

    // 🌟 Method to create a rounded JLabel chat bubble with random Disney color
    public static JLabel createBubble(String msg, boolean isUser) {
        JLabel label = new JLabel("<html><p style='width:200px;'>"+msg+"</p></html>");
        label.setOpaque(true);
        label.setBackground(COLORS[(int)(Math.random()*COLORS.length)]);
        label.setFont(CHAT_FONT);
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        label.setForeground(Color.BLACK);
        label.setHorizontalAlignment(isUser ? SwingConstants.RIGHT : SwingConstants.LEFT);
        label.setVerticalAlignment(SwingConstants.TOP);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10),
                label.getBorder()
        ));
        return label;
    }

    // 🎨 Optional: Gradient top bar panel
    public static JPanel createGradientTopBar(String title) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, COLOR1,
                        getWidth(), getHeight(), COLOR2
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setPreferredSize(new Dimension(0, 50));
        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);
        panel.setLayout(new BorderLayout());
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

}
