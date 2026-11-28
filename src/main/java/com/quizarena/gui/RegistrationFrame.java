
package com.quizarena.gui;

import com.quizarena.service.RegistrationService;

import javax.swing.*;
import java.awt.*;

public class RegistrationFrame extends JFrame {

    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private final Color background = new Color(20, 25, 45);
    private final Color purple = new Color(105, 90, 230);

    private final RegistrationService registrationService =
            new RegistrationService();

    public RegistrationFrame() {

        setTitle("QuizArena - Registration");
        setSize(500, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();

        panel.setBackground(background);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 55, 25, 55)
        );

        JLabel title = new JLabel("Create Account");

        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Join QuizArena today!");

        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(190, 200, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        styleField(usernameField);
        styleField(emailField);
        styleField(passwordField);
        styleField(confirmPasswordField);

        panel.add(title);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(25));

        addField(panel, "Username", usernameField);
        addField(panel, "Email", emailField);
        addField(panel, "Password", passwordField);
        addField(panel, "Confirm Password", confirmPasswordField);

        JButton registerButton = createButton("REGISTER");

        registerButton.addActionListener(e -> registerStudent());

        panel.add(Box.createVerticalStrut(8));
        panel.add(registerButton);

        JButton loginButton = createButton("BACK TO LOGIN");

        loginButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        panel.add(Box.createVerticalStrut(10));
        panel.add(loginButton);

        add(panel);
    }

    private void addField(
            JPanel panel,
            String labelText,
            JComponent field
    ) {

        JLabel label = new JLabel(labelText);

        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(6));
        panel.add(field);
        panel.add(Box.createVerticalStrut(12));
    }

    private void styleField(JComponent field) {

        field.setMaximumSize(new Dimension(350, 38));
        field.setPreferredSize(new Dimension(350, 38));

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(Color.BLACK);
        field.setBackground(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(160, 165, 190)
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 10, 5, 10
                        )
                )
        );
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(purple);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setMaximumSize(new Dimension(350, 43));
        button.setPreferredSize(new Dimension(350, 43));

        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void registerStudent() {

        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        String confirmPassword =
                new String(confirmPasswordField.getPassword());

        try {

            boolean registered = registrationService.register(
                    username,
                    email,
                    password,
                    confirmPassword
            );

            if (registered) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration successful! You can now login.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                new LoginFrame().setVisible(true);
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Username or email already exists.",
                        "Registration Failed",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
