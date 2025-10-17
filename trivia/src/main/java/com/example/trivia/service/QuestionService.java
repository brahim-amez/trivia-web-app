package com.example.trivia.service;

import com.example.trivia.api.TriviaApiClient;
import com.example.trivia.model.Question;
import com.example.trivia.dto.QuestionDTO;
import com.example.trivia.util.TextDecoder;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.example.trivia.util.TextDecoder.decode;

@Service
@AllArgsConstructor
public class QuestionService {

    private TriviaApiClient triviaApiClient;

    @Cacheable(value = "questionsCache", key = "'currentQuestions'")
    public List<Question> fetchCachedQuestions() {
        return triviaApiClient.fetchQuestions().getResults();
    }

    @CacheEvict(value = "questionsCache", key = "'currentQuestions'")
    public void refreshQuestions() {
    }

    public List<QuestionDTO> getQuestions() {
        List<Question> questions = fetchCachedQuestions();

        return questions.stream()
                .map(this::setupQuestionsForUser)
                .toList();
    }

    private QuestionDTO setupQuestionsForUser(Question question) {
        List<String> allAnswers = new ArrayList<>(question.getIncorrectAnswers());
        allAnswers.add(question.getCorrectAnswer());
        Collections.shuffle(allAnswers);

        List<String> decodedAnswers = allAnswers.stream()
                .map(TextDecoder::decode)
                .toList();

        return new QuestionDTO(question.getId(), decode(question.getQuestion()), decodedAnswers);
    }
}
