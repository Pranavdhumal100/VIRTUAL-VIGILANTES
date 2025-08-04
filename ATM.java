import java.util.Scanner;

class Account {
    private String accountNumber; 
    private String pin;           
    private double balance;      

    public Account(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean verifyPin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful! New balance: " + balance);
        } else {
            System.out.println("Invalid amount. Deposit failed.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal successful! New balance: " + balance);
            } else {
                System.out.println("Insufficient balance. Withdrawal failed.");
            }
        } else {
            System.out.println("Invalid amount. Withdrawal failed.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

// Main ATM class
public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        // Create two sample accounts
        Account[] accounts = {
            new Account("12345", "1111", 5000.0),
            new Account("67890", "2222", 10000.0)
        };

        System.out.println("Welcome to the ATM!");

        // Step 1: Ask user to enter account number
        System.out.print("Enter your account number: ");
        String enteredAccountNumber = scanner.nextLine();

        // Step 2: Find the account
        Account userAccount = null;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(enteredAccountNumber)) {
                userAccount = acc;
                break;
            }
        }

        // If account is not found, exit the program
        if (userAccount == null) {
            System.out.println("Account not found. Exiting.");
            scanner.close();
            return;
        }

        // Step 3: Ask user to enter PIN
        System.out.print("Enter your PIN: ");
        String enteredPin = scanner.nextLine();

        // Verify if the PIN is correct
        if (!userAccount.verifyPin(enteredPin)) {
            System.out.println("Invalid PIN. Exiting.");
            scanner.close();
            return;
        }

        // Step 4: Show menu until user chooses to exit
        int choice;
        do {
            System.out.println("\n----- ATM Menu -----");
            System.out.println("1. Balance Inquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdrawal");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt(); // Read user's choice

            switch (choice) {
                case 1:
                    System.out.println("Your current balance: " + userAccount.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    userAccount.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    userAccount.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4); // Repeat until user chooses to exit

        scanner.close();
    }
}
