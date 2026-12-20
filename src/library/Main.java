package library;

import java.util.Scanner; // Let me read keyboard input

public class Main {
    // The program starts here
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Set up keyboard input

        // SECTION 1: CONSTRUCTORS
        System.out.println("=== Constructors ===");

        // Make the default objects
        Book defaultBook = new Book();
        Member defaultMember = new Member();
        Library defaultLibrary = new Library();

        // Get the details and print them
        System.out.println("Default book: " + defaultBook.getTitle() + " (" + defaultBook.getYear() + ")");
        System.out.println("Default member: " + defaultMember.getName());
        System.out.println("Default library: " + defaultLibrary.getName());

        // SECTION 2: USER INPUT
        System.out.println("\n=== User input ===");
        System.out.print("Enter a book title: ");

        String title = scanner.nextLine(); // Read the book title

        System.out.print("Enter the publication year: ");
        int year = scanner.nextInt(); // Read the year

        // Make a book with the values entered
        Book userBook = new Book(title, year, true);

        // SECTION 3: ALL BOOKS
        System.out.println("\n=== All books ===");

        // Keep the books in an array
        Book[] books = {
                new Book("Dune", 1965, true), // Add the first book
                new Book("Emma", 1815, true), // Add the second book
                userBook // Add the book entered by the user
        };

        // Go through each book in the array
        // Move to the next book each time
        for (int i = 0; i < books.length; i++) {
            // Print this book's details
            System.out.println(books[i].getTitle() + " | year " + books[i].getYear()
                    + " | age " + books[i].getAge(2026) + " | available: " + books[i].isAvailable());
        }

        // SECTION 4: BEFORE AND AFTER BORROWING
        System.out.println("\n=== Before and after borrowing ===");

        // Check the first book before borrowing
        System.out.println("Before: " + books[0].getTitle() + " available: " + books[0].isAvailable());

        // Borrow the first book
        books[0].borrow();

        // Check the status again
        System.out.println("After: " + books[0].getTitle() + " available: " + books[0].isAvailable());

        // Return the book
        books[0].giveBack();

        // SECTION 5: MEMBERS AND FINES
        System.out.println("\n=== Members and fines ===");

        // Make a member called Ali
        Member member = new Member("Ali", 101, 0.0);

        // Check the starting balance
        System.out.println("Before fine: " + member.getFineBalance());

        // Set the fine to 3.5
        member.setFineBalance(3.5);

        // Check if Ali owes money
        System.out.println("Has fines: " + member.hasFines());

        // Ali pays 1.5
        member.payFine(1.5);

        // Check the balance after paying
        System.out.println("After payment: " + member.getFineBalance());

        // SECTION 6: LIBRARY
        System.out.println("\n=== Library ===");

        // Make a library
        Library library = new Library("Central Library", true, 0.5);

        // Calculate the fine for 4 late days
        System.out.println("Fine for 4 days late: " + library.calculateFine(4));

        // Switch the open/closed status
        library.toggleOpen();

        // Show the library name and status
        System.out.println(library.getName() + " open: " + library.isOpen());

        // SECTION 7: STATIC
        System.out.println("\n=== Static ===");

        // Show how many books were created
        System.out.println("Total books created: " + Book.getTotalBooks());

        scanner.close(); // Close Scanner when finished
    }
}
