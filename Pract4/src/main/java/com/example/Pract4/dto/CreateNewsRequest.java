package com.example.Pract4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateNewsRequest {
    
    @NotBlank(message = "Заголовок обязателен")
    @Size(max = 200, message = "Заголовок не должен превышать 200 символов")
    private String title;
    
    @NotBlank(message = "Содержимое обязательно")
    @Size(max = 5000, message = "Содержимое не должно превышать 5000 символов")
    private String content;
    
    @Size(max = 5000, message = "Подробное содержимое не должно превышать 5000 символов")
    private String detailedContent;
    
    @Size(max = 500, message = "Ссылка не должна превышать 500 символов")
    private String link;
    
    // Constructors
    public CreateNewsRequest() {}
    
    public CreateNewsRequest(String title, String content, String detailedContent, String link) {
        this.title = title;
        this.content = content;
        this.detailedContent = detailedContent;
        this.link = link;
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getDetailedContent() {
        return detailedContent;
    }
    
    public void setDetailedContent(String detailedContent) {
        this.detailedContent = detailedContent;
    }
    
    public String getLink() {
        return link;
    }
    
    public void setLink(String link) {
        this.link = link;
    }
}
