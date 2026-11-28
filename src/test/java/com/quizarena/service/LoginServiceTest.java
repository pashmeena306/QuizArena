
package com.quizarena.service;

import com.quizarena.database.StudentDAO;
import com.quizarena.model.Student;
import com.quizarena.util.PasswordUtil;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {

    private LoginService createTestService()
            throws Exception {

        String passwordHash =
                PasswordUtil.hashPassword("password123");

        Student sampleStudent = new Student(
                1,
                "testuser",
                "test@example.com",
                passwordHash
        );

        StudentDAO fakeDAO = new StudentDAO() {

            @Override
            public Student login(String username) {

                if ("testuser".equals(username)) {
                    return sampleStudent;
                }

                return null;
            }
        };

        return new LoginService(fakeDAO);
    }

    @Test
    void testSuccessfulLogin() throws Exception {

        LoginService service = createTestService();

        Student student = service.login(
                "testuser",
                "password123"
        );

        assertNotNull(student);
        assertEquals("testuser", student.getUsername());
        assertEquals(1, student.getId());
    }

    @Test
    void testIncorrectPasswordRejected()
            throws Exception {

        LoginService service = createTestService();

        Student student = service.login(
                "testuser",
                "wrongpassword"
        );

        assertNull(student);
    }

    @Test
    void testUnknownUsernameRejected()
            throws Exception {

        LoginService service = createTestService();

        Student student = service.login(
                "unknownuser",
                "password123"
        );

        assertNull(student);
    }

    @Test
    void testEmptyUsernameRejected()
            throws Exception {

        LoginService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.login("", "password123")
        );
    }

    @Test
    void testEmptyPasswordRejected()
            throws Exception {

        LoginService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.login("testuser", "")
        );
    }

    @Test
    void testNullUsernameRejected()
            throws Exception {

        LoginService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.login(null, "password123")
        );
    }

    @Test
    void testNullPasswordRejected()
            throws Exception {

        LoginService service = createTestService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.login("testuser", null)
        );
    }

    @Test
    void testUsernameWithSpacesAccepted()
            throws Exception {

        LoginService service = createTestService();

        Student student = service.login(
                "  testuser  ",
                "password123"
        );

        assertNotNull(student);
        assertEquals("testuser", student.getUsername());
    }

    @Test
    void testNullDAORejected() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new LoginService(null)
        );
    }
}
