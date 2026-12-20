package library;

public class Book {
    // These private fields store information for each individual book.
    private String title;
    private int year;
    private boolean isAvailable;

    // STATIC: one shared counter for the entire Book class, not one counter per book.
    private static int totalBooks = 0;

    // DEFAULT CONSTRUCTOR: runs when another class writes new Book().
    public Book() {
        this.title = "untitled"; // Store the default title in this new object.
        setYear(2000); // Call the setter, which checks whether the year is valid.
        this.isAvailable = true; // A book created this way starts as available.
        totalBooks++; // Increase the shared count because one Book object was created.
    }

    // PARAMETERIZED CONSTRUCTOR: runs when another class supplies all three values.
    public Book(String title, int year, boolean isAvailable) {
        this.title = title; // Copy the supplied title into this object's title field.
        setYear(year); // Send the supplied year through the validation method.
        this.isAvailable = isAvailable; // Store the supplied availability status.
        totalBooks++; // Count this newly created Book object too.
    }

    // GETTER: another class calls getTitle() to read this book's title.
    public String getTitle() {
        return this.title; // Send the title back to the line that called this method.
    }

    // GETTER: return this book's publication year.
    public int getYear() {
        return this.year;
    }

    // SETTER: receives a year and checks it before changing the field.
    public void setYear(int year) {
        // && means both comparisons must be true for the year to be accepted.
        if (year >= 1450 && year <= 2026) {
            this.year = year; // Valid year: save it in this Book object.
        } else {
            // Invalid year: do not assign it; print an error message instead.
            System.out.println("Invalid year: " + year + ". Must be between 1450 and 2026.");
        }
    }

    // Return the current availability status: true or false.
    public boolean isAvailable() {
        return this.isAvailable;
    }

    // Change the availability field to the value supplied by the caller.
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Calculate the book's age using the current year supplied as an argument.
    public int getAge(int currentYear) {
        return currentYear - this.year; // Subtract publication year and return the result.
    }

    // BORROW ACTION: runs when another class calls thisBook.borrow().
    public void borrow() {
        // Check the book's current status before allowing it to be borrowed.
        if (this.isAvailable) {
            this.isAvailable = false; // It is now borrowed, so it is no longer available.
            System.out.println(this.title + " has been borroweed."); // Print the existing confirmation message.
        } else {
            // This branch runs if the book was already unavailable.
            System.out.println(this.title + " is already borrowed.");
        }
    }

    // RETURN ACTION: runs when another class calls thisBook.giveBack().
    public void giveBack() {
        // ! means NOT, so this condition is true when isAvailable is false.
        if (!this.isAvailable) {
            this.isAvailable = true; // Mark the returned book as available again.
            System.out.println(this.title + " has been returned."); // Confirm the return.
        } else {
            // This branch runs if the book was already available.
            System.out.println(this.title + " was not borrowed.");
        }
    }

    // STATIC GETTER: call Book.getTotalBooks(); no individual Book object is required.
    public static int getTotalBooks() {
        return totalBooks; // Return the shared number of Book objects created.
    }
}
