package com.example.StreamMusic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StreamMusic.entity.Playlist;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
}
