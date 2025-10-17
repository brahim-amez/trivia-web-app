package com.example.trivia.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class TriviaPayload {

    @JsonProperty("response_code")
    private int responseCode;
    private List<Question> results;
}
