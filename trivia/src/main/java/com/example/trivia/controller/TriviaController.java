package com.example.trivia.controller;

import com.example.trivia.dto.AnswerDTO;
import com.example.trivia.error.QuestionsNotFoundException;
import com.example.trivia.dto.QuestionDTO;
import com.example.trivia.service.AnswerService;
import com.example.trivia.service.QuestionService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class TriviaController {

    private QuestionService questionService;
    private AnswerService answerService;

    @GetMapping("/questions")
    public ResponseEntity<List<QuestionDTO>> getQuestions() {
        List<QuestionDTO> questions = questionService.getQuestions();
        if(questions == null) {
            throw new QuestionsNotFoundException("Failed to fetch questions");
        }
        return ResponseEntity.ok(questions);
    }

    @PostMapping("/checkanswers")
    public ResponseEntity<List<AnswerDTO>> getAnswers(@RequestBody List<AnswerDTO> answers) {
        return ResponseEntity.ok(answerService.validateAnswers(answers));
    }

    @PostMapping("/refresh")
    public void refreshQuestions() {
        questionService.refreshQuestions();
    }
}
