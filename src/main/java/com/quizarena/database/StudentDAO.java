
package com.quizarena.database;

import com.quizarena.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.regex.Pattern;

public class StudentDAO {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    public boolean registerStudent(Student student)
            throws SQLException {

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student information is required."
            );
        }

        String username = student.getUsername();
        String email = student.getEmail();
        String passwordHash = student.getPasswordHash();

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException(
                    "Username cannot be empty."
            );
        }

        if (username.length() < 3 || username.length() > 30) {
            throw new IllegalArgumentException(
                    "Username must contain 3-30 characters."
            );
        }

        if (email == null ||
                !EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address."
            );
        }

        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException(
                    "Password hash is required."
            );
        }

        String sql = """
                INSERT INTO students
                (username, email, password_hash)
                VALUES (?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username.trim());
            statement.setString(2, email.trim().toLowerCase());
            statement.setString(3, passwordHash);

            return statement.executeUpdate() > 0;
        }
    }

    public Student login(String username)
            throws SQLException {

        if (username == null || username.isBlank()) {
            return null;
        }

        String sql = """
                SELECT id, username, email, password_hash
                FROM students
                WHERE username = ?
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username.trim());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new Student(
                            result.getInt("id"),
                            result.getString("username"),
                            result.getString("email"),
                            result.getString("password_hash")
                    );
                }
            }
        }

        return null;
    }
}
