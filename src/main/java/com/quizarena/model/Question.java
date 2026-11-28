
package com.quizarena.model;

import java.util.List;

public class Question {

    private final int id;
    private final String subject;
    private final String questionText;
    private final List<String> options;
    private final String correctAnswer;
    private final String explanation;

    public Question(
            int id,
            String subject,
            String questionText,
            List<String> options,
            String correctAnswer,
            String explanation
    ) {
        if (options == null || options.size() != 4) {
            throw new IllegalArgumentException(
                    "A question must have exactly four options."
            );
        }

        if (!options.contains(correctAnswer)) {
            throw new IllegalArgumentException(
                    "Correct answer must be one of the options."
            );
        }

        this.id = id;
        this.subject = subject;
        this.questionText = questionText;
        this.options = List.copyOf(options);
        this.correctAnswer = correctAnswer;
        this.explanation = explanation;
    }

    public int getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getExplanation() {
        return explanation;
    }
}
