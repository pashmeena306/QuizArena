
package com.quizarena.service;

import com.quizarena.database.QuestionDAO;
import com.quizarena.model.Question;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class QuizService {

    private final QuestionDAO questionDAO;

    // Default constructor for the actual application
    public QuizService() {
        this.questionDAO = new QuestionDAO();
    }

    // Constructor for automated testing
    public QuizService(QuestionDAO questionDAO) {
        this.questionDAO = Objects.requireNonNull(questionDAO);
    }

    public List<Question> generateQuiz(
            String subject,
            int numberOfQuestions
    ) throws SQLException {

        if (numberOfQuestions <= 0) {
            throw new IllegalArgumentException(
                    "Number of questions must be positive."
            );
        }

        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Subject cannot be empty."
            );
        }

        List<Question> questions =
                new ArrayList<>(
                        questionDAO.getQuestionsBySubject(subject)
                );

        if (questions.size() < numberOfQuestions) {
            throw new IllegalArgumentException(
                    "Not enough questions available. Only "
                            + questions.size() + " questions found."
            );
        }

        Collections.shuffle(questions);

        List<Question> quizQuestions = new ArrayList<>();

        for (int i = 0; i < numberOfQuestions; i++) {

            Question original = questions.get(i);

            List<String> shuffledOptions =
                    new ArrayList<>(original.getOptions());

            Collections.shuffle(shuffledOptions);

            Question randomizedQuestion = new Question(
                    original.getId(),
                    original.getSubject(),
                    original.getQuestionText(),
                    shuffledOptions,
                    original.getCorrectAnswer(),
                    original.getExplanation()
            );

            quizQuestions.add(randomizedQuestion);
        }

        return quizQuestions;
    }
}
