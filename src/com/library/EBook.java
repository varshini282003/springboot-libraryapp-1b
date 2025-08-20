package com.library;

public class EBook extends Book {
    int fileSize; // in MB

    public EBook(String title, String author, String isbn, int fileSize) {
        super(title, author, isbn); // call parent constructor
        this.fileSize = fileSize;
    }

    @Override
    public String toString() {
        return super.toString() + " [File Size: " + fileSize + "MB]";
    }
}
