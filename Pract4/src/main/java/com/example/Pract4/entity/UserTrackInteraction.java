package com.example.Pract4.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_track_interactions")
public class UserTrackInteraction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "track_id")
    private Track track;
    
    @Column(name = "is_liked")
    private Boolean isLiked = false;
    
    @Column(name = "is_reposted")
    private Boolean isReposted = false;
    
    @Column(name = "play_count")
    private Long playCount = 0L;
    
    @Column(name = "last_played_at")
    private LocalDateTime lastPlayedAt;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors
    public UserTrackInteraction() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public UserTrackInteraction(User user, Track track) {
        this();
        this.user = user;
        this.track = track;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Track getTrack() {
        return track;
    }
    
    public void setTrack(Track track) {
        this.track = track;
    }
    
    public Boolean getIsLiked() {
        return isLiked;
    }
    
    public void setIsLiked(Boolean isLiked) {
        this.isLiked = isLiked;
    }
    
    public Boolean getIsReposted() {
        return isReposted;
    }
    
    public void setIsReposted(Boolean isReposted) {
        this.isReposted = isReposted;
    }
    
    public Long getPlayCount() {
        return playCount;
    }
    
    public void setPlayCount(Long playCount) {
        this.playCount = playCount;
    }
    
    public LocalDateTime getLastPlayedAt() {
        return lastPlayedAt;
    }
    
    public void setLastPlayedAt(LocalDateTime lastPlayedAt) {
        this.lastPlayedAt = lastPlayedAt;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    public void incrementPlayCount() {
        this.playCount++;
        this.lastPlayedAt = LocalDateTime.now();
    }
    
    public void toggleLike() {
        this.isLiked = !this.isLiked;
    }
    
    public void toggleRepost() {
        this.isReposted = !this.isReposted;
    }
}
