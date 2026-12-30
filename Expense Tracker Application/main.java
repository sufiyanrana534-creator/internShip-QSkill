
import java.util.*;
import java.io.*;
import java.time.LocalDate;

class Expense implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    double amount;
    String category;
    String date;
    String description;

    Expense(int id, double amount, String category,
            String date, String description) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    public String toString() {
        return String.format(
            "%-5d %-12.2f %-15s %-15s %s",
            id, amount, category, date, description
        );
    }
}

public class main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.dat";
    static int nextId = 1;

    public static void main(String[] args) {

        loadExpenses();

        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total Spending");
            System.out.println("6. Category-wise Expenses");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addExpense();
                        break;
                    case 2:
                        viewExpenses();
                        break;
                    case 3:
                        updateExpense();
                        break;
                    case 4:
                        deleteExpense();
                        break;
                    case 5:
                        totalSpending();
                        break;
                    case 6:
                        categoryWiseExpenses();
                        break;
                    case 7:
                        saveExpenses();
                        System.out.println("Thank you for using Expense Tracker!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Add a new expense
    static void addExpense() {
        double amount = readAmount();
        String category = readText("Enter category: ");
        String date = readDate();
        String description = readText("Enter description: ");

        expenses.add(new Expense(
            nextId++, amount, category, date, description
        ));

        saveExpenses();
        System.out.println("Expense added successfully!");
    }

    // Display all expenses
    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.printf(
            "%-5s %-12s %-15s %-15s %s%n",
            "ID", "Amount", "Category", "Date", "Description"
        );

        System.out.println(
            "---------------------------------------------------------------"
        );

        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }

    // Update an existing expense
    static void updateExpense() {
        viewExpenses();

        if (expenses.isEmpty()) {
            return;
        }

        System.out.print("Enter expense ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Expense expense : expenses) {
            if (expense.id == id) {

                expense.amount = readAmount();
                expense.category = readText("Enter new category: ");
                expense.date = readDate();
                expense.description =
                    readText("Enter new description: ");

                saveExpenses();
                System.out.println("Expense updated successfully!");
                return;
            }
        }

        System.out.println("Expense ID not found.");
    }

    // Delete an expense
    static void deleteExpense() {
        viewExpenses();

        if (expenses.isEmpty()) {
            return;
        }

        System.out.print("Enter expense ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        Iterator<Expense> iterator = expenses.iterator();

        while (iterator.hasNext()) {
            if (iterator.next().id == id) {
                iterator.remove();
                saveExpenses();
                System.out.println("Expense deleted successfully!");
                return;
            }
        }

        System.out.println("Expense ID not found.");
    }

    // Calculate total spending
    static void totalSpending() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.amount;
        }

        System.out.printf("Total Spending: Rs. %.2f%n", total);
    }

    // Calculate category-wise spending
    static void categoryWiseExpenses() {

        Map<String, Double> categoryTotals = new TreeMap<>(
            String.CASE_INSENSITIVE_ORDER
        );

        for (Expense expense : expenses) {
            categoryTotals.put(
                expense.category,
                categoryTotals.getOrDefault(
                    expense.category, 0.0
                ) + expense.amount
            );
        }

        if (categoryTotals.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n===== CATEGORY-WISE EXPENSES =====");

        for (Map.Entry<String, Double> entry :
                categoryTotals.entrySet()) {

            System.out.printf(
                "%s: Rs. %.2f%n",
                entry.getKey(), entry.getValue()
            );
        }
    }

    // Validate expense amount
    static double readAmount() {
        while (true) {
            try {
                System.out.print("Enter amount: ");
                double amount = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                }

                System.out.println("Amount must be positive and finite.");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid amount.");
            }
        }
    }

    // Validate date
    static String readDate() {
        while (true) {
            try {
                System.out.print("Enter date (YYYY-MM-DD): ");
                String date = sc.nextLine().trim();

                return LocalDate.parse(date).toString();

            } catch (Exception e) {
                System.out.println("Invalid date. Please try again.");
            }
        }
    }

    // Validate text input
    static String readText(String message) {
        while (true) {
            System.out.print(message);
            String text = sc.nextLine().trim();

            if (!text.isEmpty()) {
                return text;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    // Save expenses to a local file
    static void saveExpenses() {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            out.writeObject(expenses);
            out.writeInt(nextId);

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // Load previously saved expenses
    @SuppressWarnings("unchecked")
    static void loadExpenses() {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(FILE_NAME))) {

            expenses = (ArrayList<Expense>) in.readObject();
            nextId = in.readInt();

        } catch (FileNotFoundException e) {
            System.out.println("Starting with a new expense record.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading saved expenses.");
        }
    }
}
