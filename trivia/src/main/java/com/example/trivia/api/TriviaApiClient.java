package com.example.trivia.api;

import com.example.trivia.model.TriviaPayload;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class TriviaApiClient {

    private final RestTemplate restTemplate;
    public static final String API_URL = "https://opentdb.com/api.php?amount=10";

    @Cacheable("questions")
    public TriviaPayload fetchQuestions() {
        return restTemplate.getForObject(API_URL, TriviaPayload.class);
    }
}
