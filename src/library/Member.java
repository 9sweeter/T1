package library;

public class Member {
    private String name;
    private int memberId;
    private double fineBalance;

    public Member() {
        this.name = "Unknown";
        this.memberId = 0;
        this.fineBalance = 0.0;
    }

    public Member(String name, int memberId, double fineBalance) {
        this.name = name;
        this.memberId = memberId;
        setFineBalance(fineBalance);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public double getFineBalance() {
        return this.fineBalance;
    }

    public void setFineBalance(double fineBalance) {
        if (fineBalance >= 0) {
            this.fineBalance = fineBalance;
        } else {
            System.out.println("Fine balance cannot be negative.");
        }
    }

    public boolean hasFines() {
        return this.fineBalance > 0;
    }

    public void payFine(double amount) {
        if (amount > 0 && amount <= this.fineBalance) {
            this.fineBalance -= amount;
            System.out.println(this.name + " paid " + amount + ". Remaining: " + this.fineBalance);
        } else {
            System.out.println("Invalid payment amount.");
        }
    }
}