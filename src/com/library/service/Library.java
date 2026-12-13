package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public Library() {
        addBook("It Ends with Us", "Colleen Hoover", 2016, "Fiction");
        addBook("To All the Boys I've Loved Before", "Jenny Han", 2014, "Fiction");
        addBook("Atomic Habits", "James Clear", 2018, "Non-Fiction");
        addMagazine("Time Magazine", 2025, 18);
    }

    public int generateId() {
        return nextId++;
    }

    public void addBook(String title, String author, int year, String genre) {
        items.add(new Book(generateId(), title, author, year, genre));
    }

    public void addMagazine(String title, int year, int issueNumber) {
        items.add(new Magazine(generateId(), title, year, issueNumber));
    }

    public void remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                break;
            }
        }
    }

    public LibraryItem findById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public List<LibraryItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        String query = keyword.toLowerCase().trim();
        List<LibraryItem> results = new ArrayList<>();

        for (LibraryItem item : items) {
            boolean matchesTitle = item.getTitle().toLowerCase().contains(query);
            boolean matchesAuthor = (item instanceof Book) &&
                    ((Book) item).getAuthor().toLowerCase().contains(query);

            if (matchesTitle || matchesAuthor) {
                results.add(item);
            }
        }
        return results;
    }
}