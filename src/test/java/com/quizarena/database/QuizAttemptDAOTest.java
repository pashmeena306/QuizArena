
package com.quizarena.database;

import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QuizAttemptDAOTest {

    private static Path databaseFile;
    private final QuizAttemptDAO dao = new QuizAttemptDAO();

    @BeforeAll
    static void setupDatabase() throws Exception {

        databaseFile = Files.createTempFile(
                "quizarena-test-", ".db"
        );

        System.setProperty(
                "quizarena.db.url",
                "jdbc:sqlite:" + databaseFile.toAbsolutePath()
        );

        DatabaseInitializer.initialize();
    }

    @AfterAll
    static void closeDatabase() throws Exception {

        System.clearProperty("quizarena.db.url");

        Files.deleteIfExists(databaseFile);
    }

    @BeforeEach
    void cleanDatabase() throws Exception {

        try (Connection connection =
                     DatabaseConnection.getConnection();
             Statement statement =
                     connection.createStatement()) {

            statement.executeUpdate("DELETE FROM quiz_attempts");
            statement.executeUpdate("DELETE FROM students");
        }
    }

    private int createStudent(String username)
            throws Exception {

        String sql = """
                INSERT INTO students
                (username, email, password_hash)
                VALUES (?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS
                     )) {

            statement.setString(1, username);
            statement.setString(2, username + "@test.com");
            statement.setString(3, "test-password-hash");

            statement.executeUpdate();

            try (var result = statement.getGeneratedKeys()) {

                assertTrue(result.next());

                return result.getInt(1);
            }
        }
    }

    @Test
    void testSaveAttemptSuccessfully()
            throws Exception {

        int studentId = createStudent("student1");

        boolean saved = dao.saveAttempt(
                studentId,
                "Java",
                8,
                10
        );

        assertTrue(saved);

        List<QuizAttemptDAO.AttemptRecord> history =
                dao.getStudentHistory(studentId);

        assertEquals(1, history.size());
        assertEquals("Java", history.get(0).getSubject());
        assertEquals(8, history.get(0).getScore());
    }

    @Test
    void testInvalidStudentIdRejected() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.saveAttempt(0, "Java", 5, 10)
        );
    }

    @Test
    void testNegativeScoreRejected()
            throws Exception {

        int studentId = createStudent("student2");

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.saveAttempt(
                        studentId, "Java", -1, 10
                )
        );
    }

    @Test
    void testScoreGreaterThanTotalRejected()
            throws Exception {

        int studentId = createStudent("student3");

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.saveAttempt(
                        studentId, "Java", 11, 10
                )
        );
    }

    @Test
    void testZeroQuestionsRejected()
            throws Exception {

        int studentId = createStudent("student4");

        assertThrows(
                IllegalArgumentException.class,
                () -> dao.saveAttempt(
                        studentId, "Java", 0, 0
                )
        );
    }

    @Test
    void testPercentageCalculatedCorrectly()
            throws Exception {

        int studentId = createStudent("student5");

        dao.saveAttempt(
                studentId,
                "Java",
                8,
                10
        );

        List<QuizAttemptDAO.AttemptRecord> history =
                dao.getStudentHistory(studentId);

        assertEquals(
                80.0,
                history.get(0).getPercentage(),
                0.001
        );
    }

    @Test
    void testDifferentStudentsHaveSeparateHistory()
            throws Exception {

        int student1 = createStudent("student6");
        int student2 = createStudent("student7");

        dao.saveAttempt(student1, "Java", 9, 10);
        dao.saveAttempt(student2, "Python", 7, 10);

        List<QuizAttemptDAO.AttemptRecord> history1 =
                dao.getStudentHistory(student1);

        List<QuizAttemptDAO.AttemptRecord> history2 =
                dao.getStudentHistory(student2);

        assertEquals(1, history1.size());
        assertEquals(1, history2.size());

        assertEquals("Java", history1.get(0).getSubject());
        assertEquals("Python", history2.get(0).getSubject());
    }

    @Test
    void testLeaderboardReturnsBestAttempt()
            throws Exception {

        int studentId = createStudent("leader1");

        dao.saveAttempt(studentId, "Java", 5, 10);
        dao.saveAttempt(studentId, "Java", 9, 10);

        List<Object[]> leaderboard =
                dao.getLeaderboard();

        assertEquals(1, leaderboard.size());

        Object[] row = leaderboard.get(0);

        assertEquals(1, row[0]);
        assertEquals("leader1", row[1]);
        assertEquals("Java", row[2]);
        assertEquals("9 / 10", row[3]);
        assertEquals("90.0%", row[4]);
    }

    @Test
    void testEmptyHistoryReturnsEmptyList()
            throws Exception {

        int studentId = createStudent("student8");

        List<QuizAttemptDAO.AttemptRecord> history =
                dao.getStudentHistory(studentId);

        assertNotNull(history);
        assertTrue(history.isEmpty());
    }
}
