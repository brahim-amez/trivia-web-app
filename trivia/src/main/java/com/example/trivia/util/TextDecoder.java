package com.example.trivia.util;

import org.apache.commons.text.StringEscapeUtils;

public class TextDecoder {
    public static String decode(String input) {
        return input != null ? StringEscapeUtils.unescapeHtml4(input) : null;
    }
}
