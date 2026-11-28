
package com.quizarena.gui;

import com.quizarena.database.QuizAttemptDAO;
import com.quizarena.model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class QuizHistoryFrame extends JFrame {

    private final Student student;
    private final QuizAttemptDAO attemptDAO;

    private JTable historyTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    private final Color background = new Color(20, 25, 45);
    private final Color purple = new Color(105, 90, 230);
    private final Color lightText = new Color(190, 200, 220);

    public QuizHistoryFrame(Student student) {

        this.student = student;
        this.attemptDAO = new QuizAttemptDAO();

        setTitle("QuizArena - Quiz History");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createInterface();
        loadHistory();
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(20, 25));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        // HEADER

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);

        JLabel title = new JLabel("MY QUIZ HISTORY");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);

        JLabel welcome = new JLabel(
                "Student: " + student.getUsername()
        );

        welcome.setFont(new Font("Arial", Font.PLAIN, 15));
        welcome.setForeground(lightText);

        header.add(title, BorderLayout.NORTH);
        header.add(welcome, BorderLayout.SOUTH);

        // TABLE

        String[] columns = {
                "Subject",
                "Score",
                "Total Questions",
                "Percentage",
                "Date"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);

        historyTable.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        historyTable.setRowHeight(35);
        historyTable.setBackground(new Color(38, 48, 78));
        historyTable.setForeground(Color.WHITE);
        historyTable.setGridColor(new Color(75, 85, 115));
        historyTable.setSelectionBackground(purple);
        historyTable.setSelectionForeground(Color.WHITE);

        historyTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        historyTable.getTableHeader().setBackground(purple);
        historyTable.getTableHeader().setForeground(Color.WHITE);
        historyTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.getViewport().setBackground(background);

        // FOOTER

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(background);

        statusLabel = new JLabel("Loading history...");
        statusLabel.setForeground(lightText);

        JButton refreshButton = new JButton("REFRESH");
        JButton closeButton = new JButton("CLOSE");

        styleButton(refreshButton, purple);
        styleButton(closeButton, new Color(190, 65, 80));

        refreshButton.addActionListener(e -> loadHistory());

        closeButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 0)
        );

        buttons.setBackground(background);
        buttons.add(refreshButton);
        buttons.add(closeButton);

        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(buttons, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadHistory() {

        statusLabel.setText("Loading history...");

        tableModel.setRowCount(0);

        SwingWorker<List<QuizAttemptDAO.AttemptRecord>, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected List<QuizAttemptDAO.AttemptRecord>
                    doInBackground() throws Exception {

                        return attemptDAO.getStudentHistory(student.getId());
                    }

                    @Override
                    protected void done() {

                        try {

                            List<QuizAttemptDAO.AttemptRecord> history = get();

                            for (QuizAttemptDAO.AttemptRecord attempt : history) {

                                tableModel.addRow(new Object[]{

                                        attempt.getSubject(),

                                        attempt.getScore(),

                                        attempt.getTotalQuestions(),

                                        String.format(
                                                "%.2f%%",
                                                attempt.getPercentage()
                                        ),

                                        attempt.getDate()
                                });
                            }

                            statusLabel.setText(
                                    "Total Attempts: " + history.size()
                            );

                            if (history.isEmpty()) {

                                JOptionPane.showMessageDialog(
                                        QuizHistoryFrame.this,
                                        "You have not completed any quizzes yet.",
                                        "No History",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }

                        } catch (Exception e) {

                            statusLabel.setText("Unable to load history.");

                            JOptionPane.showMessageDialog(
                                    QuizHistoryFrame.this,
                                    "Error loading quiz history: "
                                            + e.getMessage(),
                                    "Database Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                };

        worker.execute();
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setBorder(
                new EmptyBorder(12, 20, 12, 20)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }
}
