package com.example.StreamMusic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StreamMusic.entity.Artist;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
}
