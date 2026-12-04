import java.io.BufferedReader;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;
import java.util.Scanner;

class Account {
     String accountNumber;
     String name;
     String accountType;
     double balance;
    public Account(String accountNumber, String name, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
    }
    String tocsv() {
        return accountNumber + "," + name + "," + accountType + "," + balance;
    }
    void display() {
        System.out.println("Account Number: " + accountNumber +","+ "Name: " + name +","+ "Account Type: " + accountType +","+ "Balance: " + balance);
}
void updateBalance(double amount) {
        balance += amount;
    }
    void updatecalculate() {
        double minbalance = 1500.0;
        double interestrate = 5.0;
        double penaltyrate = 10.0;
        if (balance < minbalance) {
            double penalty = balance * penaltyrate/100;
            balance -= penalty;
        } else {
            balance += balance * interestrate/100;
        }
    }
}
public class LabProgram1 {
    public static void main(String[] args) throws IOException {
         String inputFile = "accounts.csv";
        String outputFile = "updated_flatfile.csv";
        double minimumBalance = 1500.0;
        double interestRate = 5.0;
        double penaltyRate = 10.0;
        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));

            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))
        ) {
            String line;
            // Read and preserve the CSV header
            String header = reader.readLine();
            if (header != null) {
                writer.write(header + ",interest,penalty,updatedBalance");
                writer.newLine();
            }
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",", -1);
                if (data.length != 4) {
                    System.out.println(
                        "Invalid CSV record: " + line);
                    continue;
                }
                String accountNumber = data[0].trim();
                String name = data[1].trim();
                String accountType = data[2].trim();
                double balance;
                try {
                    balance = Double.parseDouble(data[3].trim());
                    if (!Double.isFinite(balance) || balance < 0) {
                        System.out.println(
                            "Invalid balance: " + line);
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println(
                        "Invalid balance: " + line);
                    continue;
                }
                double interest = 0.0;
                double penalty = 0.0;
                double updatedBalance = balance;
                System.out.println("\nAccount Number: "+ accountNumber);
                System.out.println("Name: " + name);
                System.out.println("Account Type: " + accountType);
                System.out.printf("Old Balance: %.2f%n", balance);
                // Write updated details to output CSV
                writer.write( accountNumber + "," + name + ","+ accountType + "," + String.format(java.util.Locale.US, "%.2f", balance)
            );
                writer.newLine();
            }
            System.out.println(
                "\nAccounts processing completed.");
            System.out.println(
                "Updated data written to " + outputFile);
        } catch (IOException e) {
            System.out.println(
                "Error processing accounts: "
                + e.getMessage());
    }
/* 
Account[] a = new Account[25];
Scanner s = new Scanner(System.in);
int choice;
do{
    System.out.println("Bank management system");
    System.out.println("1. create  an new Account");
    System.out.println("2. display all Accounts");
    System.out.println("3. search an account");
    System.out.print("4.calculate interest and penalty");
    System.out.print("5. delete an account");
    System.out.println("6. exit");
    System.out.print("Enter your choice: ");
    choice = s.nextInt();

switch(choice){
    
    case 1:
        System.out.print("Enter account number: ");
        String accountNumber = s.next();
        System.out.print("Enter name: ");
        String name = s.next();
        System.out.print("Enter account type: ");
        String accountType = s.next();
        System.out.print("Enter initial balance: ");
        double balance = s.nextDouble();
        a[0] = new Account(accountNumber, name, accountType, balance);
        System.out.println("Account created successfully.");
        break;
    case 2:
        for (Account account : a) {
            if (account != null) {
                account.display();
            }
        }
        break;
    case 3:
        System.out.print("Enter account number to search: ");
        String searchAccountNumber = s.next();
        boolean found = false;
        for (Account account : a) {
            if (account != null && account.accountNumber.equals(searchAccountNumber)) {
                account.display();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Account not found.");
        }
        break;
    case 4:
        for (Account account : a) {
            if (account != null) {
                account.updatecalculate();
            }
        }
        System.out.println("Interest and penalty calculated for all accounts.");
        break;
        case 5:
        System.out.print("Enter account number to delete: ");
        String deleteAccountNumber = s.next();
        boolean deleted = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != null && a[i].accountNumber.equals(deleteAccountNumber)) {
                a[i] = null;
                System.out.println("Account deleted successfully.");
                deleted = true;
                break;
            }
        }
        if (!deleted) {
            System.out.println("Account not found.");
        }
        case 6:
        System.out.println("Exiting...");
        default:
        System.out.println("Invalid choice. Please try again.");
    }
}while(choice != 6);
*/
}
}