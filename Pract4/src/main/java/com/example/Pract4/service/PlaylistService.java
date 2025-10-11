package com.example.Pract4.service;

import com.example.Pract4.entity.Playlist;
import com.example.Pract4.entity.Track;
import com.example.Pract4.entity.User;
import com.example.Pract4.model.PlaylistModel;
import com.example.Pract4.repository.PlaylistRepository;
import com.example.Pract4.repository.TrackRepository;
import com.example.Pract4.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PlaylistService {
    
    private static final Logger logger = LoggerFactory.getLogger(PlaylistService.class);
    
    @Autowired
    private PlaylistRepository playlistRepository;
    
    @Autowired
    private TrackRepository trackRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<PlaylistModel> getAllPlaylists() {
        return playlistRepository.findAll().stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public List<PlaylistModel> searchPlaylists(String query) {
        return playlistRepository.findByNameContainingIgnoreCase(query)
                .stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public List<PlaylistModel> getTopPlaylistsByPlays(int limit) {
        return playlistRepository.findTopByOrderByPlayCountDesc()
                .stream()
                .limit(limit)
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public Optional<PlaylistModel> getPlaylistById(Long id) {
        return playlistRepository.findById(id)
                .map(PlaylistModel::new);
    }
    
    public List<PlaylistModel> getPlaylistsByUserId(Long userId) {
        return playlistRepository.findByUserId(userId).stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public List<PlaylistModel> getPublicPlaylists() {
        return playlistRepository.findPublicPlaylists().stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public PlaylistModel createPlaylist(PlaylistModel playlistModel, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Playlist playlist = new Playlist();
        playlist.setName(playlistModel.getName());
        playlist.setDescription(playlistModel.getDescription());
        playlist.setCoverArtUrl(playlistModel.getCoverArtUrl());
        playlist.setIsPublic(playlistModel.getIsPublic() != null ? playlistModel.getIsPublic() : true);
        playlist.setIsCollaborative(playlistModel.getIsCollaborative() != null ? playlistModel.getIsCollaborative() : false);
        playlist.setUser(user);
        
        Playlist savedPlaylist = playlistRepository.save(playlist);
        logger.info("Created playlist: {} for user: {}", savedPlaylist.getName(), userId);
        return new PlaylistModel(savedPlaylist);
    }
    
    public Optional<PlaylistModel> updatePlaylist(Long id, PlaylistModel playlistModel) {
        return playlistRepository.findById(id)
                .map(playlist -> {
                    playlist.setName(playlistModel.getName());
                    playlist.setDescription(playlistModel.getDescription());
                    playlist.setCoverArtUrl(playlistModel.getCoverArtUrl());
                    playlist.setIsPublic(playlistModel.getIsPublic());
                    playlist.setIsCollaborative(playlistModel.getIsCollaborative());
                    return playlistRepository.save(playlist);
                })
                .map(PlaylistModel::new);
    }
    
    public boolean deletePlaylist(Long id) {
        if (playlistRepository.existsById(id)) {
            playlistRepository.deleteById(id);
            logger.info("Deleted playlist with id: {}", id);
            return true;
        }
        return false;
    }
    
    public PlaylistModel addTrackToPlaylist(Long playlistId, Long trackId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
        
        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));
        
        playlist.addTrack(track);
        Playlist savedPlaylist = playlistRepository.save(playlist);
        logger.info("Added track {} to playlist {}", trackId, playlistId);
        return new PlaylistModel(savedPlaylist);
    }
    
    public PlaylistModel removeTrackFromPlaylist(Long playlistId, Long trackId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
        
        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));
        
        playlist.removeTrack(track);
        Playlist savedPlaylist = playlistRepository.save(playlist);
        logger.info("Removed track {} from playlist {}", trackId, playlistId);
        return new PlaylistModel(savedPlaylist);
    }
    
    public PlaylistModel playPlaylist(Long playlistId) {
        return playlistRepository.findById(playlistId)
                .map(playlist -> {
                    playlist.incrementPlayCount();
                    Playlist savedPlaylist = playlistRepository.save(playlist);
                    logger.info("Playlist {} played, new play count: {}", playlistId, savedPlaylist.getPlayCount());
                    return new PlaylistModel(savedPlaylist);
                })
                .orElse(null);
    }
    
    public PlaylistModel likePlaylist(Long playlistId) {
        return playlistRepository.findById(playlistId)
                .map(playlist -> {
                    playlist.incrementLikeCount();
                    Playlist savedPlaylist = playlistRepository.save(playlist);
                    logger.info("Playlist {} liked, new like count: {}", playlistId, savedPlaylist.getLikeCount());
                    return new PlaylistModel(savedPlaylist);
                })
                .orElse(null);
    }

    public List<PlaylistModel> getTopPlaylistsByPlayCount() {
        return playlistRepository.findTopPlaylistsByPlayCount().stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public List<PlaylistModel> getTopPlaylistsByLikeCount() {
        return playlistRepository.findTopPlaylistsByLikeCount().stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public List<PlaylistModel> getLatestPlaylists() {
        return playlistRepository.findLatestPlaylists().stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
    
    public List<PlaylistModel> getPublicPlaylistsByUserId(Long userId) {
        return playlistRepository.findPublicPlaylistsByUserId(userId).stream()
                .map(PlaylistModel::new)
                .collect(Collectors.toList());
    }
}
