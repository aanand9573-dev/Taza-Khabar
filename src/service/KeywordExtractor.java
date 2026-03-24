package service;

import java.util.*;

public class KeywordExtractor {

    public List<String> extract(String text) {
        String[] words = text.toLowerCase().split("\\\\W+");
        return Arrays.asList(words);
    }
}