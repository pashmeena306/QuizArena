
package com.quizarena.gui;

import com.quizarena.database.QuizAttemptDAO;
import com.quizarena.model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LeaderboardFrame extends JFrame {

    private final Student student;
    private final QuizAttemptDAO attemptDAO;

    private final Color background = new Color(20, 25, 45);
    private final Color purple = new Color(105, 90, 230);
    private final Color lightText = new Color(190, 200, 220);

    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    public LeaderboardFrame(Student student) {

        this.student = student;
        this.attemptDAO = new QuizAttemptDAO();

        setTitle("QuizArena - Leaderboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createInterface();
        loadLeaderboard();
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(20, 25));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        JLabel title = new JLabel("QUIZARENA LEADERBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Student rankings based on their best quiz performance"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(lightText);

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(background);

        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);

        String[] columns = {
                "Rank",
                "Student",
                "Subject",
                "Score",
                "Percentage"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);

        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setBackground(new Color(38, 48, 78));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(75, 85, 115));
        table.setSelectionBackground(purple);
        table.setSelectionForeground(Color.WHITE);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(purple);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(background);

        statusLabel = new JLabel("Loading leaderboard...");
        statusLabel.setForeground(lightText);

        JButton refreshButton = new JButton("REFRESH");
        JButton closeButton = new JButton("CLOSE");

        styleButton(refreshButton, purple);
        styleButton(closeButton, new Color(190, 65, 80));

        refreshButton.addActionListener(e -> loadLeaderboard());
        closeButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 0)
        );

        buttons.setBackground(background);
        buttons.add(refreshButton);
        buttons.add(closeButton);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(background);
        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(buttons, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadLeaderboard() {

        statusLabel.setText("Loading leaderboard...");
        tableModel.setRowCount(0);

        SwingWorker<List<Object[]>, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected List<Object[]> doInBackground()
                            throws Exception {

                        return attemptDAO.getLeaderboard();
                    }

                    @Override
                    protected void done() {

                        try {

                            List<Object[]> rankings = get();

                            for (Object[] row : rankings) {
                                tableModel.addRow(row);
                            }

                            statusLabel.setText(
                                    "Total ranked students: " + rankings.size()
                            );

                            if (rankings.isEmpty()) {

                                JOptionPane.showMessageDialog(
                                        LeaderboardFrame.this,
                                        "No quiz attempts available yet.",
                                        "Leaderboard",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }

                        } catch (Exception e) {

                            statusLabel.setText(
                                    "Unable to load leaderboard."
                            );

                            JOptionPane.showMessageDialog(
                                    LeaderboardFrame.this,
                                    "Error: " + e.getMessage(),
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
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
