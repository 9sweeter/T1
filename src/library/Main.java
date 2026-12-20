package library;

import java.util.Scanner; // Import Scanner so the program can read keyboard input.

public class Main {
    // Java starts running the program from this main method.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Connect Scanner to keyboard input.

        // SECTION 1: CONSTRUCTORS
        System.out.println("=== Constructors ===");

        // Each new statement creates an object and runs that class's default constructor.
        Book defaultBook = new Book();
        Member defaultMember = new Member();
        Library defaultLibrary = new Library();

        // Call getters in the other classes to retrieve and print the stored information.
        System.out.println("Default book: " + defaultBook.getTitle() + " (" + defaultBook.getYear() + ")");
        System.out.println("Default member: " + defaultMember.getName());
        System.out.println("Default library: " + defaultLibrary.getName());

        // SECTION 2: USER INPUT
        System.out.println("\n=== User input ===");
        System.out.print("Enter a book title: ");

        String title = scanner.nextLine(); // Read the full title typed by the user.

        System.out.print("Enter the publication year: ");
        int year = scanner.nextInt(); // Read the integer year typed by the user.

        // Create a Book using the user's values; this calls Book's parameterized constructor.
        Book userBook = new Book(title, year, true);

        // SECTION 3: ALL BOOKS
        System.out.println("\n=== All books ===");

        // Create an array that stores Book objects.
        Book[] books = {
                new Book("Dune", 1965, true), // Create the first Book object.
                new Book("Emma", 1815, true), // Create the second Book object.
                userBook // Add the Book object created from the user's input.
        };

        // LOOP: start at index 0; repeat while i is less than the array length.
        // i++ increases i by one after each repetition, moving to the next book.
        for (int i = 0; i < books.length; i++) {
            // books[i] selects the current Book; getters provide its details for printing.
            System.out.println(books[i].getTitle() + " | year " + books[i].getYear()
                    + " | age " + books[i].getAge(2026) + " | available: " + books[i].isAvailable());
        }

        // SECTION 4: BEFORE AND AFTER BORROWING
        System.out.println("\n=== Before and after borrowing ===");

        // books[0] selects the first array item (Dune); show its status before borrowing.
        System.out.println("Before: " + books[0].getTitle() + " available: " + books[0].isAvailable());

        // Call borrow() in Book.java; it checks availability and changes it to false.
        books[0].borrow();

        // Read the same book's status again; it should now be false.
        System.out.println("After: " + books[0].getTitle() + " available: " + books[0].isAvailable());

        // Call giveBack() in Book.java; it changes availability back to true.
        books[0].giveBack();

        // SECTION 5: MEMBERS AND FINES
        System.out.println("\n=== Members and fines ===");

        // Create a Member object using its parameterized constructor.
        Member member = new Member("Ali", 101, 0.0);

        // Read and print Ali's starting fine balance using the getter.
        System.out.println("Before fine: " + member.getFineBalance());

        // Change Ali's balance to 3.5 using the setter in Member.java.
        member.setFineBalance(3.5);

        // hasFines() returns true because the balance (3.5) is greater than zero.
        System.out.println("Has fines: " + member.hasFines());

        // payFine(1.5) checks the payment and subtracts it if the amount is valid.
        member.payFine(1.5);

        // Read and print the balance remaining after the payment.
        System.out.println("After payment: " + member.getFineBalance());

        // SECTION 6: LIBRARY
        System.out.println("\n=== Library ===");

        // Create a Library object using its parameterized constructor.
        Library library = new Library("Central Library", true, 0.5);

        // calculateFine(4) returns 4 multiplied by the daily rate (0.5).
        System.out.println("Fine for 4 days late: " + library.calculateFine(4));

        // toggleOpen() reverses the current status: true (open) becomes false (closed).
        library.toggleOpen();

        // Use getters to print the library name and its updated status.
        System.out.println(library.getName() + " open: " + library.isOpen());

        // SECTION 7: STATIC
        System.out.println("\n=== Static ===");

        // Call the static method through the Book class; no Book object is needed.
        System.out.println("Total books created: " + Book.getTotalBooks());

        scanner.close(); // Close Scanner after all keyboard input is finished.
    }
}
