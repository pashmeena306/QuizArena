
package com.quizarena.service;

import com.quizarena.database.StudentDAO;
import com.quizarena.model.Student;
import com.quizarena.util.PasswordUtil;

public class RegistrationService {

    private final StudentDAO studentDAO;

    public RegistrationService() {
        this.studentDAO = new StudentDAO();
    }

    public boolean register(
            String username,
            String email,
            String password,
            String confirmPassword
    ) throws Exception {

        // Check null values
        if (username == null || email == null ||
                password == null || confirmPassword == null) {

            throw new IllegalArgumentException(
                    "All fields are required."
            );
        }

        username = username.trim();
        email = email.trim();

        // Validate empty fields
        if (username.isEmpty() || email.isEmpty()
                || password.isEmpty()) {

            throw new IllegalArgumentException(
                    "All fields are required."
            );
        }

        // Validate username
        if (username.length() < 3 || username.length() > 30) {

            throw new IllegalArgumentException(
                    "Username must contain 3-30 characters."
            );
        }

        // Validate email
        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            throw new IllegalArgumentException(
                    "Please enter a valid email address."
            );
        }

        // Validate password
        if (password.length() < 8) {

            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        // Confirm password
        if (!password.equals(confirmPassword)) {

            throw new IllegalArgumentException(
                    "Passwords do not match."
            );
        }

        // Hash password
        String passwordHash =
                PasswordUtil.hashPassword(password);

        // Create student object
        Student student = new Student(
                username,
                email,
                passwordHash
        );

        // Save student in database
        return studentDAO.registerStudent(student);
    }
}
