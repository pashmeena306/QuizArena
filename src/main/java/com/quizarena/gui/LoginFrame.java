
package com.quizarena.gui;

import com.quizarena.database.StudentDAO;
import com.quizarena.model.Student;
import com.quizarena.util.PasswordUtil;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    private final Color background = new Color(20, 25, 45);
    private final Color purple = new Color(105, 90, 230);

    public LoginFrame() {

        setTitle("QuizArena - Login");
        setSize(500, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(background);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(
                BorderFactory.createEmptyBorder(35, 55, 35, 55)
        );

        JLabel title = new JLabel("Welcome Back!");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Login to your QuizArena account"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(190, 200, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        styleField(usernameField);
        styleField(passwordField);

        loginButton = createButton("LOGIN");

        loginButton.addActionListener(e -> loginStudent());

        panel.add(title);
        panel.add(Box.createVerticalStrut(10));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(35));

        addField(panel, "Username", usernameField);
        addField(panel, "Password", passwordField);

        panel.add(Box.createVerticalStrut(15));
        panel.add(loginButton);

        panel.add(Box.createVerticalStrut(12));

        JButton registerButton = createButton("CREATE NEW ACCOUNT");

        registerButton.addActionListener(e -> {
            new RegistrationFrame().setVisible(true);
            dispose();
        });

        panel.add(registerButton);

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
        panel.add(Box.createVerticalStrut(8));
        panel.add(field);
        panel.add(Box.createVerticalStrut(18));
    }

    private void styleField(JComponent field) {

        field.setMaximumSize(new Dimension(350, 42));
        field.setPreferredSize(new Dimension(350, 42));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setForeground(Color.BLACK);
        field.setBackground(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(160, 165, 190), 1
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 10, 5, 10
                        )
                )
        );
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(purple);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );

        button.setMaximumSize(new Dimension(350, 48));
        button.setPreferredSize(new Dimension(350, 48));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void loginStudent() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            java.util.Arrays.fill(password, '\0');
            return;
        }

        loginButton.setEnabled(false);
        loginButton.setText("PLEASE WAIT...");



        SwingWorker<Student, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected Student doInBackground() throws Exception {

                        StudentDAO dao = new StudentDAO();

                        Student student = dao.login(username);

                        if (student != null) {

                            String enteredPassword =
                                    new String(password);

                            boolean valid = PasswordUtil.verifyPassword(
                                    enteredPassword,
                                    student.getPasswordHash()
                            );

                            if (valid) {
                                return student;
                            }
                        }

                        return null;
                    }

                    @Override
                    protected void done() {

                        java.util.Arrays.fill(password, '\0');

                        loginButton.setEnabled(true);
                        loginButton.setText("LOGIN");

                        try {

                            Student student = get();

                            if (student != null) {

                                StudentDashboard dashboard =
                                        new StudentDashboard(student);

                                dashboard.setVisible(true);
                                dispose();

                            } else {

                                passwordField.setText("");

                                JOptionPane.showMessageDialog(
                                        LoginFrame.this,
                                        "Invalid username or password.",
                                        "Login Failed",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            }

                        } catch (Exception e) {

                            JOptionPane.showMessageDialog(
                                    LoginFrame.this,
                                    "Login error: " + e.getMessage(),
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                };

        worker.execute();
    }
}
