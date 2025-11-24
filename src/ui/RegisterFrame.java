package ui;

import service.UserService;
import util.ValidationUtil;

import javax.swing.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserService userService = new UserService();

    public RegisterFrame() {
        setTitle("Register - Jewellery Booking");
        setSize(420, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);
        JButton registerBtn = new JButton("Register");

        panel.add(new JLabel("Username (min 3 chars):"));
        panel.add(usernameField);
        panel.add(new JLabel("Password (min 6 chars):"));
        panel.add(passwordField);
        panel.add(registerBtn);
        add(panel);

        registerBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (!ValidationUtil.isValidUsername(username)) {
                JOptionPane.showMessageDialog(this, "⚠ Username must be at least 3 characters");
                return;
            }
            if (!ValidationUtil.isValidPassword(password)) {
                JOptionPane.showMessageDialog(this, "⚠ Password must be at least 6 characters");
                return;
            }

            boolean ok = userService.registerUser(username, password);
            if (ok) {
                JOptionPane.showMessageDialog(this, "✅ Registered successfully! Please login.");
                new LoginFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Username already exists or DB error!");
            }
        });

        setLocationRelativeTo(null);
    }
}
