package com.example.Pract4.repository;

import com.example.Pract4.entity.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrackRepository extends JpaRepository<Track, Long> {
    
    Optional<Track> findByAudiusId(String audiusId);
    
    Optional<Track> findByVkId(String vkId);
    
    @Query("SELECT t FROM Track t WHERE t.title LIKE %:title%")
    List<Track> findByTitleContaining(@Param("title") String title);
    
    @Query("SELECT t FROM Track t WHERE t.artist LIKE %:artist%")
    List<Track> findByArtistContaining(@Param("artist") String artist);
    
    @Query("SELECT t FROM Track t WHERE t.genre = :genre")
    List<Track> findByGenre(@Param("genre") String genre);
    
    @Query("SELECT t FROM Track t WHERE t.isPublic = true ORDER BY t.playCount DESC")
    List<Track> findTopTracksByPlayCount();
    
    @Query("SELECT t FROM Track t WHERE t.isPublic = true ORDER BY t.likeCount DESC")
    List<Track> findTopTracksByLikeCount();
    
    @Query("SELECT t FROM Track t WHERE t.isPublic = true ORDER BY t.createdAt DESC")
    List<Track> findLatestTracks();
    
    @Query("SELECT t FROM Track t WHERE t.isPublic = true AND (t.title LIKE %:searchTerm% OR t.artist LIKE %:searchTerm% OR t.album LIKE %:searchTerm%)")
    List<Track> searchTracks(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT t FROM Track t WHERE t.isExplicit = :isExplicit")
    List<Track> findByIsExplicit(@Param("isExplicit") Boolean isExplicit);
    
    @Query("SELECT t FROM Track t WHERE t.duration BETWEEN :minDuration AND :maxDuration")
    List<Track> findByDurationBetween(@Param("minDuration") Integer minDuration, @Param("maxDuration") Integer maxDuration);
    
    List<Track> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(String title, String artist);
    
    List<Track> findByGenreIgnoreCase(String genre);
    
    List<Track> findTop10ByOrderByPlayCountDesc();
}
