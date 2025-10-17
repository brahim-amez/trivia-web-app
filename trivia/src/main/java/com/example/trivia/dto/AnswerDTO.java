package com.example.trivia.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AnswerDTO {
    private UUID questionId;
    private String selectedAnswer;
    private Boolean correctFlag;
    private String question;
}
