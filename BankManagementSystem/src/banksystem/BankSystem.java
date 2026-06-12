package banksystem;
import java.util.Scanner;

class BankAccount {

    String name;
    int accountNumber;
    double balance;
    int pin;
    String transactionHistory = "";

    // Create Account
    void createAccount(String n, int accNo, double bal, int p) {
        name = n;
        accountNumber = accNo;
        balance = bal;
        pin=p;

        System.out.println("Account Created Successfully!");
    }

    // Deposit Money
    void deposit(double amount) {

        balance = balance + amount;

        transactionHistory =
                transactionHistory +
                "\nDeposited: " + amount;

        System.out.println("Amount Deposited Successfully!");
    }
    // Withdraw Money
    void withdraw(double amount) {

        if (amount > balance) {

            System.out.println("Insufficient Balance!");

        } else {

            balance = balance - amount;

            transactionHistory =
                    transactionHistory +
                    "\nWithdrawn: " + amount;

            System.out.println("Withdrawal Successful!");
        }
    }

    // Display Balance
    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Account Details
    void displayAccount() {
        System.out.println("Account Holder Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
void showTransactionHistory() {

    System.out.println("===== TRANSACTION HISTORY =====");

    System.out.println(transactionHistory);
}
}
public class BankSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount acc = new BankAccount();

        int choice;

        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Details");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    
                    System.out.print("Set 4 Digit PIN: ");
                    int pin = sc.nextInt();

                    acc.createAccount(name, accNo, bal, pin);

                    break;

                case 2:

                    System.out.print("Enter PIN: ");
                    int depositPin = sc.nextInt();

                    if (depositPin == acc.pin) {

                        System.out.print("Enter Deposit Amount: ");
                        double depositAmount = sc.nextDouble();

                        acc.deposit(depositAmount);

                    } else {

                        System.out.println("Incorrect PIN!");
                    }

                    break;

                case 3:

                    System.out.print("Enter PIN: ");
                    int withdrawPin = sc.nextInt();

                    if (withdrawPin == acc.pin) {

                        System.out.print("Enter Withdraw Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        acc.withdraw(withdrawAmount);

                    } else {

                        System.out.println("Incorrect PIN!");
                    }

                    break;

                case 4:

                    System.out.print("Enter PIN: ");
                    int balancePin = sc.nextInt();

                    if (balancePin == acc.pin) {

                        acc.displayBalance();

                    } else {

                        System.out.println("Incorrect PIN!");
                    }

                    break;

                case 5:

                    acc.displayAccount();

                    break;
                case 6:

                    System.out.print("Enter PIN: ");
                    int historyPin = sc.nextInt();

                    if (historyPin == acc.pin) {

                        acc.showTransactionHistory();

                    } else {

                        System.out.println("Incorrect PIN!");
                    }

                    break;

                case 7:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
