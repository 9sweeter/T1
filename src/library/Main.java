package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Constructors ===");
        Book defaultBook = new Book();
        Member defaultMember = new Member();
        Library defaultLibrary = new Library();
        System.out.println("Default book: " + defaultBook.getTitle() + " (" + defaultBook.getYear() + ")");
        System.out.println("Default member: " + defaultMember.getName());
        System.out.println("Default library: " + defaultLibrary.getName());

        System.out.println("\n=== User input ===");
        System.out.print("Enter a book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter the publication year: ");
        int year = scanner.nextInt();
        Book userBook = new Book(title, year, true);

        System.out.println("\n=== All books ===");
        Book[] books = {
                new Book("Dune", 1965, true),
                new Book("Emma", 1815, true),
                userBook
        };
        for (int i = 0; i < books.length; i++) {
            System.out.println(books[i].getTitle() + " | year " + books[i].getYear()
                    + " | age " + books[i].getAge(2026) + " | available: " + books[i].isAvailable());
        }

        System.out.println("\n=== Before and after borrowing ===");
        System.out.println("Before: " + books[0].getTitle() + " available: " + books[0].isAvailable());
        books[0].borrow();
        System.out.println("After: " + books[0].getTitle() + " available: " + books[0].isAvailable());
        books[0].giveBack();

        System.out.println("\n=== Members and fines ===");
        Member member = new Member("Ali", 101, 0.0);
        System.out.println("Before fine: " + member.getFineBalance());
        member.setFineBalance(3.5);
        System.out.println("Has fines: " + member.hasFines());
        member.payFine(1.5);
        System.out.println("After payment: " + member.getFineBalance());

        System.out.println("\n=== Library ===");
        Library library = new Library("Central Library", true, 0.5);
        System.out.println("Fine for 4 days late: " + library.calculateFine(4));
        library.toggleOpen();
        System.out.println(library.getName() + " open: " + library.isOpen());

        System.out.println("\n=== Static ===");
        System.out.println("Total books created: " + Book.getTotalBooks());

        scanner.close();
    }
}
