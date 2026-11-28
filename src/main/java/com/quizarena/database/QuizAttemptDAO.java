
package com.quizarena.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class QuizAttemptDAO {

    public static class AttemptRecord {

        private final String subject;
        private final int score;
        private final int totalQuestions;
        private final double percentage;
        private final String date;

        public AttemptRecord(String subject, int score,
                             int totalQuestions, String date) {

            this.subject = subject;
            this.score = score;
            this.totalQuestions = totalQuestions;
            this.percentage = totalQuestions > 0
                    ? (score * 100.0 / totalQuestions) : 0;
            this.date = date;
        }

        public String getSubject() {
            return subject;
        }

        public int getScore() {
            return score;
        }

        public int getTotalQuestions() {
            return totalQuestions;
        }

        public double getPercentage() {
            return percentage;
        }

        public String getDate() {
            return date;
        }
    }

    public boolean saveAttempt(
            int studentId,
            String subject,
            int score,
            int totalQuestions
    ) throws SQLException {

        if (studentId <= 0 || totalQuestions <= 0
                || score < 0 || score > totalQuestions) {
            throw new IllegalArgumentException("Invalid quiz attempt.");
        }

        String sql = """
                INSERT INTO quiz_attempts
                (student_id, subject, score,
                 total_questions, attempt_date)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setString(2, subject);
            statement.setInt(3, score);
            statement.setInt(4, totalQuestions);
            statement.setString(5,
                    java.time.LocalDateTime.now().toString());

            return statement.executeUpdate() > 0;
        }
    }

    public List<AttemptRecord> getStudentHistory(int studentId)
            throws SQLException {

        List<AttemptRecord> history = new ArrayList<>();

        String sql = """
                SELECT subject, score, total_questions, attempt_date
                FROM quiz_attempts
                WHERE student_id = ?
                ORDER BY attempt_date DESC, id DESC
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    history.add(new AttemptRecord(
                            result.getString("subject"),
                            result.getInt("score"),
                            result.getInt("total_questions"),
                            result.getString("attempt_date")
                    ));
                }
            }
        }

        return history;
    }

    public List<Object[]> getLeaderboard() throws SQLException {

        List<Object[]> leaderboard = new ArrayList<>();

        String sql = """
        SELECT
            s.username,
            qa.subject,
            qa.score,
            qa.total_questions,
            ROUND(
                qa.score * 100.0 / qa.total_questions, 2
            ) AS percentage
        FROM quiz_attempts qa
        JOIN students s ON qa.student_id = s.id
        WHERE qa.total_questions > 0
        AND qa.id = (
            SELECT qa2.id
            FROM quiz_attempts qa2
            WHERE qa2.student_id = qa.student_id
            ORDER BY
                (qa2.score * 100.0 / qa2.total_questions) DESC,
                qa2.score DESC,
                qa2.attempt_date ASC,
                qa2.id ASC
            LIMIT 1
        )
        ORDER BY
            percentage DESC,
            qa.score DESC,
            qa.attempt_date ASC
        """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            int rank = 1;

            while (result.next()) {

                leaderboard.add(new Object[]{
                        rank++,
                        result.getString("username"),
                        result.getString("subject"),
                        result.getInt("score") + " / "
                                + result.getInt("total_questions"),
                        result.getDouble("percentage") + "%"
                });
            }
        }

        return leaderboard;
    }

}
