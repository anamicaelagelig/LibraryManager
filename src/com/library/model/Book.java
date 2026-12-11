package com.library.model;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(int id, String title, String author, int year, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) {
        this.genre = (genre == null || genre.trim().isEmpty()) ? "General" : genre.trim();
    }

    @Override
    public String getDetails() {
        return String.format("Book [ID: %d]\nTitle: %s\nAuthor: %s\nYear: %d\nGenre: %s\nStatus: %s",
                getId(), getTitle(), author, getYear(), genre, getStatusText());
    }
}