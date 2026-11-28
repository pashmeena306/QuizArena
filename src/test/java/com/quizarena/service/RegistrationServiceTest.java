
package com.quizarena.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationServiceTest {

    private final RegistrationService service =
            new RegistrationService();

    @Test
    void testEmptyUsername() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "", "student@gmail.com",
                        "Password123", "Password123"
                )
        );
    }

    @Test
    void testEmptyEmail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "student", "",
                        "Password123", "Password123"
                )
        );
    }

    @Test
    void testEmptyPassword() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "student", "student@gmail.com",
                        "", ""
                )
        );
    }

    @Test
    void testInvalidEmail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "student", "invalid-email",
                        "Password123", "Password123"
                )
        );
    }

    @Test
    void testShortPassword() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "student", "student@gmail.com",
                        "12345", "12345"
                )
        );
    }

    @Test
    void testPasswordMismatch() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "student", "student@gmail.com",
                        "Password123", "Different123"
                )
        );
    }

    @Test
    void testUsernameAndEmailAreTrimmed() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.register(
                        "   ", "student@gmail.com",
                        "Password123", "Password123"
                )
        );
    }
}
