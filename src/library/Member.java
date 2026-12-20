package library;

public class Member {
    // These private fields store information belonging to each member.
    private String name;
    private int memberId;
    private double fineBalance;

    // DEFAULT CONSTRUCTOR: runs when another class writes new Member().
    public Member() {
        this.name = "Unknown"; // Set the default member name.
        this.memberId = 0; // Set the default member ID.
        this.fineBalance = 0.0; // A new default member starts with no unpaid fine.
    }

    // PARAMETERIZED CONSTRUCTOR: runs when name, ID, and balance are supplied.
    public Member(String name, int memberId, double fineBalance) {
        this.name = name; // Store the supplied name in this object.
        this.memberId = memberId; // Store the supplied ID in this object.
        setFineBalance(fineBalance); // Use the setter so the starting balance is validated.
    }

    // GETTER: return this member's name to the caller.
    public String getName() {
        return this.name;
    }

    // SETTER: replace this member's name with the supplied value.
    public void setName(String name) {
        this.name = name;
    }

    // GETTER: return this member's ID.
    public int getMemberId() {
        return this.memberId;
    }

    // SETTER: replace this member's ID with the supplied value.
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    // GETTER: return the member's current fine balance.
    public double getFineBalance() {
        return this.fineBalance;
    }

    // SETTER WITH VALIDATION: only a zero or positive fine balance is accepted.
    public void setFineBalance(double fineBalance) {
        if (fineBalance >= 0) { // Check that the supplied amount is not negative.
            this.fineBalance = fineBalance; // Valid amount: save it in this member object.
        } else {
            // Invalid amount: leave the existing balance unchanged and show an error.
            System.out.println("Fine balance cannot be negative.");
        }
    }

    // CHECK METHOD: tell the caller whether this member owes any money.
    public boolean hasFines() {
        return this.fineBalance > 0; // true if balance is above zero; otherwise false.
    }

    // PAYMENT ACTION: runs when another class calls member.payFine(amount).
    public void payFine(double amount) {
        // && means BOTH conditions must pass: amount is positive and not above the balance.
        if (amount > 0 && amount <= this.fineBalance) {
            this.fineBalance -= amount; // Subtract the payment from the amount owed.
            // Print the member's name, payment amount, and balance remaining.
            System.out.println(this.name + " paid " + amount + ". Remaining: " + this.fineBalance);
        } else {
            // This branch runs for zero, negative, or too-large payment amounts.
            System.out.println("Invalid payment amount.");
        }
    }
}
