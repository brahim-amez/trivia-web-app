package com.example.trivia.service;

import com.example.trivia.dto.AnswerDTO;
import com.example.trivia.error.QuestionsNotFoundException;
import com.example.trivia.model.Question;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AnswerService {

    private QuestionService questionService;

    public List<AnswerDTO> validateAnswers(List<AnswerDTO> answers) {
        List<Question> questions = questionService.fetchCachedQuestions();
        Map<UUID, Question> questionMap = questions.stream()
                .collect(Collectors.toMap(Question::getId, q -> q));

        return answers.stream()
                .map(answer -> completeAnswer(answer, questionMap.get(answer.getQuestionId())))
                .collect(Collectors.toList());
    }

    private AnswerDTO completeAnswer(AnswerDTO answer, Question question) {
        if (question == null) {
            throw new QuestionsNotFoundException("Could not find the question that matches the answer, please");
        }
        boolean isCorrect = question.getCorrectAnswer().equals(answer.getSelectedAnswer());
        answer.setCorrectFlag(isCorrect);
        answer.setQuestion(question.getQuestion());
        return answer;
    }
}
