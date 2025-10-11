package com.example.Pract4.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tracks")
public class Track {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "audius_id", unique = true)
    private String audiusId;
    
    @Column(name = "vk_id", unique = true)
    private String vkId;
    
    @NotBlank
    @Column(name = "title")
    private String title;
    
    @NotBlank
    @Column(name = "artist")
    private String artist;
    
    @Column(name = "album")
    private String album;
    
    @Column(name = "genre")
    private String genre;
    
    @Column(name = "duration")
    private Integer duration; // в секундах
    
    @Column(name = "play_count")
    private Long playCount = 0L;
    
    @Column(name = "like_count")
    private Long likeCount = 0L;
    
    @Column(name = "repost_count")
    private Long repostCount = 0L;
    
    @Column(name = "cover_art_url")
    private String coverArtUrl;
    
    @Column(name = "audio_url")
    private String audioUrl;
    
    @Column(name = "description", length = 1000)
    private String description;
    
    @Column(name = "is_explicit")
    private Boolean isExplicit = false;
    
    @Column(name = "is_public")
    private Boolean isPublic = true;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToMany(mappedBy = "tracks")
    private Set<Playlist> playlists = new HashSet<>();
    
    @OneToMany(mappedBy = "track", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<UserTrackInteraction> userInteractions = new HashSet<>();
    
    // Constructors
    public Track() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Track(String audiusId, String title, String artist) {
        this();
        this.audiusId = audiusId;
        this.title = title;
        this.artist = artist;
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
    
    public String getVkId() {
        return vkId;
    }
    
    public void setVkId(String vkId) {
        this.vkId = vkId;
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
    
    public Set<Playlist> getPlaylists() {
        return playlists;
    }
    
    public void setPlaylists(Set<Playlist> playlists) {
        this.playlists = playlists;
    }
    
    public Set<UserTrackInteraction> getUserInteractions() {
        return userInteractions;
    }
    
    public void setUserInteractions(Set<UserTrackInteraction> userInteractions) {
        this.userInteractions = userInteractions;
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    public void incrementPlayCount() {
        this.playCount++;
    }
    
    public void incrementLikeCount() {
        this.likeCount++;
    }
    
    public void incrementRepostCount() {
        this.repostCount++;
    }
}