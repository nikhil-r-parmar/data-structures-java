

// The following program contains multiple errors.
// Your task: Fix them without changing the intended behaviour.

class Account {
    private int balance;

    Account(int balance) {
        this.balance = balance;
    }

    public void displayBalance() {
        System.out.println("Balance: " + balance);
    }

    public int calculateInterest() {
        return 100;
    }
}

class SavingsAccount extends Account {
    private int interest;

    SavingsAccount(int balance, int interest) {
        super(balance);
        this.interest = interest;
    }

    @Override
    public int calculateInterest() {
        return interest;
    }

    public void displayBalance() {
        super.displayBalance();
        System.out.println("Interest: " + calculateInterest());
    }
}

public class SuperDebug {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount(5000, 250);
        account.displayBalance();
    }
}