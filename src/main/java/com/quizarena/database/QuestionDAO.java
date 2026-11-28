
package com.quizarena.database;

import com.quizarena.model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestionDAO {

    public boolean addQuestion(Question question)
            throws SQLException {

        if (question == null ||
                question.getOptions() == null ||
                question.getOptions().size() != 4) {
            throw new IllegalArgumentException(
                    "A question must have exactly four options."
            );
        }

        if (!question.getOptions().contains(
                question.getCorrectAnswer())) {
            throw new IllegalArgumentException(
                    "Correct answer must match one of the options."
            );
        }

        String sql = """
                INSERT INTO questions
                (subject, question_text, option_a, option_b,
                 option_c, option_d, correct_answer, explanation)
                SELECT ?, ?, ?, ?, ?, ?, ?, ?
                WHERE NOT EXISTS (
                    SELECT 1 FROM questions
                    WHERE subject = ? AND question_text = ?
                )
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, question.getSubject());
            statement.setString(2, question.getQuestionText());
            statement.setString(3, question.getOptions().get(0));
            statement.setString(4, question.getOptions().get(1));
            statement.setString(5, question.getOptions().get(2));
            statement.setString(6, question.getOptions().get(3));
            statement.setString(7, question.getCorrectAnswer());
            statement.setString(8, question.getExplanation());

            statement.setString(9, question.getSubject());
            statement.setString(10, question.getQuestionText());

            return statement.executeUpdate() > 0;
        }
    }

    public List<Question> getQuestionsBySubject(String subject)
            throws SQLException {

        List<Question> questions = new ArrayList<>();

        String sql = """
                SELECT * FROM questions
                WHERE subject = ?
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, subject);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    List<String> options = Arrays.asList(
                            result.getString("option_a"),
                            result.getString("option_b"),
                            result.getString("option_c"),
                            result.getString("option_d")
                    );

                    Question question = new Question(
                            result.getInt("id"),
                            result.getString("subject"),
                            result.getString("question_text"),
                            options,
                            result.getString("correct_answer"),
                            result.getString("explanation")
                    );

                    questions.add(question);
                }
            }
        }

        return questions;
    }

    public int getQuestionCount(String subject)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) FROM questions
                WHERE subject = ?
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, subject);

            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? result.getInt(1) : 0;
            }
        }
    }
}
