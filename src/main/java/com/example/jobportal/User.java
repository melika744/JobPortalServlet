package com.example.jobportal;

public class User {
    private int id;
    private String email;
    private String password;
    private boolean isEmployer;
    private boolean isSeeker;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEmployer() {
        return isEmployer;
    }

    public void setEmployer(boolean employer) {
        isEmployer = employer;
    }

    public boolean isSeeker() {
        return isSeeker;
    }

    public void setSeeker(boolean seeker) {
        isSeeker = seeker;
    }
}

