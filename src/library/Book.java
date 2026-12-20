package library;

public class Book {
    // Book information
    private String title;
    private int year;
    private boolean isAvailable;

    // Counts all books created
    private static int totalBooks = 0;

    // Default constructor (used when no info is given)
    public Book() {
        this.title = "untitled"; // Default title
        setYear(2000); // Set the default year
        this.isAvailable = true; // Book is available
        totalBooks++; // Add 1 to the book counter
    }

    // Constructor with book information
    public Book(String title, int year, boolean isAvailable) {
        this.title = title; // Save the book title
        setYear(year); // Check and save the year
        this.isAvailable = isAvailable; // Save availability
        totalBooks++; // Count this book
    }

    // Get the book title
    public String getTitle() {
        return this.title;
    }

    // Get the publication year
    public int getYear() {
        return this.year;
    }

    // Set the year if it's valid
    public void setYear(int year) {
        if (year >= 1450 && year <= 2026) {
            this.year = year; // Save the year
        } else {
            // Show error if the year is wrong
            System.out.println("Invalid year: " + year + ". Must be between 1450 and 2026.");
        }
    }

    // Check if the book is available
    public boolean isAvailable() {
        return this.isAvailable;
    }

    // Change book availability
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Calculate how old the book is
    public int getAge(int currentYear) {
        return currentYear - this.year;
    }

    // Borrow the book
    public void borrow() {
        if (this.isAvailable) {
            this.isAvailable = false; // Book is now borrowed
            System.out.println(this.title + " has been borroweed.");
        } else {
            // Book is already borrowed
            System.out.println(this.title + " is already borrowed.");
        }
    }

    // Return the book
    public void giveBack() {
        if (!this.isAvailable) {
            this.isAvailable = true; // Book is available again
            System.out.println(this.title + " has been returned.");
        } else {
            // Book was not borrowed
            System.out.println(this.title + " was not borrowed.");
        }
    }

    // Get the total number of books created
    public static int getTotalBooks() {
        return totalBooks;
    }
}
