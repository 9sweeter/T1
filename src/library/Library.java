package library;

public class Library {
    // private fields store information about this library.
    private String name;
    private boolean isOpen;
    private double finePerDay;

    // Default constructor: runs when another class writes new Library().
    public Library() {
        this.name = "City Library"; // Set the default library name.
        this.isOpen = true; // The default library starts open.
        this.finePerDay = 0.5; // Set the default fine rate per late day.
    }

    // Paramterized constructor: runs when library details are supplied.
    public Library(String name, boolean isOpen, double finePerDay) {
        this.name = name; // Store the supplied library name.
        this.isOpen = isOpen; // Store the supplied opening status.
        setFinePerDay(finePerDay); // Validate the supplied fine rate before saving it.
    }

    // Getter: return library's name.
    public String getName() {
        return this.name;
    }

    // SEtter: change the library's name.
    public void setName(String name) {
        this.name = name;
    }

    // GEtter: return whether the library is open.
    public boolean isOpen() {
        return this.isOpen;
    }

    // Settter: change library's open/closed status.
    public void setOpen(boolean open) {
        this.isOpen = open;
    }

    // getter: return daily fine rate.
    public double getFinePerDay() {
        return this.finePerDay;
    }

    // SEtter with validation: reject a negative daily fine rate.
    public void setFinePerDay(double finePerDay) {
        if (finePerDay >= 0) { // Check that the rate is zero or positive.
            this.finePerDay = finePerDay; // Valid rate: store it in this Library object.
        } else {
            // Invalid rate: leave the old value unchanged and print an error.
            System.out.println("Fine per day cannot be negative.");
        }
    }

    // Metode Kalkulasi: caller supplies number of days the book is late.
    public double calculateFine(int daysLate) {
        if (daysLate <= 0) { // If there no late days, there is no fine.
            return 0.0; // Return immediately; multiplication below is skipped.
        }
        // For positive late days, multiply days by this library's daily rate.
        return daysLate * this.finePerDay;
    }

    // Switch library between open or closed>
    public void toggleOpen() {
        this.isOpen = !this.isOpen; // ! flips the value: true becomes false, false becomes true.
        // if isOpen is true print "open."; otherwise print "closed."
        System.out.println(this.name + " is now " + (this.isOpen ? "open." : "closed."));
    }
}
