package com.example.Pract4.model;

import com.example.Pract4.entity.Playlist;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Set;

public class PlaylistModel {
    
    private Long id;
    
    @NotBlank
    private String name;
    
    private String description;
    private String coverArtUrl;
    private Boolean isPublic;
    private Boolean isCollaborative;
    private Long playCount;
    private Long likeCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long userId;
    private String userName;
    private Integer trackCount;
    private Set<Long> trackIds;
    
    // Constructors
    public PlaylistModel() {}
    
    public PlaylistModel(Playlist playlist) {
        this.id = playlist.getId();
        this.name = playlist.getName();
        this.description = playlist.getDescription();
        this.coverArtUrl = playlist.getCoverArtUrl();
        this.isPublic = playlist.getIsPublic();
        this.isCollaborative = playlist.getIsCollaborative();
        this.playCount = playlist.getPlayCount();
        this.likeCount = playlist.getLikeCount();
        this.createdAt = playlist.getCreatedAt();
        this.updatedAt = playlist.getUpdatedAt();
        this.userId = playlist.getUser().getId();
        this.userName = playlist.getUser().getUsername();
        this.trackCount = playlist.getTracks() != null ? playlist.getTracks().size() : 0;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCoverArtUrl() {
        return coverArtUrl;
    }
    
    public void setCoverArtUrl(String coverArtUrl) {
        this.coverArtUrl = coverArtUrl;
    }
    
    public Boolean getIsPublic() {
        return isPublic;
    }
    
    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }
    
    public Boolean getIsCollaborative() {
        return isCollaborative;
    }
    
    public void setIsCollaborative(Boolean isCollaborative) {
        this.isCollaborative = isCollaborative;
    }
    
    public Long getPlayCount() {
        return playCount;
    }
    
    public void setPlayCount(Long playCount) {
        this.playCount = playCount;
    }
    
    public Long getLikeCount() {
        return likeCount;
    }
    
    public void setLikeCount(Long likeCount) {
        this.likeCount = likeCount;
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
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public Integer getTrackCount() {
        return trackCount;
    }
    
    public void setTrackCount(Integer trackCount) {
        this.trackCount = trackCount;
    }
    
    public Set<Long> getTrackIds() {
        return trackIds;
    }
    
    public void setTrackIds(Set<Long> trackIds) {
        this.trackIds = trackIds;
    }
}
