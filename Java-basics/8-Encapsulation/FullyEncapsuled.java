
// Now combine private fields, getters, setters, and validation into one class.

class Account {
    private int accountNumber = 1001;
    private int balance = 5000;

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }


    public void setBalance(int newBalance) {
        if(newBalance >= 0) {
            balance = newBalance;
        } else {
            System.out.println("Invalid Balance");
        }
    }
}

public class FullyEncapsuled {
    public static void main(String[] args) {
        Account acc = new Account();

        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Balance: " + acc.getBalance());

        acc.setBalance(8000);
        System.out.println("Updated Balance: " + acc.getBalance());

        acc.setBalance(-500);
        System.out.println("Final Balance: " + acc.getBalance());

    }
}
