package com.example.Pract4.service;

import com.example.Pract4.dto.CreateNewsRequest;
import com.example.Pract4.entity.NewsArticle;
import com.example.Pract4.entity.User;
import com.example.Pract4.repository.NewsArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NewsService {
    
    @Autowired
    private NewsArticleRepository newsArticleRepository;
    
    public List<NewsArticle> getAllPublishedNews() {
        return newsArticleRepository.findPublishedNewsOrderByDate();
    }
    
    public List<NewsArticle> getAllNews() {
        return newsArticleRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public Optional<NewsArticle> getNewsById(Long id) {
        return newsArticleRepository.findById(id);
    }
    
    public NewsArticle createNews(CreateNewsRequest request, User author) {
        NewsArticle newsArticle = new NewsArticle();
        newsArticle.setTitle(request.getTitle());
        newsArticle.setContent(request.getContent());
        newsArticle.setDetailedContent(request.getDetailedContent());
        newsArticle.setLink(request.getLink());
        newsArticle.setAuthor(author);
        newsArticle.setIsPublished(true);
        
        return newsArticleRepository.save(newsArticle);
    }
    
    public NewsArticle updateNews(Long id, CreateNewsRequest request, User author) {
        Optional<NewsArticle> existingNews = newsArticleRepository.findById(id);
        if (existingNews.isPresent()) {
            NewsArticle newsArticle = existingNews.get();
            
            // Проверяем, что пользователь является автором или имеет права менеджера
            if (newsArticle.getAuthor().getId().equals(author.getId()) || 
                author.getRoles().contains(User.Role.MANAGER) || 
                author.getRoles().contains(User.Role.ADMIN)) {
                
                newsArticle.setTitle(request.getTitle());
                newsArticle.setContent(request.getContent());
                newsArticle.setDetailedContent(request.getDetailedContent());
                newsArticle.setLink(request.getLink());
                
                return newsArticleRepository.save(newsArticle);
            }
        }
        return null;
    }
    
    public boolean deleteNews(Long id, User user) {
        Optional<NewsArticle> newsArticle = newsArticleRepository.findById(id);
        if (newsArticle.isPresent()) {
            NewsArticle article = newsArticle.get();
            
            // Проверяем права на удаление
            if (article.getAuthor().getId().equals(user.getId()) || 
                user.getRoles().contains(User.Role.MANAGER) || 
                user.getRoles().contains(User.Role.ADMIN)) {
                
                newsArticleRepository.delete(article);
                return true;
            }
        }
        return false;
    }
    
    public List<NewsArticle> getNewsByAuthor(User author) {
        return newsArticleRepository.findByAuthorIdOrderByCreatedAtDesc(author.getId());
    }
}
