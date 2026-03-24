package model;

public class Article {
    public String title, link, category;
    public int score;

    public Article(String t, String l, String c) {
        this.title = t;
        this.link = l;
        this.category = c;
    }
}