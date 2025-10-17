package com.example.trivia;

import com.example.trivia.dto.AnswerDTO;
import com.example.trivia.model.Question;
import com.example.trivia.service.AnswerService;
import com.example.trivia.service.QuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AnswerServiceTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private AnswerService answerService;

    private UUID questionId1;
    private UUID questionId2;
    private Question question1;
    private Question question2;

    @BeforeEach
    void setUp() {
        questionId1 = UUID.randomUUID();
        questionId2 = UUID.randomUUID();

        question1 = new Question();
        question1.setId(questionId1);
        question1.setQuestion("What is 2+2?");
        question1.setCorrectAnswer("4");

        question2 = new Question();
        question2.setId(questionId2);
        question2.setQuestion("What is the capital of France?");
        question2.setCorrectAnswer("Paris");
    }

    @Test
    void validateAnswers_withCorrectAnswers_shouldSetCorrectFlag() {
        List<Question> questions = Arrays.asList(question1, question2);
        when(questionService.fetchCachedQuestions()).thenReturn(questions);

        AnswerDTO answer1 = new AnswerDTO();
        answer1.setQuestionId(questionId1);
        answer1.setSelectedAnswer("4");

        AnswerDTO answer2 = new AnswerDTO();
        answer2.setQuestionId(questionId2);
        answer2.setSelectedAnswer("Paris");

        List<AnswerDTO> answers = Arrays.asList(answer1, answer2);

        List<AnswerDTO> result = answerService.validateAnswers(answers);

        assertEquals(2, result.size());
        assertTrue(result.get(0).getCorrectFlag());
        assertEquals("What is 2+2?", result.get(0).getQuestion());
        verify(questionService, times(1)).fetchCachedQuestions();
    }

    @Test
    void validateAnswers_withIncorrectAnswers_shouldSetCorrectFlagFalse() {
        List<Question> questions = Collections.singletonList(question1);
        when(questionService.fetchCachedQuestions()).thenReturn(questions);

        AnswerDTO answer = new AnswerDTO();
        answer.setQuestionId(questionId1);
        answer.setSelectedAnswer("5");

        List<AnswerDTO> answers = List.of(answer);

        List<AnswerDTO> result = answerService.validateAnswers(answers);

        assertFalse(result.getFirst().getCorrectFlag());
    }
}
