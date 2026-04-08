package com.exam.onlineexam.dto;

public class UserScoreDto {

    private String username;
    private int score;

    // Default Constructor
    public UserScoreDto() {
    }

    // Parameterized Constructor
    public UserScoreDto(String username, int score) {
        this.username = username;
        this.score = score;
    }

    // Getter for username
    public String getUsername() {
        return username;
    }

    // Setter for username
    public void setUsername(String username) {
        this.username = username;
    }

    // Getter for score
    public int getScore() {
        return score;
    }

    // Setter for score
    public void setScore(int score) {
        this.score = score;
    }
}