package com.example.Exercise_Service.Service;

import com.example.Exercise_Service.Model.NewsArticle;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class NewsArticleService {

    //Create new Array
    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    //point 1: Get all method
    public ArrayList<NewsArticle> getNewsArticles() {
        return newsArticles;
    }

    //point 2: Add method
    public void addNewsArticle(NewsArticle newsArticle) {
        newsArticles.add(newsArticle);
    }

    //point 3: Update find id
    public boolean updateNewsArticle(String id, NewsArticle newsArticle) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equals(id)) {
                newsArticles.set(i, newsArticle);
                return true;
            }
        }
        return false;
    }

    //point 4: Delete article
    public boolean deleteNewsArticle(String id) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equals(id)) {
                newsArticles.remove(i);
                return true;
            }
        }
        return false;
    }

    //point 5: Publish article
    public boolean publishNewsArticle(String id) {
        for (NewsArticle n : newsArticles) {
            if (n.getId().equals(id)) {
                n.setIsPublished(true);
                n.setPublishDate(LocalDateTime.now());
                return true;
            }
        }
        return false;
    }

    //point 6: Get all published articles
    public ArrayList<NewsArticle> getPublishedNewsArticles() {
        ArrayList<NewsArticle> result = new ArrayList<>();
        for (NewsArticle n : newsArticles) {
            if (n.getIsPublished()) {
                result.add(n);
            }
        }
        return result;
    }

    //point 7: Get articles by category
    public ArrayList<NewsArticle> getNewsArticlesByCategory(String category) {
        ArrayList<NewsArticle> result = new ArrayList<>();
        for (NewsArticle n : newsArticles) {
            if (n.getCategory().equalsIgnoreCase(category)) {
                result.add(n);
            }
        }
        return result;
    }
}