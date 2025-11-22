import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class BankDriver {
	
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        try {
	            System.out.println("=== Create Bank Account ===");
	            System.out.print("Enter Account Holder Name: ");
	            String name = sc.nextLine();

	            long accNo = 0;
	            while (true) {
	                System.out.print("Enter Account Number (digits only): ");
	                try {
	                    accNo = Long.parseLong(sc.nextLine().trim());
	                    break;
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid account number. Try again.");
	                }
	            }

	            BigDecimal bal = BigDecimal.ZERO;
	            while (true) {
	                System.out.print("Enter Initial Balance: ");
	                String balInput = sc.nextLine().trim();
	                try {
	                    bal = new BigDecimal(balInput).setScale(2, RoundingMode.HALF_EVEN);
	                    if (bal.compareTo(BigDecimal.ZERO) < 0) {
	                        System.out.println("Balance cannot be negative.");
	                    } else {
	                        break;
	                    }
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid amount. Try again (e.g. 1000.00).");
	                }
	            }

	            BankAccount account = new BankAccount(name, accNo, bal);

	            while (true) {
	                System.out.println("\n=== Bank Menu ===");
	                System.out.println("1. Deposit Money");
	                System.out.println("2. Withdraw Money");
	                System.out.println("3. Check Balance");
	                System.out.println("4. View Account Details");
	                System.out.println("5. Exit");
	                System.out.print("Enter your choice: ");

	                String choiceLine = sc.nextLine().trim();
	                int choice;
	                try {
	                    choice = Integer.parseInt(choiceLine);
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid Choice! Enter a number 1-5.");
	                    continue;
	                }

	                switch (choice) {
	                    case 1:
	                        System.out.print("Enter Amount to Deposit: ");
	                        try {
	                            BigDecimal dep = new BigDecimal(sc.nextLine().trim());
	                            account.deposit(dep);
	                        } catch (NumberFormatException e) {
	                            System.out.println("Invalid amount!");
	                        }
	                        break;

	                    case 2:
	                        System.out.print("Enter Amount to Withdraw: ");
	                        try {
	                            BigDecimal w = new BigDecimal(sc.nextLine().trim());
	                            account.withdraw(w);
	                        } catch (NumberFormatException e) {
	                            System.out.println("Invalid amount!");
	                        }
	                        break;

	                    case 3:
	                        account.checkBalance();
	                        break;

	                    case 4:
	                        System.out.println(account);
	                        break;

	                    case 5:
	                        System.out.println("Thank you! Exiting...");
	                        sc.close();
	                        return;

	                    default:
	                        System.out.println("Invalid Choice!");
	                }
	            }
	        } finally {
	            if (sc != null) {
	                // if not already closed by exit
	                try { sc.close(); } catch (IllegalStateException ignored) {}
	            }
	        }
	    }
	}


