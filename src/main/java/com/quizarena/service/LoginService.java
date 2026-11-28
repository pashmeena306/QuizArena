
package com.quizarena.service;

import com.quizarena.database.StudentDAO;
import com.quizarena.model.Student;
import com.quizarena.util.PasswordUtil;

public class LoginService {

    private final StudentDAO studentDAO;

    public LoginService() {
        this.studentDAO = new StudentDAO();
    }

    // Constructor for unit testing
    public LoginService(StudentDAO studentDAO) {
        if (studentDAO == null) {
            throw new IllegalArgumentException(
                    "StudentDAO cannot be null."
            );
        }

        this.studentDAO = studentDAO;
    }

    public Student login(String username, String password)
            throws Exception {

        if (username == null || password == null
                || username.trim().isEmpty()
                || password.isEmpty()) {

            throw new IllegalArgumentException(
                    "Username and password are required."
            );
        }

        username = username.trim();

        Student student = studentDAO.login(username);

        if (student == null) {
            return null;
        }

        boolean validPassword =
                PasswordUtil.verifyPassword(
                        password,
                        student.getPasswordHash()
                );

        if (validPassword) {
            return student;
        }

        return null;
    }
}
