package service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.util.*;
import model.Article;

public class RSSFetcher {

    public List<Article> fetch() {
        List<Article> list = new ArrayList<>();

        try {
            Document doc = Jsoup.connect("https://news.google.com/rss").get();
            Elements items = doc.select("item");

            for (Element item : items) {
                String title = item.select("title").text();
                String link = item.select("link").text();

                list.add(new Article(title, link, ""));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}