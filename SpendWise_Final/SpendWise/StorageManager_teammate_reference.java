import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class StorageManager {

    static String file = "transactions.csv";

    // SAVE
    public static void save(String data) {
        if (data == null || data.trim().isEmpty()) {
            System.out.println("Invalid transaction data!");
            return;
        }

        String[] parts = data.split(",", -1);

        if (parts.length != 7) {
            System.out.println("Invalid transaction format! Expected 7 columns.");
            return;
        }

        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(data + System.lineSeparator());
            System.out.println("Transaction saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }

    // READ
    public static void read() {
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                System.out.println(line);
                count++;
            }

            System.out.println("\nTotal transactions read: " + count);

        } catch (FileNotFoundException e) {
            System.out.println(file + " not found!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(String id, String newData) {
        if (id == null || id.trim().isEmpty() ||
            newData == null || newData.trim().isEmpty()) {
            System.out.println("Invalid input!");
            return;
        }

        String[] newParts = newData.split(",", -1);

        if (newParts.length != 7) {
            System.out.println("Invalid transaction format! Expected 7 columns.");
            return;
        }

        if (!newParts[0].trim().equals(id.trim())) {
            System.out.println("Transaction ID cannot be changed!");
            return;
        }

        File inputFile = new File(file);
        File tempFile = new File(file + ".tmp");
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             FileWriter fw = new FileWriter(tempFile)) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);

                if (parts.length > 0 &&
                    parts[0].trim().equals(id.trim())) {
                    fw.write(newData + System.lineSeparator());
                    found = true;
                } else {
                    fw.write(line + System.lineSeparator());
                }
            }

        } catch (IOException e) {
            tempFile.delete();
            System.out.println("Error updating transaction: " + e.getMessage());
            return;
        }

        if (!found) {
            tempFile.delete();
            System.out.println("ID not found!");
            return;
        }

        try {
            Files.move(tempFile.toPath(), inputFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Transaction updated successfully!");
        } catch (IOException e) {
            tempFile.delete();
            System.out.println("Error replacing file: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Invalid ID!");
            return;
        }

        File inputFile = new File(file);
        File tempFile = new File(file + ".tmp");
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             FileWriter fw = new FileWriter(tempFile)) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);

                if (parts.length > 0 &&
                    parts[0].trim().equals(id.trim())) {
                    found = true;
                } else {
                    fw.write(line + System.lineSeparator());
                }
            }

        } catch (IOException e) {
            tempFile.delete();
            System.out.println("Error deleting transaction: " + e.getMessage());
            return;
        }

        if (!found) {
            tempFile.delete();
            System.out.println("ID not found!");
            return;
        }

        try {
            Files.move(tempFile.toPath(), inputFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Transaction deleted successfully!");
        } catch (IOException e) {
            tempFile.delete();
            System.out.println("Error replacing file: " + e.getMessage());
        }
    }

    // MAIN
 public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int choice;

    do {
        System.out.println("\n===== SpendWise Data Storage =====");
        System.out.println("1. Save Transaction");
        System.out.println("2. Read Transactions");
        System.out.println("3. Update Transaction");
        System.out.println("4. Delete Transaction");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter transaction data (7 columns): ");
                String data = sc.nextLine();
                save(data);
                break;

            case 2:
                System.out.println("\nSaved Transactions:");
                read();
                break;

            case 3:
                System.out.print("Enter Transaction ID to update: ");
                String updateId = sc.nextLine();

                System.out.print("Enter new transaction data (7 columns): ");
                String newData = sc.nextLine();

                update(updateId, newData);
                break;

            case 4:
                System.out.print("Enter Transaction ID to delete: ");
                String deleteId = sc.nextLine();

                delete(deleteId);
                break;

            case 5:
                System.out.println("Exiting SpendWise Storage Manager...");
                break;

            default:
                System.out.println("Invalid choice! Please try again.");
        }

    } while (choice != 5);

    sc.close();
}
}