import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    private String accountHolderName;
    private double accountBalance;

    public Account(String accountHolderName, double accountBalance) {
        this.accountHolderName = accountHolderName;
        this.accountBalance = accountBalance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > accountBalance) {
            throw new InsufficientBalanceException(
                "Insufficient balance!"
            );
        } else {
            accountBalance = accountBalance - amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Withdrawn Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + accountBalance);
        }
    }
}

public class ATMWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account("Rohan", 10000);

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        try {
            account.withdraw(amount);
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}