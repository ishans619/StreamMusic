package com.example.StreamMusic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.StreamMusic.entity.Artist;
import com.example.StreamMusic.repository.ArtistRepository;

@Service
public class ArtistService {
    private final ArtistRepository artistRepository;
    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }
    public Artist create(Artist artist) { return artistRepository.save(artist); }
    public List<Artist> getAll() { return artistRepository.findAll(); }
    public Optional<Artist> getById(Long id) { return artistRepository.findById(id); }
    public Artist update(Long id, Artist updatedArtist) {
        return artistRepository.findById(id).map(artist -> {
            artist.setArtistName(updatedArtist.getArtistName());
            artist.setBio(updatedArtist.getBio());
            artist.setGenre(updatedArtist.getGenre());
            artist.setOrigin(updatedArtist.getOrigin());
            artist.setFormedYear(updatedArtist.getFormedYear());
            artist.setSocialLink(updatedArtist.getSocialLink());
            artist.setImage(updatedArtist.getImage());
            return artistRepository.save(artist);
        }).orElse(null);
    }
    public void delete(Long id) { artistRepository.deleteById(id); }
}