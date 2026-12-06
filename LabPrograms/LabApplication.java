import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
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

    Account(String accountNumber, String name,
            String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
    }

    String toCsv() {
        return accountNumber + "," + name + "," + accountType + ","
                + String.format(Locale.US, "%.2f", balance);
    }

    void updateBalance(double interestRate,
                       double penaltyRate,
                       double minimumBalance) {
        if (balance < minimumBalance) {
            balance -= balance * penaltyRate / 100;
        } else {
            balance += balance * interestRate / 100;
        }
    }

    void display() {
        System.out.printf(
            "Account Number: %s, Name: %s, Type: %s, Balance: %.2f%n",
            accountNumber, name, accountType, balance
        );
    }
}

public class LabApplication {

    static final String INPUT_FILE = "bankapplication.csv"; // only read, never changed
    static final String DATA_FILE = "flatfile.csv";         // all CRUD changes go here
    static final String TEMP_FILE = "flatfile.tmp";         // temporary file used while saving

    static final double INTEREST_RATE = 5.0;
    static final double PENALTY_RATE = 2.0;
    static final double MINIMUM_BALANCE = 1000.0;

    static Account[] accounts = new Account[100];
    static int count = 0;
    static String header = "accountnumber,name,acctype,balance";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        if (!startUp()) {
            return;
        }

        String choice;
        do {
            System.out.println("\nBANK APPLICATION SYSTEM");
            System.out.println("1. Open a new account");
            System.out.println("2. Display all accounts");
            System.out.println("3. Search for an account");
            System.out.println("4. Update an account");
            System.out.println("5. Delete an account");
            System.out.println("6. Apply interest / penalty to an account");
            System.out.println("7. Exit");
            choice = ask("Enter your choice: ");

            switch (choice) {
                case "1": createAccount(); break;
                case "2": displayAll(); break;
                case "3": searchAccount(); break;
                case "4": updateAccount(); break;
                case "5": deleteAccount(); break;
                case "6": applyInterest(); break;
                case "7": System.out.println("Exiting the application."); break;
                default:  System.out.println("Invalid choice. Please try again.");
            }
        } while (!choice.equals("7"));
    }

    // ---------- File handling ----------

    // First run: build flatfile.csv from the input file.
    // Later runs: continue with the existing flatfile.csv.
    static boolean startUp() {
        if (new File(DATA_FILE).exists()) {
            return load(DATA_FILE);
        }
        if (!load(INPUT_FILE)) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            accounts[i].updateBalance(INTEREST_RATE, PENALTY_RATE, MINIMUM_BALANCE);
        }
        return save();
    }

    // Read a CSV file into the array
    static boolean load(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine();
            if (line != null) {
                header = line;
            }
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(",", -1);
                if (p.length != 4 || count == accounts.length) {
                    // Stop here, otherwise saving later would lose this row
                    System.out.println("Cannot load row: " + line);
                    return false;
                }
                accounts[count++] = new Account(p[0].trim(), p[1].trim(),
                        p[2].trim(), Double.parseDouble(p[3].trim()));
            }
            System.out.println(count + " accounts loaded from " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid balance in " + fileName + ": " + e.getMessage());
        }
        return false;
    }
    // Write the whole array to a temporary file, then replace flatfile.csv
    static boolean save() {
        try {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(TEMP_FILE))) {
                writer.write(header);
                writer.newLine();
                for (int i = 0; i < count; i++) {
                    writer.write(accounts[i].toCsv());
                    writer.newLine();
                }
            }
            File tempFile = new File(TEMP_FILE);
            File dataFile = new File(DATA_FILE);
            if (dataFile.exists()) {
                dataFile.delete();
            }
            tempFile.renameTo(dataFile);
            System.out.println("Saved to " + DATA_FILE);
            return true;
        } catch (IOException e) {
            System.out.println("NOT saved. Close " + DATA_FILE
                    + " if it is open in Excel. Error: " + e.getMessage());
            return false;
        }
    }

    // ---------- CRUD operations ----------

    // CREATE
    static void createAccount() {
        if (count == accounts.length) {
            System.out.println("Account list is full.");
            return;
        }
        String number = askText("Enter account number: ");
        if (find(number) != -1) {
            System.out.println("This account number already exists.");
            return;
        }
        String name = askText("Enter name: ");
        String type = askText("Enter account type: ");
        double balance = askAmount("Enter balance: ");

        accounts[count++] = new Account(number, name, type, balance);
        save();
    }

    // READ (all)
    static void displayAll() {
        if (count == 0) {
            System.out.println("No accounts found.");
        }
        for (int i = 0; i < count; i++) {
            accounts[i].display();
        }
    }

    // READ (one)
    static void searchAccount() {
        int i = find(ask("Enter account number to search: "));
        if (i == -1) {
            System.out.println("Account not found.");
        } else {
            accounts[i].display();
        }
    }

    // UPDATE
    static void updateAccount() {
        int i = find(ask("Enter account number to update: "));
        if (i == -1) {
            System.out.println("Account not found.");
            return;
        }
        accounts[i].display();
        System.out.println("1. Name   2. Account type   3. Balance");
        switch (ask("What do you want to change? ")) {
            case "1": accounts[i].name = askText("Enter new name: "); break;
            case "2": accounts[i].accountType = askText("Enter new account type: "); break;
            case "3": accounts[i].balance = askAmount("Enter new balance: "); break;
            default:
                System.out.println("Invalid choice. Nothing changed.");
                return;
        }
        save();
    }

    // DELETE
    static void deleteAccount() {
        int i = find(ask("Enter account number to delete: "));
        if (i == -1) {
            System.out.println("Account not found.");
            return;
        }
        // Shift the later accounts one place to the left
        for (int j = i; j < count - 1; j++) {
            accounts[j] = accounts[j + 1];
        }
        accounts[--count] = null;
        System.out.println("Account deleted.");
        save();
    }

    static void applyInterest() {
        int i = find(ask("Enter account number: "));
        if (i == -1) {
            System.out.println("Account not found.");
            return;
        }
        accounts[i].updateBalance(INTEREST_RATE, PENALTY_RATE, MINIMUM_BALANCE);
        accounts[i].display();
        save();
    }

    // ---------- Helper methods ----------

    // Returns the position of the account in the array, or -1
    static int find(String number) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].accountNumber.equals(number)) {
                return i;
            }
        }
        return -1;
    }

    static String ask(String message) {
        System.out.print(message);
        if (!sc.hasNextLine()) {
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    // Text must not be empty or contain a comma (a comma would break the CSV)
    static String askText(String message) {
        while (true) {
            String value = ask(message);
            if (!value.isEmpty() && !value.contains(",")) {
                return value;
            }
            System.out.println("Value cannot be empty or contain a comma.");
        }
    }

    static double askAmount(String message) {
        while (true) {
            try {
                double value = Double.parseDouble(ask(message));
                if (value >= 0 && Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Enter a valid amount (0 or more).");
        }
    }
}