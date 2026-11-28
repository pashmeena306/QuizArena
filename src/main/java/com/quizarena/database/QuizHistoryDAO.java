
package com.quizarena.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizHistoryDAO {

    public List<Object[]> getStudentHistory(int studentId)
            throws SQLException {

        List<Object[]> history = new ArrayList<>();

        String sql = """
                SELECT id, subject, score,
                       total_questions, attempt_date
                FROM quiz_attempts
                WHERE student_id = ?
                ORDER BY id DESC
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    int score = result.getInt("score");
                    int total = result.getInt("total_questions");

                    int percentage = total > 0
                            ? score * 100 / total : 0;

                    history.add(new Object[]{
                            result.getInt("id"),
                            result.getString("subject"),
                            score + " / " + total,
                            percentage + "%",
                            result.getString("attempt_date")
                    });
                }
            }
        }

        return history;
    }
}
