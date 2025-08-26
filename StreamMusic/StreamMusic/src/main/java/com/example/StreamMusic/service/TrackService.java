package com.example.StreamMusic.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StreamMusic.entity.Artist;
import com.example.StreamMusic.entity.Track;
import com.example.StreamMusic.repository.ArtistRepository;
import com.example.StreamMusic.repository.TrackRepository;

@Service
public class TrackService {
    private final TrackRepository trackRepository;
    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }
    
    @Autowired
    private ArtistRepository artistRepository;
    
    public Track create(Track track) {
        if (track.getArtist() != null && track.getArtist().getId() != null) {
            Optional<Artist> artistOpt = artistRepository.findById(track.getArtist().getId());
            if (artistOpt.isPresent()) {
                track.setArtist(artistOpt.get());
            } else {
                // Optional: handle artist not found - maybe throw error
            }
        }
        return trackRepository.save(track);
    }
    public List<Track> getAll() { return trackRepository.findAll(); }
    public Optional<Track> getById(Long id) { return trackRepository.findById(id); }
    public Track update(Long id, Track updatedTrack) {
        return trackRepository.findById(id).map(track -> {
            track.setTitle(updatedTrack.getTitle());
            track.setAlbumName(updatedTrack.getAlbumName());
            track.setReleaseDate(updatedTrack.getReleaseDate());
            track.setDuration(updatedTrack.getDuration());
            track.setGenre(updatedTrack.getGenre());
            track.setDescription(updatedTrack.getDescription());
            track.setPlayCount(updatedTrack.getPlayCount());
            track.setFileUrl(updatedTrack.getFileUrl());
            track.setCoverImage(updatedTrack.getCoverImage());
            return trackRepository.save(track);
        }).orElse(null);
    }
    public void delete(Long id) { trackRepository.deleteById(id); }
}
