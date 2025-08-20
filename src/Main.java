import com.library.Book;
import com.library.Library;
import com.library.User;

public class Main {
    public static void main(String[] args) {
        // Step 1: Create Book
        Book b1 = new Book("Harry Potter", "J.K. Rowling", "12345");

        // Step 2: Create User
        User u1 = new User("Varshini", 101);

        // Step 3: Borrow book
        u1.borrowBook(b1);

        // Step 4: Display details
        u1.displayUserDetails();

        // Step 5: Return book
        u1.returnBook(b1);

        // Step 6: Display again
        u1.displayUserDetails();
        Library lib = new Library();

        // Create some Books
        Book b4= new Book("Harry Potter", "J.K. Rowling", "12345");
        Book b2 = new Book("The Alchemist", "Paulo Coelho", "67890");

        // Add Books to Library
        lib.addBook(b1);
        lib.addBook(b2);

        // Display all books
        System.out.println("Books in the Library:");
        lib.displayAllBooks();
        lib.removeBook(b1);
        System.out.println("Books in Library after removal:");
        lib.displayAllBooks();
        Book found = lib.searchBook("The Alchemist");
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Book not found!");
        }

    }
}