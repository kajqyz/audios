package com.example.Pract4.model;

import com.example.Pract4.entity.Track;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Set;

public class TrackModel {
    
    private Long id;
    
    @NotBlank
    private String audiusId;
    
    @NotBlank
    private String title;
    
    @NotBlank
    private String artist;
    
    private String album;
    private String genre;
    private Integer duration;
    private Long playCount;
    private Long likeCount;
    private Long repostCount;
    private String coverArtUrl;
    private String audioUrl;
    private String description;
    private Boolean isExplicit;
    private Boolean isPublic;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<Long> playlistIds;
    
    // Constructors
    public TrackModel() {}
    
    public TrackModel(Track track) {
        this.id = track.getId();
        this.audiusId = track.getAudiusId();
        this.title = track.getTitle();
        this.artist = track.getArtist();
        this.album = track.getAlbum();
        this.genre = track.getGenre();
        this.duration = track.getDuration();
        this.playCount = track.getPlayCount();
        this.likeCount = track.getLikeCount();
        this.repostCount = track.getRepostCount();
        this.coverArtUrl = track.getCoverArtUrl();
        this.audioUrl = track.getAudioUrl();
        this.description = track.getDescription();
        this.isExplicit = track.getIsExplicit();
        this.isPublic = track.getIsPublic();
        this.createdAt = track.getCreatedAt();
        this.updatedAt = track.getUpdatedAt();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getAudiusId() {
        return audiusId;
    }
    
    public void setAudiusId(String audiusId) {
        this.audiusId = audiusId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getArtist() {
        return artist;
    }
    
    public void setArtist(String artist) {
        this.artist = artist;
    }
    
    public String getAlbum() {
        return album;
    }
    
    public void setAlbum(String album) {
        this.album = album;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public Integer getDuration() {
        return duration;
    }
    
    public void setDuration(Integer duration) {
        this.duration = duration;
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
    
    public Long getRepostCount() {
        return repostCount;
    }
    
    public void setRepostCount(Long repostCount) {
        this.repostCount = repostCount;
    }
    
    public String getCoverArtUrl() {
        return coverArtUrl;
    }
    
    public void setCoverArtUrl(String coverArtUrl) {
        this.coverArtUrl = coverArtUrl;
    }
    
    public String getAudioUrl() {
        return audioUrl;
    }
    
    public void setAudioUrl(String audioUrl) {
        this.audioUrl = audioUrl;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Boolean getIsExplicit() {
        return isExplicit;
    }
    
    public void setIsExplicit(Boolean isExplicit) {
        this.isExplicit = isExplicit;
    }
    
    public Boolean getIsPublic() {
        return isPublic;
    }
    
    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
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
    
    public Set<Long> getPlaylistIds() {
        return playlistIds;
    }
    
    public void setPlaylistIds(Set<Long> playlistIds) {
        this.playlistIds = playlistIds;
    }
}
