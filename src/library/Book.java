package library;

public class Book {
    // Book details
    private String title;
    private int year;
    private boolean isAvailable;

    // Shared count for all books
    private static int totalBooks = 0;

    // Runs when I create a book without details
    public Book() {
        this.title = "untitled"; // Set the default title
        setYear(2000); // Check the default year
        this.isAvailable = true; // Start as available
        totalBooks++; // Add one to the count
    }

    // Runs when I create a book with details
    public Book(String title, int year, boolean isAvailable) {
        this.title = title; // Save the title
        setYear(year); // Check and save the year
        this.isAvailable = isAvailable; // Save the availability
        totalBooks++; // Add one to the count
    }

    // Get the title
    public String getTitle() {
        return this.title; // Send the title back
    }

    // Get the year
    public int getYear() {
        return this.year;
    }

    // Check if the year is okay
    public void setYear(int year) {
        // Both checks need to be true
        if (year >= 1450 && year <= 2026) {
            this.year = year; // Save the year
        } else {
            // Show an error if the year is not okay
            System.out.println("Invalid year: " + year + ". Must be between 1450 and 2026.");
        }
    }

    // Check if the book is available
    public boolean isAvailable() {
        return this.isAvailable;
    }

    // Change the availability
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Work out the book age
    public int getAge(int currentYear) {
        return currentYear - this.year; // Current year minus book year
    }

    // Borrow the book
    public void borrow() {
        // Check if it is available first
        if (this.isAvailable) {
            this.isAvailable = false; // Mark it as borrowed
            System.out.println(this.title + " has been borroweed."); // Print a message
        } else {
            // It is already borrowed
            System.out.println(this.title + " is already borrowed.");
        }
    }

    // Return the book
    public void giveBack() {
        // ! means NOT, so this checks if it is borrowed
        if (!this.isAvailable) {
            this.isAvailable = true; // Mark it as available again
            System.out.println(this.title + " has been returned."); // Print a message
        } else {
            // It was already available
            System.out.println(this.title + " was not borrowed.");
        }
    }

    // Get the total number of books
    public static int getTotalBooks() {
        return totalBooks; // Send the count back
    }
}
