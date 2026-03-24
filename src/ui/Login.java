package ui;
import app.AppLauncher;
import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JTextField usernameField = new JTextField();

    public Login() {

        setTitle("Taza Khabar - Login");
        setSize(400, 200);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Enter Username", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton loginBtn = new JButton("Login");

        JPanel center = new JPanel(new GridLayout(2, 1));
        center.add(new JLabel("Username:"));
        center.add(usernameField);

        add(title, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(loginBtn, BorderLayout.SOUTH);

        // 🔥 LOGIN ACTION
        loginBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();

            if (!username.isEmpty()) {
                dispose(); // close login

                // 🔥 OPEN DASHBOARD WITH USER
                new AppLauncher(username);
            } else {
                JOptionPane.showMessageDialog(this, "Enter username!");
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}