package chatserver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin;

    public LoginForm() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel + Layout
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== USER =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        p.add(new JLabel("User:"), gbc);

        txtUser = new JTextField(15);
        gbc.gridx = 1;
        p.add(txtUser, gbc);

        // ===== PASS =====
        gbc.gridx = 0;
        gbc.gridy = 1;
        p.add(new JLabel("Pass:"), gbc);

        txtPass = new JPasswordField(15);
        gbc.gridx = 1;
        p.add(txtPass, gbc);

        // ===== BUTTON =====
        btnLogin = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        p.add(btnLogin, gbc);

        add(p);
        pack();
        setLocationRelativeTo(null);

        // ===== EVENT =====
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
    }

    private void login() {
        String user = txtUser.getText();
        String pass = new String(txtPass.getPassword());

        if (user.equals("admin") && pass.equals("123456")) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
        } else {
            JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}
