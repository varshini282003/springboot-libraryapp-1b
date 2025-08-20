package com.library;

import java.util.Scanner;

public class LibraryManager {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add EBook");
            System.out.println("3. Remove Book by ISBN");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Add normal Book
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    Book book = new Book(title, author, isbn);
                    lib.addBook(book);
                    System.out.println("Book added!");
                    break;

                case 2:
                    // Add EBook
                    System.out.print("Enter title: ");
                    String etitle = sc.nextLine();
                    System.out.print("Enter author: ");
                    String eauthor = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String eisbn = sc.nextLine();
                    System.out.print("Enter file size (MB): ");
                    int fileSize = sc.nextInt();
                    sc.nextLine(); // consume newline

                    EBook ebook = new EBook(etitle, eauthor, eisbn, fileSize);
                    lib.addBook(ebook);
                    System.out.println("EBook added!");
                    break;

                case 3:
                    // Remove Book
                    System.out.print("Enter ISBN of book to remove: ");
                    String removeIsbn = sc.nextLine();
                    Book toRemove = null;
                    for (Book b : lib.books) {
                        if (b.getIsbn().equals(removeIsbn)) {
                            toRemove = b;
                            break;
                        }
                    }
                    if (toRemove != null) {
                        lib.books.remove(toRemove);
                        System.out.println("Removed: " + toRemove.getTitle());
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    // Search Book
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    boolean found = false;
                    for (Book b : lib.books) {
                        if (b.getTitle().equalsIgnoreCase(searchTitle)) {
                            System.out.println("Found: " + b);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    // Display all books
                    System.out.println("Books in Library:");
                    lib.displayAllBooks();
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
