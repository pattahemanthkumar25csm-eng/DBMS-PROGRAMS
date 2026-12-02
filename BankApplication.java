
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class BankApplication {
    public static void main(String[] args) {
        String inputFile = "bankapplication.csv";
        String outputFile = "updated_bankapplication.csv";
        double minimumBalance = 1500.0;
        double interestRate = 5.0;
        double penaltyRate = 10.0;
        try (
            BufferedReader reader =
                new BufferedReader(new FileReader(inputFile));

            BufferedWriter writer =
                new BufferedWriter(new FileWriter(outputFile))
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
                // Apply interest or penalty
                if (balance < minimumBalance) {
                    penalty = balance * penaltyRate / 100;
                    updatedBalance = balance - penalty;
                } else if (balance > minimumBalance) {
                    interest = balance * interestRate / 100;
                    updatedBalance = balance + interest;
                }
                // Display customer details
                System.out.println("\nAccount Number: "
                    + accountNumber);
                System.out.println("Name: " + name);
                System.out.println("Account Type: " + accountType);
                System.out.printf("Old Balance: %.2f%n", balance);
                System.out.printf("Interest: %.2f%n", interest);
                System.out.printf("Penalty: %.2f%n", penalty);
                System.out.printf( "Updated Balance: %.2f%n", updatedBalance);
                // Write updated details to output CSV
                writer.write(
                    accountNumber + ","
                    + name + ","
                    + accountType + ","
                    + String.format(java.util.Locale.US, "%.2f", balance)
                    + ","
                    + String.format(java.util.Locale.US, "%.2f", interest)
                    + ","
                    + String.format(java.util.Locale.US, "%.2f", penalty)
                    + ","
                    + String.format(
                        java.util.Locale.US, "%.2f", updatedBalance)
                );

                writer.newLine();
            }
            System.out.println(
                "\nBank application processing completed.");
            System.out.println(
                "Updated data written to " + outputFile);
        } catch (IOException e) {
            System.out.println(
                "Error processing bank application: "
                + e.getMessage());
        }
    }
}
