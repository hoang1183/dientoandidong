package chatserver;

import javax.swing.*;
import java.awt.*;

public class ChatPrivateForm extends JFrame {

    private JTextPane chatArea;
    private JTextField txtMessage;
    private String username;

    public ChatPrivateForm(String username) {
        this.username = username;

        setTitle("Chat phụ - " + username);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();

        // cập nhật tin nhắn liên tục
        new Timer(300, e -> {
            chatArea.setText(ChatStore.get());
        }).start();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ===== CHAT AREA =====
        chatArea = new JTextPane();
        chatArea.setContentType("text/html");
        chatArea.setEditable(false);

        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        // ===== BOTTOM =====
        JPanel bottom = new JPanel(new BorderLayout());
        txtMessage = new JTextField();
        JButton btnSend = new JButton("Gửi");

        bottom.add(txtMessage, BorderLayout.CENTER);
        bottom.add(btnSend, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        // gửi tin
        btnSend.addActionListener(e -> send());
        txtMessage.addActionListener(e -> send());
    }

    private void send() {
        String msg = txtMessage.getText().trim();
        if (msg.isEmpty()) return;

        ChatStore.add(username, msg);
        txtMessage.setText("");
    }
}
