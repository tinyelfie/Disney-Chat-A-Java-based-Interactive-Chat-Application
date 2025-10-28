import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.text.*;
import java.util.*;
import org.json.*;

public class Charli implements ActionListener {

    JTextField text;
    JPanel chatContainer;
    static Box vertical = Box.createVerticalBox();
    static JFrame f = new JFrame();

    Color[] currentTheme = new Color[]{
            Color.decode("#FF9F1C"), Color.decode("#FFBF69"), Color.decode("#FFFFFF"),
            Color.decode("#CBF3F0"), Color.decode("#2EC4B6")
    };

    Color bgColor = currentTheme[2];
    Color headerStart = currentTheme[0];
    Color headerEnd = currentTheme[1];
    Color bubbleSent = currentTheme[0];
    Color bubbleRecv = currentTheme[3];
    Color accentColor = currentTheme[4];
    Color darkColor = Color.decode("#450920");

    JLabel typingIndicator;

    // Google Custom Search API Keys
    final String API_KEY = "AIzaSyDMetEud76eIyy8Zhhc1l2NcFb_tnOnODU"; // 🔹 replace with your key
    final String CX = "b233144bb604c4d01";       // 🔹 replace with your search engine ID

    public Charli() {
        f.setLayout(null);

        // Header
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, headerStart, getWidth(), getHeight(), headerEnd);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        header.setBounds(0, 0, 450, 70);
        header.setLayout(null);
        f.add(header);

