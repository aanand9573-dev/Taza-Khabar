package service;

import java.util.*;
import model.Article;

public class Personalisation {

    private Map<String, Integer> preferences = new HashMap<>();

    public void updatePreference(String category) {
        preferences.put(category, preferences.getOrDefault(category, 0) + 1);
    }

    public void rank(List<Article> articles) {
        for (Article a : articles) {
            a.score = preferences.getOrDefault(a.category, 0);
        }

        articles.sort((a, b) -> b.score - a.score);
    }
}