package library;

public class Library {
    // Library details
    private String name;
    private boolean isOpen;
    private double finePerDay;

    // Runs when I create a library without details
    public Library() {
        this.name = "City Library"; // Set the default name
        this.isOpen = true; // Start as open
        this.finePerDay = 0.5; // Set the default fine per day
    }

    // Runs when I create a library with details
    public Library(String name, boolean isOpen, double finePerDay) {
        this.name = name; // Save the name
        this.isOpen = isOpen; // Save the open status
        setFinePerDay(finePerDay); // Check the fine amount
    }

    // Get the library name
    public String getName() {
        return this.name;
    }

    // Change the library name
    public void setName(String name) {
        this.name = name;
    }

    // Check if the library is open
    public boolean isOpen() {
        return this.isOpen;
    }

    // Change the open status
    public void setOpen(boolean open) {
        this.isOpen = open;
    }

    // Get the fine per day
    public double getFinePerDay() {
        return this.finePerDay;
    }

    // Check that the fine is not negative
    public void setFinePerDay(double finePerDay) {
        if (finePerDay >= 0) { // Check the amount
            this.finePerDay = finePerDay; // Save the fine if it is okay
        } else {
            // Show an error message
            System.out.println("Fine per day cannot be negative.");
        }
    }

    // Work out the fine
    public double calculateFine(int daysLate) {
        if (daysLate <= 0) { // No late days means no fine
            return 0.0; // Return zero
        }
        // Multiply late days by the daily fine
        return daysLate * this.finePerDay;
    }

    // Switch the library status
    public void toggleOpen() {
        this.isOpen = !this.isOpen; // ! flips true and false
        // Print if it is open or closed
        System.out.println(this.name + " is now " + (this.isOpen ? "open." : "closed."));
    }
}
