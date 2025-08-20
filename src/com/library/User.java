package com.library;

import java.util.ArrayList;

public class User {
    String name;
    int id;
    ArrayList<Book> borrowedBooks = new ArrayList<>();
    public User(String name,int id){
        this.id=id;
        this.name=name;
       // this.borrowedBooks = borrowedBooks;

    }
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        System.out.println(name + " borrowed " + book.getTitle());
    }
    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        System.out.println(name + " returned " + book.getTitle());
    }
    public void displayUserDetails() {
        System.out.println("User: " + name + " (ID: " + id + ")");
        System.out.println("Borrowed Books:");
        for (Book b : borrowedBooks) {
            System.out.println(" - " + b);
        }
    }

}
