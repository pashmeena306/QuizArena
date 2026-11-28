
package com.quizarena.gui;

import com.quizarena.model.Student;
import com.quizarena.model.Question;
import com.quizarena.service.QuizService;
import com.quizarena.database.QuizAttemptDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class QuizFrame extends JFrame {

    private final Student student;
    private final String subject;

    private final QuizService quizService;
    private final QuizAttemptDAO attemptDAO;

    private List<Question> questions;
    private int currentQuestion = 0;
    private int score = 0;

    private final String[] selectedAnswers = new String[10];

    private JLabel subjectLabel;
    private JLabel progressLabel;
    private JLabel questionLabel;
    private JLabel questionNumberLabel;

    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;

    private JButton nextButton;

    private final Color background = new Color(20, 25, 45);
    private final Color cardColor = new Color(38, 48, 78);
    private final Color purple = new Color(105, 90, 230);
    private final Color lightText = new Color(190, 200, 220);

    public QuizFrame(Student student, String subject)
            throws SQLException {

        this.student = student;
        this.subject = subject;

        this.quizService = new QuizService();
        this.attemptDAO = new QuizAttemptDAO();

        questions = quizService.generateQuiz(subject, 10);

        if (questions.size() != 10) {
            throw new IllegalStateException(
                    "Quiz must contain exactly 10 questions."
            );
        }

        setTitle("QuizArena - " + subject);
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createQuizInterface();
        loadQuestion();
    }

    private void createQuizInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(background);
        mainPanel.setBorder(
                new EmptyBorder(30, 40, 30, 40)
        );

        // HEADER

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);

        subjectLabel = new JLabel(subject);
        subjectLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );
        subjectLabel.setForeground(Color.WHITE);

        progressLabel = new JLabel();
        progressLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );
        progressLabel.setForeground(lightText);

        header.add(subjectLabel, BorderLayout.WEST);
        header.add(progressLabel, BorderLayout.EAST);

        // QUESTION PANEL

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(
                new BoxLayout(centerPanel, BoxLayout.Y_AXIS)
        );
        centerPanel.setBackground(cardColor);
        centerPanel.setBorder(
                new EmptyBorder(30, 35, 30, 35)
        );

        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );
        questionNumberLabel.setForeground(
                new Color(160, 150, 255)
        );

        questionLabel = new JLabel();
        questionLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );
        questionLabel.setForeground(Color.WHITE);
        questionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        centerPanel.add(questionNumberLabel);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createVerticalStrut(35));

        // ANSWER OPTIONS

        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {

            optionButtons[i] = new JRadioButton();

            optionButtons[i].setFont(
                    new Font("Arial", Font.PLAIN, 17)
            );

            optionButtons[i].setForeground(Color.WHITE);
            optionButtons[i].setBackground(cardColor);
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            optionGroup.add(optionButtons[i]);
            centerPanel.add(optionButtons[i]);

            centerPanel.add(
                    Box.createVerticalStrut(20)
            );
        }

        // FOOTER

        JPanel footer = new JPanel(
                new BorderLayout()
        );

        footer.setBackground(background);

        JButton exitButton = new JButton("EXIT QUIZ");
        styleButton(exitButton, new Color(190, 65, 80));

        exitButton.addActionListener(e -> exitQuiz());

        nextButton = new JButton("NEXT QUESTION");
        styleButton(nextButton, purple);

        nextButton.addActionListener(
                e -> nextQuestion()
        );

        footer.add(exitButton, BorderLayout.WEST);
        footer.add(nextButton, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadQuestion() {

        Question question = questions.get(currentQuestion);

        progressLabel.setText(
                "Question " + (currentQuestion + 1)
                        + " of " + questions.size()
        );

        questionNumberLabel.setText(
                "QUESTION " + (currentQuestion + 1)
        );

        questionLabel.setText(
                "<html><div style='width:650px;'>"
                        + question.getQuestionText()
                        + "</div></html>"
        );

        List<String> options = question.getOptions();

        optionGroup.clearSelection();

        for (int i = 0; i < 4; i++) {

            optionButtons[i].setText(
                    options.get(i)
            );

            optionButtons[i].setActionCommand(
                    options.get(i)
            );

            optionButtons[i].setSelected(
                    options.get(i).equals(
                            selectedAnswers[currentQuestion]
                    )
            );
        }

        if (currentQuestion == questions.size() - 1) {
            nextButton.setText("SUBMIT QUIZ");
        } else {
            nextButton.setText("NEXT QUESTION");
        }
    }

    private void nextQuestion() {

        if (optionGroup.getSelection() == null
                && selectedAnswers[currentQuestion] == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an answer before continuing.",
                    "Answer Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (optionGroup.getSelection() != null) {

            selectedAnswers[currentQuestion] =
                    optionGroup.getSelection().getActionCommand();
        }

        if (currentQuestion < questions.size() - 1) {

            currentQuestion++;
            loadQuestion();

        } else {

            submitQuiz();
        }
    }

    private void submitQuiz() {

        score = 0;

        for (int i = 0; i < questions.size(); i++) {

            if (questions.get(i).getCorrectAnswer().equals(
                    selectedAnswers[i])) {

                score++;
            }
        }

        try {

            boolean saved = attemptDAO.saveAttempt(
                    student.getId(),
                    subject,
                    score,
                    questions.size()
            );

            if (!saved) {
                throw new SQLException(
                        "Quiz attempt could not be saved."
                );
            }

            showResults();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save quiz result: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void showResults() {

        double percentage =
                score * 100.0 / questions.size();

        StringBuilder result = new StringBuilder();

        result.append("QUIZ COMPLETED!\n\n");
        result.append("Subject: ").append(subject).append("\n");
        result.append("Student: ").append(
                student.getUsername()
        ).append("\n\n");

        result.append("Correct Answers: ")
                .append(score).append("\n");

        result.append("Incorrect Answers: ")
                .append(questions.size() - score).append("\n");

        result.append("Total Questions: ")
                .append(questions.size()).append("\n");

        result.append(String.format(
                "Percentage: %.2f%%\n\n",
                percentage
        ));

        result.append("ANSWER REVIEW\n\n");

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            result.append("Q").append(i + 1)
                    .append(". ")
                    .append(question.getQuestionText())
                    .append("\n");

            result.append("Your answer: ")
                    .append(selectedAnswers[i])
                    .append("\n");

            result.append("Correct answer: ")
                    .append(question.getCorrectAnswer())
                    .append("\n");

            result.append("Explanation: ")
                    .append(question.getExplanation())
                    .append("\n\n");
        }

        JTextArea resultArea = new JTextArea(
                result.toString()
        );

        resultArea.setEditable(false);
        resultArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(
                resultArea
        );

        scrollPane.setPreferredSize(
                new Dimension(650, 450)
        );

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Quiz Results",
                JOptionPane.INFORMATION_MESSAGE
        );

        dispose();
    }

    private void exitQuiz() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit this quiz?",
                "Exit Quiz",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    private void styleButton(
            JButton button,
            Color color
    ) {

        button.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setBorder(
                new EmptyBorder(12, 22, 12, 22)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }
}
