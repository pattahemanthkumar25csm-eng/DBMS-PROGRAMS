
import java.util.Scanner;
// Customer class to hold customer details
class Customer {
    int accountnumber;
    String name;
    String accounttype;
    double balance;

    // Constructor
    Customer(int accountnumber, String name,
             String accounttype, double balance) {
        this.accountnumber = accountnumber;
        this.name = name;
        this.accounttype = accounttype;
        this.balance = balance;
    }

    // Display customer details
    void display() {
        System.out.println(accountnumber + ", " + name + ", "
                + accounttype + ", " + balance);
    }
}

public class BankLab {
    public static void main(String[] args) {
// Create a Scanner object for user input
        Scanner sc = new Scanner(System.in);
// Create an array to hold customers and a count of current customers
        Customer[] customers = new Customer[9];
        int count = 5;

        // Initial five customers
        customers[0] = new Customer(12345, "John Doe", "Savings", 1000.50);
        customers[1] = new Customer(67890, "Jane Smith", "Checking", 2000.75);
        customers[2] = new Customer(54321, "Bob Johnson", "Savings", 1500.25);
        customers[3] = new Customer(98765, "Alice Brown", "Checking", 2500.00);
        customers[4] = new Customer(24680, "Charlie Davis", "Savings", 3000.10);

        int choice;
// Main loop for the bank application
        do {
            System.out.println("\n===== Welcome to the Bank =====");
            System.out.println("1. Display all customers");
            System.out.println("2. Open new account");
            System.out.println("3. Search customer");
            System.out.println("4. Deposit to account");
            System.out.println("5. Withdraw from account");
            System.out.println("6. Display all customers");
            System.out.println("7. Delete an account");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
// Handle user choices
                case 1:
                // Display all customers
                    if (count == 0) {
                        System.out.println("No customers to display.");
                        break;
                    }
                    System.out.println("\nAccount No, Name, Type, Balance");
                    for (int i = 0; i < count; i++) {
                        customers[i].display();
                    }
                    break;
// Handle opening a new account
                case 2:
                    if (count == customers.length) {
                        System.out.println("Maximum number of customers reached.");
                        break;
                    }
// Prompt for account number and check for duplicates
                    System.out.print("Enter account number: ");
                    int newAccount = sc.nextInt();
                    boolean duplicate = false;
// Check for duplicate account numbers
                    for (int i = 0; i < count; i++) {
                        if (customers[i].accountnumber == newAccount) {
                            duplicate = true;
                            break;
                        }
                    }
// Handle duplicate account number case
                    if (duplicate) {
                        System.out.println("Account number already exists.");
                        break;
                    }
// Consume the newline character left by nextInt()
                    sc.nextLine(); // Consume newline
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter account type: ");
                    String type = sc.nextLine();
                    System.out.print("Enter initial balance: ");
                    double initialBalance = sc.nextDouble();
                    if (initialBalance < 0) {
                        System.out.println("Balance cannot be negative.");
                        break;
                    }
// Create a new customer and add to the array
                    customers[count] = new Customer(
                            newAccount, name, type, initialBalance);
                    count++;
                    System.out.println("New account created successfully.");
                    break;
                case 3:
                    System.out.print("Enter account number to search: ");
                    int searchAccount = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (customers[i].accountnumber == searchAccount) {
                            System.out.println("Customer found:");
                            customers[i].display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Customer not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter account number to deposit: ");
                    int depositAccount = sc.nextInt();
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (customers[i].accountnumber == depositAccount) {
                            System.out.print("Enter amount to deposit: ");
                            double amount = sc.nextDouble();
                            sc.nextLine(); // Consume newline
                            if (amount <= 0) {
                                System.out.println(
                                        "Deposit amount must be positive.");
                            } else {
                                customers[i].balance += amount;
                                System.out.println("Deposit successful.");
                                System.out.println("New balance: "
                                        + customers[i].balance);
                            }
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Customer not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter account number to withdraw: ");
                    int withdrawAccount = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    // Check if the account exists and perform withdrawal
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (customers[i].accountnumber == withdrawAccount) {
                            System.out.print("Enter amount to withdraw: ");
                            double amount = sc.nextDouble();
                            sc.nextLine(); // Consume newline
                            if (amount <= 0) {
                                System.out.println(
                                        "Withdrawal amount must be positive.");
                            } else if (customers[i].balance >= amount) {
                                customers[i].balance -= amount;
                                System.out.println("Withdrawal successful.");
                                System.out.println("New balance: "
                                        + customers[i].balance);
                            } else {
                                System.out.println("Insufficient balance.");
                            }
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Customer not found.");
                    }
                    break;
                case 7:
                    System.out.print("Enter account number to delete: ");
                    int deleteAccount = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (customers[i].accountnumber == deleteAccount) {
                            // Shift remaining customers to the left
                            for (int j = i; j < count - 1; j++) {
                                customers[j] = customers[j + 1];
                            }
                            count--;
                            customers[count] = null;
                            System.out.println("Account deleted successfully.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Customer not found.");
                    }
                    break;
                case 8:
                    System.out.println("Exiting bank application...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 8);
        sc.close();
    }
}
