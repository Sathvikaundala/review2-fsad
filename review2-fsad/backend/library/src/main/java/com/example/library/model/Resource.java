package com.example.library.model;

import jakarta.persistence.*;

@Entity
public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category;

    @Column(length = 2000)
    private String description;

    private String fileUrl;

    private int downloads;
    private double rating;

    // ✅ GETTERS
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getFileUrl() { return fileUrl; }
    public int getDownloads() { return downloads; }
    public double getRating() { return rating; }

    // ✅ SETTERS
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setCategory(String category) { this.category = category; }
    public void setDescription(String description) { this.description = description; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
    public void setDownloads(int downloads) { this.downloads = downloads; }
    public void setRating(double rating) { this.rating = rating; }
}