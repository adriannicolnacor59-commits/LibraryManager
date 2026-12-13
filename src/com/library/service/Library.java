
package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;

import java.util.ArrayList;

public class Library {

    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        for (LibraryItem existing : items) {
            if (existing.getId() == item.getId()) {
                throw new IllegalArgumentException("Duplicate item ID.");
            }

            if (existing instanceof Book && item instanceof Book) {
                Book existingBook = (Book) existing;
                Book newBook = (Book) item;

                boolean sameTitle = existingBook.getTitle().trim()
                        .equalsIgnoreCase(newBook.getTitle().trim());

                boolean sameAuthor = existingBook.getAuthor().trim()
                        .equalsIgnoreCase(newBook.getAuthor().trim());

                if (sameTitle && sameAuthor) {
                    throw new IllegalArgumentException(
                            "This book is already in the library."
                    );
                }
            }
        }

        items.add(item);
    }
    public void removeItem(int id) {
        items.removeIf(item -> item.getId() == id);
    }

    public void updateItem(LibraryItem updatedItem) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == updatedItem.getId()) {
                items.set(i, updatedItem);
                return;
            }
        }

        throw new IllegalArgumentException("Item not found.");
    }

    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();

        String searchText = keyword == null
                ? ""
                : keyword.trim().toLowerCase();

        for (LibraryItem item : items) {
            String title = item.getTitle().toLowerCase();
            String author = "";

            if (item instanceof Book) {
                author = ((Book) item).getAuthor().toLowerCase();
            }

            if (title.contains(searchText) || author.contains(searchText)) {
                results.add(item);
            }
        }

        return results;
    }

    public int generateId() {
        int highestId = 0;

        for (LibraryItem item : items) {
            if (item.getId() > highestId) {
                highestId = item.getId();
            }
        }

        return highestId + 1;
    }
}
