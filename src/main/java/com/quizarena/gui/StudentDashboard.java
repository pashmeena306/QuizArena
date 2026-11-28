
package com.quizarena.gui;

import com.quizarena.model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StudentDashboard extends JFrame {

    private final Student student;

    private final Color background = new Color(20, 25, 45);
    private final Color cardColor = new Color(38, 48, 78);
    private final Color purple = new Color(105, 90, 230);
    private final Color lightText = new Color(190, 200, 220);

    private final String[] subjects = {
            "Software Construction and Development",
            "Java Programming",
            "Software Engineering",
            "Software Testing",
            "Data Structures",
            "Object-Oriented Programming"
    };

    public StudentDashboard(Student student) {

        this.student = student;

        setTitle("QuizArena - Student Dashboard");
        setSize(1000, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createDashboard();
    }

    private void createDashboard() {

        JPanel mainPanel = new JPanel(new BorderLayout(20, 25));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);

        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(background);

        JLabel title = new JLabel("Welcome, " + student.getUsername() + "!");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Choose a subject and challenge your knowledge."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(lightText);

        welcomePanel.add(title);
        welcomePanel.add(Box.createVerticalStrut(10));
        welcomePanel.add(subtitle);

        JButton logoutButton = new JButton("LOG OUT");
        styleButton(logoutButton, new Color(190, 65, 80));

        logoutButton.addActionListener(e -> logout());

        header.add(welcomePanel, BorderLayout.WEST);
        header.add(logoutButton, BorderLayout.EAST);

        // SUBJECT SECTION
        JPanel centerPanel = new JPanel(new BorderLayout(15, 20));
        centerPanel.setBackground(background);

        JLabel subjectHeading = new JLabel("AVAILABLE QUIZ SUBJECTS");
        subjectHeading.setFont(new Font("Arial", Font.BOLD, 20));
        subjectHeading.setForeground(Color.WHITE);

        JPanel subjectPanel = new JPanel(
                new GridLayout(3, 2, 18, 18)
        );
        subjectPanel.setBackground(background);

        for (String subject : subjects) {

            JButton subjectButton = new JButton(
                    "<html><center>" + subject + "</center></html>"
            );

            subjectButton.setFont(
                    new Font("Arial", Font.BOLD, 15)
            );

            subjectButton.setForeground(Color.WHITE);
            subjectButton.setBackground(cardColor);
            subjectButton.setFocusPainted(false);
            subjectButton.setBorderPainted(false);
            subjectButton.setOpaque(true);
            subjectButton.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            subjectButton.addActionListener(
                    e -> startQuiz(subject)
            );

            subjectPanel.add(subjectButton);
        }

        centerPanel.add(subjectHeading, BorderLayout.NORTH);
        centerPanel.add(subjectPanel, BorderLayout.CENTER);

        // BOTTOM NAVIGATION
        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 10)
        );
        bottomPanel.setBackground(background);

        JButton historyButton = new JButton("MY QUIZ HISTORY");
        JButton leaderboardButton = new JButton("LEADERBOARD");

        styleButton(historyButton, purple);
        styleButton(leaderboardButton, new Color(65, 130, 160));

        historyButton.addActionListener(e -> openHistory());

        leaderboardButton.addActionListener(e -> openLeaderboard());

        bottomPanel.add(historyButton);
        bottomPanel.add(leaderboardButton);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void startQuiz(String subject) {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Start a 10-question quiz on " + subject + "?",
                "Start Quiz",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            try {

                QuizFrame quiz = new QuizFrame(student, subject);
                quiz.setVisible(true);

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to start quiz: " + e.getMessage(),
                        "Quiz Error",
                        JOptionPane.ERROR_MESSAGE
                );

                e.printStackTrace();
            }
        }
    }

    private void openHistory() {

        QuizHistoryFrame history = new QuizHistoryFrame(student);
        history.setVisible(true);
    }

    private void openLeaderboard() {

        try {

            LeaderboardFrame leaderboard =
                    new LeaderboardFrame(student);

            leaderboard.setVisible(true);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to open leaderboard: " + e.getMessage(),
                    "Navigation Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            new WelcomeFrame().setVisible(true);
            dispose();
        }
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(12, 22, 12, 22));
    }
}