        // Close Button
        JLabel close = new JLabel("Close");
        close.setBounds(410, 15, 40, 30);
        close.setForeground(Color.WHITE);
        close.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        header.add(close);
        close.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { System.exit(0); }
            public void mouseEntered(MouseEvent e) { close.setForeground(Color.RED); }
            public void mouseExited(MouseEvent e) { close.setForeground(Color.WHITE); }
        });

        // Settings Button
        JLabel settings = new JLabel("Settings");
        settings.setBounds(340, 15, 70, 30);
        settings.setForeground(Color.WHITE);
        settings.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        header.add(settings);
        settings.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { settings.setForeground(Color.YELLOW); }
            public void mouseExited(MouseEvent e) { settings.setForeground(Color.WHITE); }
            public void mouseClicked(MouseEvent e) {
                String[] options = {"Sweet Summer Melody","Ocean Breeze","Peach Sorbet","Pastel Dreams","Default"};
                String choice = (String) JOptionPane.showInputDialog(f,"Choose a theme","Theme",
                        JOptionPane.PLAIN_MESSAGE,null,options,"Default");
                if(choice != null) changeTheme(choice);
            }
        });

        // Bot name
        JLabel name = new JLabel("Charli");
        name.setBounds(20, 18, 200, 20);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        header.add(name);

        JLabel status = new JLabel("Online");
        status.setBounds(20, 38, 200, 20);
        status.setForeground(new Color(255,255,255,200));
        status.setFont(new Font("Comic Sans MS", Font.PLAIN, 13));
        header.add(status);

        // Scrollable Chat Panel
        chatContainer = new JPanel();
        chatContainer.setLayout(new BoxLayout(chatContainer, BoxLayout.Y_AXIS));
        chatContainer.setBackground(bgColor);

        JScrollPane scrollPane = new JScrollPane(chatContainer);
        scrollPane.setBounds(5, 75, 440, 540);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        f.add(scrollPane);

        // Typing indicator (left side)
        typingIndicator = new JLabel("   ");
        typingIndicator.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        typingIndicator.setForeground(darkColor);
        typingIndicator.setBounds(5, 620, 400, 25);
        f.add(typingIndicator);

        // Input field
        text = new JTextField();
        text.setBounds(5, 655, 310, 40);
        text.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));
        text.setBorder(new LineBorder(accentColor,2,true));
        f.add(text);

        // Send button
        JButton send = new JButton("Send");
        send.setBounds(320, 655, 123, 40);
        send.setBackground(accentColor);
        send.setForeground(Color.WHITE);
        send.setFont(new Font("Comic Sans MS", Font.BOLD,16));
        send.addActionListener(this);
        send.setFocusPainted(false);
        send.setBorder(new LineBorder(darkColor,2,true));
        f.add(send);

        text.addActionListener(this);

        f.setSize(450,700);
        f.setLocation(200,50);
        f.setUndecorated(true);
        f.getContentPane().setBackground(bgColor);
        f.setVisible(true);

        addMessage("Hey! I’m Charli — your search assistant. Ask me anything!", false);
    }

    // Adds a message to chat area
    public void addMessage(String msg, boolean sentByUser) {
        JPanel messagePanel = formatLabel(msg, sentByUser);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(messagePanel, sentByUser ? BorderLayout.LINE_END : BorderLayout.LINE_START);
        chatContainer.add(wrapper);
        chatContainer.add(Box.createVerticalStrut(15));
        chatContainer.revalidate();
        chatContainer.repaint();
    }

    // Bubble formatter
    public JPanel formatLabel(String text, boolean sentByUser){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel output = new JLabel("<html><p style='width:180px'>"+text+"</p></html>");
        output.setFont(new Font("Comic Sans MS",Font.PLAIN,16));
        output.setOpaque(true);
        output.setBackground(sentByUser ? bubbleSent : bubbleRecv);
        output.setForeground(sentByUser ? Color.WHITE : darkColor);
        output.setBorder(new CompoundBorder(
                new EmptyBorder(10,10,10,10),
                new LineBorder(new Color(0,0,0,50),1,true)
        ));
        panel.add(output);

        JLabel time = new JLabel(new SimpleDateFormat("HH:mm").format(new Date()));
        time.setFont(new Font("Comic Sans MS",Font.PLAIN,12));
        time.setForeground(darkColor);
        panel.add(time);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        String msg = text.getText();
        if(msg.trim().isEmpty()) return;

        addMessage(msg,true);
        text.setText("");
        text.requestFocus();

        typingIndicator.setText("searching...");
        javax.swing.Timer timer = new javax.swing.Timer(1000, ev -> {
            typingIndicator.setText("   ");
            addMessage(searchGoogle(msg), false);
        });
        timer.setRepeats(false);
        timer.start();
    }

    // Calls Google Custom Search API
    private String searchGoogle(String query) {
        try {
            String encoded = URLEncoder.encode(query, "UTF-8");
            String urlStr = "https://www.googleapis.com/customsearch/v1?key=" + API_KEY + "&cx=" + CX + "&q=" + encoded;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) response.append(line);
            reader.close();

            JSONObject json = new JSONObject(response.toString());
            JSONArray items = json.getJSONArray("items");

            StringBuilder results = new StringBuilder("<html>");
            for (int i = 0; i < Math.min(3, items.length()); i++) {
                JSONObject item = items.getJSONObject(i);
                results.append("🔹 <b>")
                        .append(item.getString("title"))
                        .append("</b><br>")
                        .append(item.getString("snippet"))
                        .append("<br><a href='")
                        .append(item.getString("link"))
                        .append("'>")
                        .append(item.getString("link"))
                        .append("</a><br><br>");
            }
            results.append("</html>");
            return results.toString();

        } catch (Exception ex) {
            ex.printStackTrace();
            return "Sorry 😢 I couldn’t find results right now.";
        }
    }

    // Theme changer
    private void changeTheme(String choice){
        switch(choice){
            case "Sweet Summer Melody":
                currentTheme = new Color[]{Color.decode("#f6bd60"),Color.decode("#f7ede2"),
                        Color.decode("#f5cac3"),Color.decode("#84a59d"),Color.decode("#f28482")};
                break;
            case "Ocean Breeze":
                currentTheme = new Color[]{Color.decode("#03045e"),Color.decode("#0077b6"),
                        Color.decode("#00b4d8"),Color.decode("#90e0ef"),Color.decode("#caf0f8")};
                break;
            case "Peach Sorbet":
                currentTheme = new Color[]{Color.decode("#f08080"),Color.decode("#f4978e"),
                        Color.decode("#f8ad9d"),Color.decode("#fbc4ab"),Color.decode("#ffdab9")};
                break;
            case "Pastel Dreams":
                currentTheme = new Color[]{Color.decode("#ff99c8"),Color.decode("#fcf6bd"),
                        Color.decode("#d0f4de"),Color.decode("#a9def9"),Color.decode("#e4c1f9")};
                break;
            default:
                currentTheme = new Color[]{Color.decode("#ff9f1c"),Color.decode("#ffbf69"),
                        Color.decode("#ffffff"),Color.decode("#cbf3f0"),Color.decode("#2ec4b6")};
        }

        headerStart = currentTheme[0];
        headerEnd = currentTheme[1];
        bubbleSent = currentTheme[0];
        bubbleRecv = currentTheme[3];
        accentColor = currentTheme[4];
        bgColor = currentTheme[2];

        chatContainer.setBackground(bgColor);
        text.setBorder(new LineBorder(accentColor,2,true));
        f.getContentPane().setBackground(bgColor);
        f.repaint();
    }

    public static void main(String[] args){
        new Charli();
    }
}
