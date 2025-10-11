package com.example.Pract4.repository;

import com.example.Pract4.entity.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsArticleRepository extends JpaRepository<NewsArticle, Long> {
    
    List<NewsArticle> findByIsPublishedTrueOrderByCreatedAtDesc();
    
    List<NewsArticle> findAllByOrderByCreatedAtDesc();
    
    @Query("SELECT n FROM NewsArticle n WHERE n.isPublished = true ORDER BY n.createdAt DESC")
    List<NewsArticle> findPublishedNewsOrderByDate();
    
    List<NewsArticle> findByAuthorIdOrderByCreatedAtDesc(Long authorId);
}
