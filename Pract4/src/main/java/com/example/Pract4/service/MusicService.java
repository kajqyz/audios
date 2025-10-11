package com.example.Pract4.service;

import com.example.Pract4.entity.Track;
import com.example.Pract4.model.TrackModel;
import com.example.Pract4.repository.TrackRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MusicService {
    
    private static final Logger logger = LoggerFactory.getLogger(MusicService.class);
    
    @Autowired
    private TrackRepository trackRepository;
    
    public List<TrackModel> getAllTracks() {
        return trackRepository.findAll().stream()
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public List<TrackModel> searchTracks(String query) {
        return trackRepository.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(query, query)
                .stream()
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public List<TrackModel> getTracksByGenre(String genre) {
        return trackRepository.findByGenreIgnoreCase(genre)
                .stream()
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public List<TrackModel> getTopTracksByPlays(int limit) {
        return trackRepository.findTop10ByOrderByPlayCountDesc()
                .stream()
                .limit(limit)
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public Optional<TrackModel> getTrackById(Long id) {
        return trackRepository.findById(id)
                .map(TrackModel::new);
    }
    
    public Optional<TrackModel> getTrackByVkId(String vkId) {
        return trackRepository.findByVkId(vkId)
                .map(TrackModel::new);
    }

    public List<TrackModel> getTopTracksByPlayCount() {
        return trackRepository.findTopTracksByPlayCount().stream()
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public List<TrackModel> getTopTracksByLikeCount() {
        return trackRepository.findTopTracksByLikeCount().stream()
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public List<TrackModel> getLatestTracks() {
        return trackRepository.findLatestTracks().stream()
                .map(TrackModel::new)
                .collect(Collectors.toList());
    }
    
    public TrackModel playTrack(Long trackId) {
        return trackRepository.findById(trackId)
                .map(track -> {
                    track.incrementPlayCount();
                    Track savedTrack = trackRepository.save(track);
                    logger.info("Track {} played, new play count: {}", trackId, savedTrack.getPlayCount());
                    return new TrackModel(savedTrack);
                })
                .orElse(null);
    }
    
    public TrackModel likeTrack(Long trackId) {
        return trackRepository.findById(trackId)
                .map(track -> {
                    track.incrementLikeCount();
                    Track savedTrack = trackRepository.save(track);
                    logger.info("Track {} liked, new like count: {}", trackId, savedTrack.getLikeCount());
                    return new TrackModel(savedTrack);
                })
                .orElse(null);
    }
    
    public TrackModel repostTrack(Long trackId) {
        return trackRepository.findById(trackId)
                .map(track -> {
                    track.incrementRepostCount();
                    Track savedTrack = trackRepository.save(track);
                    logger.info("Track {} reposted, new repost count: {}", trackId, savedTrack.getRepostCount());
                    return new TrackModel(savedTrack);
                })
                .orElse(null);
    }
}
