package library;

public class Book{
    private String title;
    private int year;
    private boolean isAvailable;

    private static int totalBooks = 0;

    public Book() {
        this.title = "untitled";
        setYear(2000);
        this.isAvailable = true;
        totalBooks++;
    }

    public Book(String title, int year, boolean isAvailable) {
        this.title = title;
        setYear(year);
        this.isAvailable = isAvailable;
        totalBooks++;
    }
    public String getTitle() {
        return  this.title;
    }
    public int getYear() {
        return this.year;
    }

    public  void setYear(int year) {
        if (year >= 1450 && year <= 2026) {
            this.year = year;
        } else {
            System.out.println("Invalid year: " + year + ". Must be between 1450 and 2026.");
        }
    }

    public  boolean isAvailable() {
        return this.isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public int getAge(int currentYear) {
        return currentYear - this.year;
    }

    public void borrow() {
        if (this.isAvailable) {
            this.isAvailable = false;
            System.out.println(this.title + " has been borroweed.");
        } else {
            System.out.println(this.title + " is already borrowed.");
        }
    }
    public void giveBack() {
        if (!this.isAvailable) {
            this.isAvailable = true;
            System.out.println(this.title + " has been returned.");
        } else {
            System.out.println(this.title + " was not borrowed.");
        }
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}