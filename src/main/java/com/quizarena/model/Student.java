
package com.quizarena.model;

public class Student {

    private int id;
    private String username;
    private String email;
    private String passwordHash;

    public Student(int id, String username, String email, String passwordHash) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public Student(String username, String email, String passwordHash) {
        this(0, username, email, passwordHash);
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setId(int id) {
        this.id = id;
    }
}
