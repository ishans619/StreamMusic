package com.example.StreamMusic.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Track {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String albumName;
    private String releaseDate;
    private String duration;
    private String genre;
    private String description;
    private Integer playCount;
    private String fileUrl;
    private String coverImage;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;


	public Track() {
		super();
	}

	

	public Track(Long id, String title, String albumName, String releaseDate, String duration, String genre,
			String description, Integer playCount, String fileUrl, String coverImage, Artist artist,
			Set<Playlist> playlists) {
		super();
		this.id = id;
		this.title = title;
		this.albumName = albumName;
		this.releaseDate = releaseDate;
		this.duration = duration;
		this.genre = genre;
		this.description = description;
		this.playCount = playCount;
		this.fileUrl = fileUrl;
		this.coverImage = coverImage;
		this.artist = artist;
		this.playlists = playlists;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAlbumName() {
		return albumName;
	}

	public void setAlbumName(String albumName) {
		this.albumName = albumName;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getPlayCount() {
		return playCount;
	}

	public void setPlayCount(Integer playCount) {
		this.playCount = playCount;
	}

	public String getFileUrl() {
		return fileUrl;
	}

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getCoverImage() {
		return coverImage;
	}

	public void setCoverImage(String coverImage) {
		this.coverImage = coverImage;
	}

	public Artist getArtist() {
		return artist;
	}

	public void setArtist(Artist artist) {
		this.artist = artist;
	}



	public Set<Playlist> getPlaylists() {
		return playlists;
	}



	public void setPlaylists(Set<Playlist> playlists) {
		this.playlists = playlists;
	}
	
	

    
}
