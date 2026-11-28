
package com.quizarena.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    void testPasswordHashing() throws Exception {

        String password = "QuizArena@123";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        assertNotNull(hashedPassword);
        assertNotEquals(password, hashedPassword);
    }

    @Test
    void testCorrectPasswordVerification() throws Exception {

        String password = "QuizArena@123";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        assertTrue(
                PasswordUtil.verifyPassword(
                        password, hashedPassword
                )
        );
    }

    @Test
    void testIncorrectPasswordVerification() throws Exception {

        String password = "QuizArena@123";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        assertFalse(
                PasswordUtil.verifyPassword(
                        "WrongPassword123", hashedPassword
                )
        );
    }

    @Test
    void testDifferentSaltsProduceDifferentHashes() throws Exception {

        String password = "QuizArena@123";

        String hash1 = PasswordUtil.hashPassword(password);
        String hash2 = PasswordUtil.hashPassword(password);

        assertNotEquals(hash1, hash2);
    }

    @Test
    void testMalformedHashReturnsFalse() throws Exception {

        assertFalse(
                PasswordUtil.verifyPassword(
                        "QuizArena@123", "invalid-hash"
                )
        );
    }
}
