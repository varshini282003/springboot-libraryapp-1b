package com.library;

import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public void displayAllBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }
    public void removeBook(Book b) {
        books.remove(b);
        System.out.println("Removed: " + b.getTitle());
    }
    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b; // found
            }
        }
        return null; // not found
    }


}
