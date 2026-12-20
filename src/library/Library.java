package library;

public class Library {
    private String name;
    private boolean isOpen;
    private double finePerDay;

    public Library() {
        this.name = "City Library";
        this.isOpen = true;
        this.finePerDay = 0.5;
    }

    public Library(String name, boolean isOpen, double finePerDay) {
        this.name = name;
        this.isOpen = isOpen;
        setFinePerDay(finePerDay);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void setOpen(boolean open) {
        this.isOpen = open;
    }

    public double getFinePerDay() {
        return this.finePerDay;
    }

    public void setFinePerDay(double finePerDay) {
        if (finePerDay >= 0) {
            this.finePerDay = finePerDay;
        } else {
            System.out.println("Fine per day cannot be negative.");
        }
    }

    public double calculateFine(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * this.finePerDay;
    }

    public void toggleOpen() {
        this.isOpen = !this.isOpen;
        System.out.println(this.name + " is now " + (this.isOpen ? "open." : "closed."));
    }
}