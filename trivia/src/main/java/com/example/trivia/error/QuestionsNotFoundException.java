package com.example.trivia.error;

public class QuestionsNotFoundException extends RuntimeException {

    public QuestionsNotFoundException(String message) {
        super(message);
    }
}
