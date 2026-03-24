package db;

import java.sql.*;
import java.util.*;
import model.Article;

public class DatabaseManager {

    private Connection conn;

    public DatabaseManager() throws Exception {
        Class.forName("org.sqlite.JDBC");
        conn = DriverManager.getConnection("jdbc:sqlite:tazakhabar.db");

        Statement st = conn.createStatement();
        st.execute("CREATE TABLE IF NOT EXISTS articles(title TEXT UNIQUE, link TEXT, category TEXT)");
        st.execute("CREATE TABLE IF NOT EXISTS bookmarks(title TEXT, link TEXT)");
    }

    public void insert(Article a) throws Exception {
        PreparedStatement ps = conn.prepareStatement("INSERT OR IGNORE INTO articles VALUES(?,?,?)");
        ps.setString(1, a.title);
        ps.setString(2, a.link);
        ps.setString(3, a.category);
        ps.executeUpdate();
    }

    public List<Article> getAll() throws Exception {
        List<Article> list = new ArrayList<>();

        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM articles");
        while (rs.next()) {
            list.add(new Article(
                    rs.getString("title"),
                    rs.getString("link"),
                    rs.getString("category")
            ));
        }
        return list;
    }

    public void bookmark(Article a) throws Exception {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO bookmarks VALUES(?,?)");
        ps.setString(1, a.title);
        ps.setString(2, a.link);
        ps.executeUpdate();
    }
}