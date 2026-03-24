package service;

public class ContentProcessor {

    public String categorize(String title) {
        title = title.toLowerCase();

        if (title.contains("ai") || title.contains("tech"))
            return "Technology";

        if (title.contains("sport"))
            return "Sports";

        if (title.contains("politic"))
            return "Politics";

        return "General";
    }
}