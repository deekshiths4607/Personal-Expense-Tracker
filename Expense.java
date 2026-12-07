
import java.time.LocalDate;

public class Expense {

    private int expenseId;
    private String description;
    private String category;
    private double amount;
    private LocalDate date;

    // Constructor
    public Expense(int expenseId, String description,
                   String category, double amount,
                   LocalDate date) {

        this.expenseId = expenseId;
        this.description = description;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    // Getter methods
    public int getExpenseId() {
        return expenseId;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    // Display expense details
    public void displayExpense() {
        System.out.println("Expense ID: " + expenseId);
        System.out.println("Description: " + description);
        System.out.println("Category: " + category);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Date: " + date);
        System.out.println("-------------------------");
    }
}
