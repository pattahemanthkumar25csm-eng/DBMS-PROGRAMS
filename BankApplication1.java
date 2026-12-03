import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
class Account {
    String accountNumber;
    String name;
    String accountType;
    double balance;
    Account(String accountNumber, String name, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
    }
    String toCsv() {
        return accountNumber + "," + name + "," + accountType + ","
                + String.format(Locale.US, "%.2f", balance);
    }
    void display() {
        System.out.printf("Account Number: %s, Name: %s, Type: %s, Balance: %.2f%n",
                accountNumber, name, accountType, balance);
    }
    void updateBalance(double interestRate, double penaltyRate, double minimumBalance) {
        if (balance < minimumBalance) {
            double penalty = balance * (penaltyRate / 100);
            balance -= penalty;
        } else {
            double interest = balance * (interestRate / 100);
            balance += interest;
        }
    }

}
public class BankApplication1 {
public static void main(String[] args) {
    String inputFile = "bankapplication.csv";
        String outputFile = "updated_bankapplication.csv";
        double minimumBalance = 1500.0;
        double interestRate = 5.0;
        double penaltyRate = 10.0;
Scanner scanner = new Scanner(System.in);
Account[] accounts = new Account[100]; 
int accountIndex = 0; // Initialize account index
int choice;
do {
    System.out.println("bank application system :");
    System.out.println("1. open a new account");
    System.out.println("2. display all accounts");
    System.out.println("3. search for an account");
    System.out.println("4. update an account");
    System.out.println("5. delete an account");
    System.out.println("6. exit");
    System.out.print("enter your choice: ");
    choice = scanner.nextInt();
    scanner.nextLine(); // consume the newline character
switch (choice) {

    case 1: {
        // Open a new account
        if (accountIndex >= accounts.length) {
            System.out.println("Account storage is full!");
            break;
        }

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        boolean exists = false;
        for (int i = 0; i < accountIndex; i++) {
            if (accounts[i].accountNumber.equals(accountNumber)) {
                exists = true;
                break;
            }
        }

        if (exists) {
            System.out.println("Account number already exists!");
            break;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter account type: ");
        String accountType = scanner.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = Double.parseDouble(scanner.nextLine());

        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            break;
        }

        accounts[accountIndex] = new Account(
                accountNumber, name, accountType, balance);

        accountIndex++;
        System.out.println("Account created successfully!");
        break;
    }

    case 2: {
        // Display all accounts
        if (accountIndex == 0) {
            System.out.println("No accounts available.");
        } else {
            for (int i = 0; i < accountIndex; i++) {
                accounts[i].display();
            }
        }
        break;
    }

    case 3: {
        // Search account
        System.out.print("Enter account number to search: ");
        String searchAccountNumber = scanner.nextLine();

        boolean found = false;

        for (int i = 0; i < accountIndex; i++) {
            if (accounts[i].accountNumber.equals(searchAccountNumber)) {
                accounts[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
        break;
    }

    case 4: {
        // Update balance with interest or penalty
        System.out.print("Enter account number to update: ");
        String updateNumber = scanner.nextLine();

        boolean found = false;

        for (int i = 0; i < accountIndex; i++) {
            if (accounts[i].accountNumber.equals(updateNumber)) {
                accounts[i].updateBalance(
                        interestRate, penaltyRate, minimumBalance);
                System.out.println("Balance updated successfully!");
                accounts[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
        break;
    }

    case 5: {
        // Delete account and shift remaining accounts
        System.out.print("Enter account number to delete: ");
        String deleteNumber = scanner.nextLine();

        int index = -1;

        for (int i = 0; i < accountIndex; i++) {
            if (accounts[i].accountNumber.equals(deleteNumber)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Account not found.");
        } else {
            for (int i = index; i < accountIndex - 1; i++) {
                accounts[i] = accounts[i + 1];
            }

            accounts[accountIndex - 1] = null;
            accountIndex--;

            System.out.println("Account deleted successfully!");
        }
        break;
    }

    case 6:
        System.out.println("Exiting the application.");
        break;

    default:
        System.out.println("Invalid choice. Please try again.");
}

} while(choice != 6);

    // Write updated accounts to output file
    
    
}
}

