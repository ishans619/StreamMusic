package com.example.StreamMusic.service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StreamMusic.entity.Playlist;
import com.example.StreamMusic.entity.Track;
import com.example.StreamMusic.repository.PlaylistRepository;
import com.example.StreamMusic.repository.TrackRepository;

@Service
public class PlaylistService {
    private final PlaylistRepository playlistRepository;
    public PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }
    @Autowired
    private TrackRepository trackRepository;

    public Playlist create(Playlist playlist) {
        Set<Track> resolvedTracks = new HashSet<>();
        if (playlist.getTracks() != null) {
            for (Track t : playlist.getTracks()) {
                if (t.getId() != null) {
                    Track track = trackRepository.findById(t.getId()).orElse(null);
                    if (track != null) resolvedTracks.add(track);
                }
            }
        }
        playlist.setTracks(resolvedTracks);
        return playlistRepository.save(playlist);
    }

    public List<Playlist> getAll() { return playlistRepository.findAll(); }
    public Optional<Playlist> getById(Long id) { return playlistRepository.findById(id); }
    public void delete(Long id) { playlistRepository.deleteById(id); }
}
