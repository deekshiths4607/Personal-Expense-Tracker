
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.YearMonth;

public class ExpenseTracker {

    private ArrayList<Expense> expenses;
    private double monthlyBudget;

    // Constructor
    public ExpenseTracker() {
        expenses = new ArrayList<>();
        monthlyBudget = 0;
    }

    // Add Expense
    public void addExpense(Expense e) {
        for (Expense ex : expenses) {
            if (ex.getExpenseId() == e.getExpenseId()) {
                System.out.println("Expense ID already exists!");
                return;
            }
        }

        expenses.add(e);
        System.out.println("Expense added successfully!");
    }

    // View All Expenses
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (Expense e : expenses) {
            e.displayExpense();
        }
    }

    // Search Expense by Category
    public void searchExpense(String category) {
        boolean found = false;

        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                e.displayExpense();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    // Calculate Total Expenses
    public double calculateTotal() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        return total;
    }

    // Calculate Monthly Expenses
    public double calculateMonthlyExpenses(int month, int year) {
        double total = 0;

        for (Expense e : expenses) {
            LocalDate d = e.getDate();

            if (d.getMonthValue() == month &&
                d.getYear() == year) {
                total += e.getAmount();
            }
        }

        return total;
    }

    // Set Monthly Budget
    public void setMonthlyBudget(double budget) {
        if (budget <= 0) {
            System.out.println("Budget must be greater than zero.");
            return;
        }

        monthlyBudget = budget;
        System.out.println("Monthly budget set successfully!");
    }

    // Display Budget Balance
    public void showBudgetBalance(int month, int year) {
        double spent = calculateMonthlyExpenses(month, year);

        System.out.println("Monthly Budget: Rs. " + monthlyBudget);
        System.out.println("Total Spent: Rs. " + spent);
        System.out.println("Remaining Budget: Rs. " +
                           (monthlyBudget - spent));

        if (spent > monthlyBudget) {
            System.out.println("Warning! Budget exceeded.");
        }
    }

    // Delete Expense
    public void deleteExpense(int id) {
        boolean found = false;

        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getExpenseId() == id) {
                expenses.remove(i);
                System.out.println("Expense deleted successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Expense ID not found.");
        }
    }
}
