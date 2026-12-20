package library;

public class Member {
    // Member details
    private String name;
    private int memberId;
    private double fineBalance;

    // Runs when I create a member without details
    public Member() {
        this.name = "Unknown"; // Set the default name
        this.memberId = 0; // Set the default ID
        this.fineBalance = 0.0; // Start with no fine
    }

    // Runs when I create a member with details
    public Member(String name, int memberId, double fineBalance) {
        this.name = name; // Save the name
        this.memberId = memberId; // Save the ID
        setFineBalance(fineBalance); // Check the fine amount
    }

    // Get the name
    public String getName() {
        return this.name;
    }

    // Change the name
    public void setName(String name) {
        this.name = name;
    }

    // Get the member ID
    public int getMemberId() {
        return this.memberId;
    }

    // Change the member ID
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    // Get the fine balance
    public double getFineBalance() {
        return this.fineBalance;
    }

    // Check that the fine is not negative
    public void setFineBalance(double fineBalance) {
        if (fineBalance >= 0) { // Check the amount
            this.fineBalance = fineBalance; // Save the amount if it is okay
        } else {
            // Show an error if it is not okay
            System.out.println("Fine balance cannot be negative.");
        }
    }

    // Check if the member owes money
    public boolean hasFines() {
        return this.fineBalance > 0; // True if the balance is above zero
    }

    // Pay some of the fine
    public void payFine(double amount) {
        // Both checks need to pass
        if (amount > 0 && amount <= this.fineBalance) {
            this.fineBalance -= amount; // Take the payment off the balance
            // Show the payment and what is left
            System.out.println(this.name + " paid " + amount + ". Remaining: " + this.fineBalance);
        } else {
            // The payment is not valid
            System.out.println("Invalid payment amount.");
        }
    }
}
