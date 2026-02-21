package chatserver;

import javax.swing.*;
import java.awt.*;

public class ChatClient extends JFrame {

    // ===== BIẾN TOÀN CỤC =====
    private JTextPane chatArea;
    private JTextField txtMessage;
    private JButton btnSend;
    private String username;

    private static final String STYLE =
    "<html><head><style>" +
    "body{font-family:Segoe UI; background:#f0f2f5; padding:10px;}" +

    ".msg{max-width:70%; padding:8px 12px; margin:6px 0; " +
    "border-radius:12px; clear:both; font-size:14px;}" +

    ".me{background:#0084ff; color:white; float:right;}" +
    ".other{background:white; color:black; float:left; " +
    "box-shadow:0 1px 3px rgba(0,0,0,0.1);}" +

    ".user{font-weight:bold; font-size:12px; margin-bottom:3px;}" +
    "</style></head><body>";


    // ===== CONSTRUCTOR =====
    public ChatClient(String username) {
        this.username = username;

        setTitle("Chat - " + username);
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();

        // ✅ TIMER cập nhật realtime (form nào cũng thấy)
        new javax.swing.Timer(300, e -> {
            chatArea.setText(STYLE + ChatStore.get());
        }).start();

        setVisible(true);
    }

    // ===== GIAO DIỆN =====
    private void initUI() {
        setLayout(new BorderLayout());

        // ---- HEADER ----
        JPanel header = new JPanel();
        header.setBackground(new Color(0, 132, 255));
        header.setPreferredSize(new Dimension(0, 50));

        JLabel lblTitle = new JLabel("💬 Chat Online - " + username);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.add(lblTitle);

        add(header, BorderLayout.NORTH);

        // ---- CHAT AREA ----
        chatArea = new JTextPane();
        chatArea.setContentType("text/html");
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // ---- BOTTOM ----
        JPanel bottom = new JPanel(new BorderLayout());

        txtMessage = new JTextField();
        btnSend = new JButton("Gửi");

        bottom.add(txtMessage, BorderLayout.CENTER);
        bottom.add(btnSend, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        // ---- EVENT ----
        btnSend.addActionListener(e -> sendMessage());
        txtMessage.addActionListener(e -> sendMessage());
    }

private void sendMessage() {
    String msg = txtMessage.getText().trim();
    if (msg.isEmpty()) return;

    String cssClass = "me"; // mặc định là mình

    String html =
        "<div class='msg " + cssClass + "'>" +
            "<div class='user'>" + username + "</div>" +
            msg +
        "</div>";

    ChatStore.add(username, html);
    txtMessage.setText("");
}

    
    // ===== HÀM MAIN ĐỂ CHẠY =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // test mở 2 form chat để chat qua lại
            new ChatClient("Trung Kiên").setVisible(true);
            new ChatClient("Ngọc Mai").setVisible(true);
        });
    }

}