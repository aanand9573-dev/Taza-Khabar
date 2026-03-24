package app;

import db.DatabaseManager;
import service.*;
import ui.Dashboard;
import model.Article;
import java.util.*;

public class AppLauncher {

    public AppLauncher(String username) {
        try {

            DatabaseManager db = new DatabaseManager();
            RSSFetcher fetcher = new RSSFetcher();
            ContentProcessor processor = new ContentProcessor();
            Personalisation p = new Personalisation();

            // Initial fetch
            List<Article> articles = fetcher.fetch();

            for (Article a : articles) {
                a.category = processor.categorize(a.title);
                db.insert(a);
            }

            // Scheduler
            SchedulerService scheduler = new SchedulerService();
            scheduler.start(() -> {
                try {
                    List<Article> newArticles = fetcher.fetch();
                    for (Article a : newArticles) {
                        a.category = processor.categorize(a.title);
                        db.insert(a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            // 🔥 PASS USERNAME TO DASHBOARD
            new Dashboard(db, p, username);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}