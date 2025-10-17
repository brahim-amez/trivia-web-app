package com.example.trivia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class QuestionDTO {
    private UUID id;
    private String text;
    private List<String> answers;
}
