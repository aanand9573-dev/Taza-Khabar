package ui;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import db.DatabaseManager;
import model.Article;
import service.Personalisation;
import util.BrowserOpener;

public class Dashboard extends JFrame {

    DefaultListModel<String> model = new DefaultListModel<>();
    JList<String> list = new JList<>(model);
    JTextField searchField = new JTextField();

    List<Article> articles = new ArrayList<>();

    public Dashboard(DatabaseManager db, Personalisation p, String username) {

        setTitle("Taza Khabar - Welcome " + username);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // 🔥 TITLE
        JLabel title = new JLabel("Taza Khabar Dashboard", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // 🔥 BUTTONS
        JButton refreshBtn = new JButton("Refresh");
        JButton openBtn = new JButton("Open");
        JButton bookmarkBtn = new JButton("Bookmark");

        // 🔥 TOP PANEL (Search + Refresh)
        JPanel top = new JPanel(new BorderLayout());
        top.add(searchField, BorderLayout.CENTER);
        top.add(refreshBtn, BorderLayout.EAST);

        // 🔥 FIXED NORTH PANEL (Title + Top)
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(title, BorderLayout.NORTH);
        northPanel.add(top, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);

        // 🔥 CENTER LIST
        add(new JScrollPane(list), BorderLayout.CENTER);

        // 🔥 BOTTOM PANEL
        JPanel bottom = new JPanel();
        bottom.add(openBtn);
        bottom.add(bookmarkBtn);

        add(bottom, BorderLayout.SOUTH);

        // 🔥 REFRESH ACTION
        refreshBtn.addActionListener(e -> loadArticles(db, p));

        // 🔥 OPEN + PERSONALISATION TRACKING
        openBtn.addActionListener(e -> {
            int index = list.getSelectedIndex();
            if (index >= 0) {
                Article selected = articles.get(index);

                // ⭐ PERSONALISATION UPDATE
                p.updatePreference(selected.category);

                BrowserOpener.open(selected.link);
            }
        });

        // 🔥 BOOKMARK FEATURE
        bookmarkBtn.addActionListener(e -> {
            int index = list.getSelectedIndex();
            if (index >= 0) {
                try {
                    db.bookmark(articles.get(index));
                    JOptionPane.showMessageDialog(this, "Bookmarked!");
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // 🔥 SEARCH FILTER
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                filter();
            }
        });

        loadArticles(db, p);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // 🔥 LOAD ARTICLES
    private void loadArticles(DatabaseManager db, Personalisation p) {
        try {
            articles = db.getAll();
            p.rank(articles);

            model.clear();
            for (Article a : articles) {
                model.addElement(a.title + " [" + a.category + "]");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 FILTER WITH RESULT COUNT
    private void filter() {
        String query = searchField.getText().toLowerCase();
        model.clear();

        int count = 0;

        for (Article a : articles) {
            if (a.title.toLowerCase().contains(query)) {
                model.addElement(a.title);
                count++;
            }
        }

        setTitle("Taza Khabar (" + count + " results)");
    }
}