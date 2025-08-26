package com.example.StreamMusic.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String artistName;
    private String bio;
    private String genre;
    private String origin;
    private String formedYear;
    private String socialLink;
    private String image;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Track> tracksProduced;

	public Artist() {
		super();
	}

	public Artist(Long id, String artistName, String bio, String genre, String origin, String formedYear,
			String socialLink, String image, List<Track> tracksProduced) {
		super();
		this.id = id;
		this.artistName = artistName;
		this.bio = bio;
		this.genre = genre;
		this.origin = origin;
		this.formedYear = formedYear;
		this.socialLink = socialLink;
		this.image = image;
		this.tracksProduced = tracksProduced;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getArtistName() {
		return artistName;
	}

	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getFormedYear() {
		return formedYear;
	}

	public void setFormedYear(String formedYear) {
		this.formedYear = formedYear;
	}

	public String getSocialLink() {
		return socialLink;
	}

	public void setSocialLink(String socialLink) {
		this.socialLink = socialLink;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public List<Track> getTracksProduced() {
		return tracksProduced;
	}

	public void setTracksProduced(List<Track> tracksProduced) {
		this.tracksProduced = tracksProduced;
	}
	 
}
