
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private long accountNumber;
    private BigDecimal balance;

    public BankAccount(String accountHolder, long accountNumber, BigDecimal balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance.setScale(2, RoundingMode.HALF_EVEN);
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount).setScale(2, RoundingMode.HALF_EVEN);
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid Amount!");
        } else if (amount.compareTo(balance) > 0) {
            System.out.println("Insufficient Balance!");
        } else {
            balance = balance.subtract(amount).setScale(2, RoundingMode.HALF_EVEN);
            System.out.println("Amount Withdrawn Successfully!");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + format(balance));
    }

    private String format(BigDecimal amt) {
        // ensures two decimal places
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return df.format(amt);
    }

    @Override
    public String toString() {
        return "Account Holder: " + accountHolder +
               "\nAccount Number: " + accountNumber +
               "\nBalance: " + format(balance);
    }
}



