import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Splash screen with background color and text
        JFrame splash = new JFrame();
        splash.setUndecorated(true);
        splash.setSize(600, 400);
        splash.setLocationRelativeTo(null);
        splash.getContentPane().setBackground(Color.decode("#ef476f"));
        splash.setLayout(null);

        JLabel splashText = new JLabel(" Welcome to Disney Chat! ", SwingConstants.CENTER);
        splashText.setFont(new Font("Comic Sans MS", Font.BOLD, 28));
        splashText.setForeground(Color.decode("#fdf0d5"));
        splashText.setBounds(0, 150, 600, 50);
        splash.add(splashText);
        splash.setVisible(true);

        // Simple bouncing animation
        new Thread(() -> {
            int dy = 1;
            for (int i = 0; i < 100; i++) { // ~2 seconds of bouncing
                Point p = splashText.getLocation();
                if (p.y >= 180 || p.y <= 120) dy *= -1;
                splashText.setLocation(p.x, p.y + dy);
                try { Thread.sleep(20); } catch (InterruptedException ignored) {}
            }
            splash.dispose(); // Close splash
            SwingUtilities.invokeLater(Main::showMainMenu); // Show main menu
        }).start();
    }

    private static void showMainMenu() {
        JFrame frame = new JFrame("Disney Chat App");
        frame.setSize(400, 300); // Slightly taller to fit 3 buttons
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4,1)); // 4 rows: label + 3 buttons

        JLabel label = new JLabel("Choose your chat mode:", SwingConstants.CENTER);
        label.setFont(new Font("Comic Sans MS", Font.BOLD, 16));

        JButton botButton = new JButton("a) Chat with SabrinaBot");
        JButton p2pButton = new JButton("b) Peer-to-Peer chat (Mickey & Minnie)");
        JButton charliButton = new JButton("c) Chat with Charli(AI Bot)");

        botButton.setBackground(Color.decode("#F9DBBD"));
        p2pButton.setBackground(Color.decode("#FEE2E2"));
        charliButton.setBackground(Color.decode("#CBEED6"));

        botButton.addActionListener(e -> {
            new SabrinaBot();
            frame.dispose();
        });

        p2pButton.addActionListener(e -> {
            String[] options = {"Start as Mickey (Server)", "Start as Minnie (Client)"};
            int choice = JOptionPane.showOptionDialog(null, "Choose role:",
                    "P2P Setup", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                    null, options, options[0]);
            if(choice == 0) new Server();
            else if(choice == 1) new Client();
            frame.dispose();
        });

        charliButton.addActionListener(e -> {
            new Charli(); // Launch Charli AI
            frame.dispose();
        });

        frame.add(label);
        frame.add(botButton);
        frame.add(p2pButton);
        frame.add(charliButton);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
