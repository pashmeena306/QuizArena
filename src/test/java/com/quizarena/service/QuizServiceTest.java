
package com.quizarena.service;

import com.quizarena.database.QuestionDAO;
import com.quizarena.model.Question;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QuizServiceTest {

    private List<Question> createSampleQuestions() {

        List<Question> questions = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {

            questions.add(new Question(
                    i,
                    "Java",
                    "Sample Java question " + i,
                    Arrays.asList(
                            "Option A",
                            "Option B",
                            "Option C",
                            "Option D"
                    ),
                    "Option A",
                    "Sample explanation " + i
            ));
        }

        return questions;
    }

    private QuizService createTestService() {

        List<Question> sampleQuestions = createSampleQuestions();

        QuestionDAO fakeDAO = new QuestionDAO() {

            @Override
            public List<Question> getQuestionsBySubject(
                    String subject
            ) {

                if (!"Java".equals(subject)) {
                    return new ArrayList<>();
                }

                return new ArrayList<>(sampleQuestions);
            }
        };

        return new QuizService(fakeDAO);
    }

    @Test
    void testZeroQuestionsRejected() {

        QuizService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.generateQuiz("Java", 0)
        );
    }

    @Test
    void testNegativeQuestionsRejected() {

        QuizService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.generateQuiz("Java", -5)
        );
    }

    @Test
    void testInsufficientQuestionsRejected() {

        QuizService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.generateQuiz("Python", 5)
        );
    }

    @Test
    void testGeneratedQuizHasRequestedSize()
            throws Exception {

        QuizService service = createTestService();

        List<Question> questions =
                service.generateQuiz("Java", 5);

        assertEquals(5, questions.size());
    }

    @Test
    void testGeneratedQuestionsHaveFourOptions()
            throws Exception {

        QuizService service = createTestService();

        List<Question> questions =
                service.generateQuiz("Java", 5);

        for (Question question : questions) {
            assertEquals(4, question.getOptions().size());
        }
    }

    @Test
    void testCorrectAnswersArePreserved()
            throws Exception {

        QuizService service = createTestService();

        List<Question> questions =
                service.generateQuiz("Java", 5);

        for (Question question : questions) {

            assertNotNull(question.getCorrectAnswer());

            assertTrue(
                    question.getOptions().contains(
                            question.getCorrectAnswer()
                    )
            );
        }
    }

    @Test
    void testQuestionDetailsAreNotEmpty()
            throws Exception {

        QuizService service = createTestService();

        List<Question> questions =
                service.generateQuiz("Java", 5);

        for (Question question : questions) {

            assertNotNull(question.getQuestionText());
            assertFalse(question.getQuestionText().isBlank());

            assertNotNull(question.getSubject());
            assertNotNull(question.getExplanation());
        }
    }
}
