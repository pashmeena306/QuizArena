
package com.quizarena.gui;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    public WelcomeFrame() {

        setTitle("QuizArena - Welcome");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(20, 25, 45));
        mainPanel.setLayout(new GridBagLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(new Color(30, 38, 65));
        contentPanel.setPreferredSize(new Dimension(500, 380));
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(35, 45, 35, 45)
        );

        JLabel title = new JLabel("QuizArena");
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Challenge Your Knowledge");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitle.setForeground(new Color(180, 190, 215));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginButton = new JButton("LOGIN");
        JButton registerButton = new JButton("REGISTER");

        loginButton.addActionListener(e -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });

        registerButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Register button is working!"
            );

            RegistrationFrame registration =
                    new RegistrationFrame();

            registration.setVisible(true);
        });
        styleButton(loginButton);
        styleButton(registerButton);

        contentPanel.add(title);
        contentPanel.add(Box.createVerticalStrut(12));
        contentPanel.add(subtitle);
        contentPanel.add(Box.createVerticalStrut(55));
        contentPanel.add(loginButton);
        contentPanel.add(Box.createVerticalStrut(18));
        contentPanel.add(registerButton);

        mainPanel.add(contentPanel);
        add(mainPanel);
    }

    private void styleButton(JButton button) {

        button.setMaximumSize(new Dimension(300, 48));
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(new Color(100, 90, 220));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
