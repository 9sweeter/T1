package library;

public class Library {
    // These private fields store information about this library.
    private String name;
    private boolean isOpen;
    private double finePerDay;

    // DEFAULT CONSTRUCTOR: runs when another class writes new Library().
    public Library() {
        this.name = "City Library"; // Set the default library name.
        this.isOpen = true; // The default library starts open.
        this.finePerDay = 0.5; // Set the default fine rate per late day.
    }

    // PARAMETERIZED CONSTRUCTOR: runs when library details are supplied.
    public Library(String name, boolean isOpen, double finePerDay) {
        this.name = name; // Store the supplied library name.
        this.isOpen = isOpen; // Store the supplied opening status.
        setFinePerDay(finePerDay); // Validate the supplied fine rate before saving it.
    }

    // GETTER: return the library's name.
    public String getName() {
        return this.name;
    }

    // SETTER: change the library's name.
    public void setName(String name) {
        this.name = name;
    }

    // GETTER: return whether the library is open.
    public boolean isOpen() {
        return this.isOpen;
    }

    // SETTER: change the library's open/closed status.
    public void setOpen(boolean open) {
        this.isOpen = open;
    }

    // GETTER: return the daily fine rate.
    public double getFinePerDay() {
        return this.finePerDay;
    }

    // SETTER WITH VALIDATION: reject a negative daily fine rate.
    public void setFinePerDay(double finePerDay) {
        if (finePerDay >= 0) { // Check that the rate is zero or positive.
            this.finePerDay = finePerDay; // Valid rate: store it in this Library object.
        } else {
            // Invalid rate: leave the old value unchanged and print an error.
            System.out.println("Fine per day cannot be negative.");
        }
    }

    // CALCULATION METHOD: caller supplies the number of days the book is late.
    public double calculateFine(int daysLate) {
        if (daysLate <= 0) { // If there are no late days, there is no fine.
            return 0.0; // Return immediately; the multiplication below is skipped.
        }
        // For a positive number of late days, multiply days by this library's daily rate.
        return daysLate * this.finePerDay;
    }

    // TOGGLE ACTION: switch the current library status from open to closed or vice versa.
    public void toggleOpen() {
        this.isOpen = !this.isOpen; // ! reverses the boolean: true becomes false, false becomes true.
        // Ternary operator: if isOpen is true print "open."; otherwise print "closed."
        System.out.println(this.name + " is now " + (this.isOpen ? "open." : "closed."));
    }
}
