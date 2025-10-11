package com.example.Pract4.repository;

import com.example.Pract4.entity.Playlist;
import com.example.Pract4.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    
    List<Playlist> findByUser(User user);
    
    List<Playlist> findByUserId(Long userId);
    
    @Query("SELECT p FROM Playlist p WHERE p.isPublic = true")
    List<Playlist> findPublicPlaylists();
    
    @Query("SELECT p FROM Playlist p WHERE p.name LIKE %:name%")
    List<Playlist> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT p FROM Playlist p WHERE p.isPublic = true ORDER BY p.playCount DESC")
    List<Playlist> findTopPlaylistsByPlayCount();
    
    @Query("SELECT p FROM Playlist p WHERE p.isPublic = true ORDER BY p.likeCount DESC")
    List<Playlist> findTopPlaylistsByLikeCount();
    
    @Query("SELECT p FROM Playlist p WHERE p.isPublic = true ORDER BY p.createdAt DESC")
    List<Playlist> findLatestPlaylists();
    
    @Query("SELECT p FROM Playlist p WHERE p.isPublic = true AND (p.name LIKE %:searchTerm% OR p.description LIKE %:searchTerm%)")
    List<Playlist> searchPlaylists(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT p FROM Playlist p WHERE p.isCollaborative = :isCollaborative")
    List<Playlist> findByIsCollaborative(@Param("isCollaborative") Boolean isCollaborative);
    
    @Query("SELECT p FROM Playlist p WHERE p.user.id = :userId AND p.isPublic = true")
    List<Playlist> findPublicPlaylistsByUserId(@Param("userId") Long userId);
    
    List<Playlist> findByNameContainingIgnoreCase(String name);
    
    List<Playlist> findTopByOrderByPlayCountDesc();
}
