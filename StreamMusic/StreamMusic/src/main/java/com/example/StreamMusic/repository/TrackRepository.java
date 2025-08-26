package com.example.StreamMusic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StreamMusic.entity.Track;

public interface TrackRepository extends JpaRepository<Track, Long> {
}
