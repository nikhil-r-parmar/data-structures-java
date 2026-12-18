
import com.bank.BankAccount;

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);
        acc.deposit(500);
        
        System.out.println("Balance: " + acc.getBalance());
    }
}
