import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import java.util.*;
import java.net.*;
import java.io.*;

public class Server implements ActionListener {

    JTextField text;
    JPanel chatArea;
    static Box vertical = Box.createVerticalBox();
    static JFrame f;
    static DataOutputStream dout;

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

    public Server() {
        f = new JFrame();
        f.setLayout(null);

        // Header
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,headerStart,getWidth(),getHeight(),headerEnd);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0,0,getWidth(),getHeight(),20,20);
            }
        };
        header.setBounds(0,0,450,70);
        header.setLayout(null);
        f.add(header);

        JLabel close = new JLabel("Close");
        close.setBounds(380,15,60,30);
        close.setForeground(Color.WHITE);
        close.setFont(new Font("Comic Sans MS", Font.BOLD,14));
        header.add(close);
        close.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        close.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { System.exit(0); }
        });

        JLabel settings = new JLabel("Settings");
        settings.setBounds(300,15,80,30);
        settings.setForeground(Color.WHITE);
        settings.setFont(new Font("Comic Sans MS", Font.BOLD,14));
        header.add(settings);
        settings.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        settings.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                String[] options = {"Sweet Summer Melody","Ocean Breeze","Peach Sorbet","Pastel Dreams","Default"};
                String choice = (String) JOptionPane.showInputDialog(f,"Choose a theme","Theme",
                        JOptionPane.PLAIN_MESSAGE,null,options,"Default");
                if(choice != null) changeTheme(choice);
            }
        });

        JLabel name = new JLabel("Mickey");
        name.setBounds(20,18,200,20);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Comic Sans MS", Font.BOLD,18));
        header.add(name);

        JLabel status = new JLabel("Active Now");
        status.setBounds(20,38,200,20);
        status.setForeground(new Color(255,255,255,200));
        status.setFont(new Font("Comic Sans MS", Font.PLAIN,13));
        header.add(status);

        // Chat area
        chatArea = new JPanel();
        chatArea.setBounds(5,75,440,570);
        chatArea.setBackground(bgColor);
        chatArea.setLayout(new BorderLayout());
        f.add(chatArea);

        // Input
        text = new JTextField();
        text.setBounds(5,655,310,40);
        text.setFont(new Font("Comic Sans MS", Font.PLAIN,16));
        text.setBorder(new LineBorder(accentColor,2,true));
        f.add(text);

        JButton send = new JButton("Send");
        send.setBounds(320,655,123,40);
        send.setBackground(accentColor);
        send.setForeground(Color.WHITE);
        send.setFont(new Font("Comic Sans MS", Font.BOLD,16));
        send.addActionListener(this);
        send.setFocusPainted(false);
        send.setBorder(new LineBorder(darkColor,2,true));
        f.add(send);

        // Enter key sends
        text.addActionListener(this);

        f.setSize(450,700);
        f.setLocation(200,50);
        f.setUndecorated(true);
        f.getContentPane().setBackground(bgColor);
        f.setVisible(true);

        startServer();
    }

    private void startServer() {
        new Thread(() -> {
            try {
                ServerSocket skt = new ServerSocket(6001);
                Socket s = skt.accept();
                DataInputStream din = new DataInputStream(s.getInputStream());
                dout = new DataOutputStream(s.getOutputStream());

                while(true){
                    String msg = din.readUTF();
                    SwingUtilities.invokeLater(() -> addMessage(msg,false));
                }
            } catch(Exception e){ e.printStackTrace(); }
        }).start();
    }

    public void addMessage(String msg, boolean sentByUser){
        JPanel p2 = formatLabel(msg,sentByUser);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(p2,sentByUser?BorderLayout.LINE_END:BorderLayout.LINE_START);

        vertical.add(wrapper);
        vertical.add(Box.createVerticalStrut(15));
        chatArea.add(vertical, BorderLayout.PAGE_START);
        f.validate();
        f.repaint();
    }

    public JPanel formatLabel(String out, boolean sentByUser){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel output = new JLabel("<html><p style='width:180px'>"+out+"</p></html>");
        output.setFont(new Font("Comic Sans MS",Font.PLAIN,16));
        output.setOpaque(true);
        output.setBackground(sentByUser?bubbleSent:bubbleRecv);
        output.setForeground(sentByUser?Color.WHITE:darkColor);
        output.setBorder(new CompoundBorder(
                new EmptyBorder(10,10,10,10),
                new LineBorder(new Color(0,0,0,50),1,true)
        ));
        panel.add(output);

        JLabel tick = new JLabel(" ");
        panel.add(tick);

        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        JLabel time = new JLabel(sdf.format(cal.getTime()));
        time.setFont(new Font("Comic Sans MS",Font.PLAIN,12));
        time.setForeground(darkColor);
        panel.add(time);

        if(sentByUser){
            javax.swing.Timer t1 = new javax.swing.Timer(500,e -> tick.setText("✔"));
            t1.setRepeats(false);
            t1.start();
            javax.swing.Timer t2 = new javax.swing.Timer(1000,e -> tick.setText("✔✔"));
            t2.setRepeats(false);
            t2.start();
        }

        return panel;
    }

    public void actionPerformed(ActionEvent e){
        try{
            String out = text.getText();
            if(out.trim().isEmpty()) return;

            addMessage(out,true);
            text.setText("");
            text.requestFocus();

            if(dout != null) dout.writeUTF(out);
        } catch(IOException ex){ ex.printStackTrace(); }
    }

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
                currentTheme = new Color[]{Color.decode("#FF9F1C"), Color.decode("#FFBF69"),
                        Color.decode("#FFFFFF"), Color.decode("#CBF3F0"), Color.decode("#2EC4B6")};
        }

        headerStart = currentTheme[0];
        headerEnd = currentTheme[1];
        bubbleSent = currentTheme[0];
        bubbleRecv = currentTheme[3];
        accentColor = currentTheme[4];
        bgColor = currentTheme[2];

        chatArea.setBackground(bgColor);
        text.setBorder(new LineBorder(accentColor,2,true));
        f.getContentPane().setBackground(bgColor);
        f.repaint();
    }

    public static void main(String[] args){
        new Server();
    }
}
