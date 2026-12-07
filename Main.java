
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseTracker tracker = new ExpenseTracker();

        int choice;

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        do {
            System.out.println("\n================================");
            System.out.println("     PERSONAL EXPENSE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Total Expenses");
            System.out.println("5. Monthly Expenses");
            System.out.println("6. Set Monthly Budget");
            System.out.println("7. View Budget Balance");
            System.out.println("8. Delete Expense");
            System.out.println("9. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Expense ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Date (DD-MM-YYYY): ");
                    String dateInput = sc.nextLine();

                    try {
                        LocalDate date =
                            LocalDate.parse(dateInput, formatter);

                        if (amount <= 0 || desc.trim().isEmpty()
                                || category.trim().isEmpty()) {
                            System.out.println("Invalid expense details.");
                            break;
                        }

                        Expense e = new Expense(
                            id, desc, category, amount, date
                        );

                        tracker.addExpense(e);

                    } catch (DateTimeParseException ex) {
                        System.out.println("Invalid date format!");
                    }
                    break;

                case 2:
                    tracker.viewExpenses();
                    break;

                case 3:
                    System.out.print("Enter Category to Search: ");
                    String search = sc.nextLine();
                    tracker.searchExpense(search);
                    break;

                case 4:
                    System.out.println("Total Expenses: Rs. "
                            + tracker.calculateTotal());
                    break;

                case 5:
                    System.out.print("Enter Month (1-12): ");
                    int month = sc.nextInt();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();

                    if (month < 1 || month > 12) {
                        System.out.println("Invalid month!");
                    } else {
                        System.out.println(
                            "Monthly Expenses: Rs. " +
                            tracker.calculateMonthlyExpenses(month, year)
                        );
                    }
                    break;

                case 6:
                    System.out.print("Enter Monthly Budget: ");
                    double budget = sc.nextDouble();
                    tracker.setMonthlyBudget(budget);
                    break;

                case 7:
                    System.out.print("Enter Month (1-12): ");
                    int m = sc.nextInt();

                    System.out.print("Enter Year: ");
                    int y = sc.nextInt();

                    if (m < 1 || m > 12) {
                        System.out.println("Invalid month!");
                    } else {
                        tracker.showBudgetBalance(m, y);
                    }
                    break;

                case 8:
                    System.out.print("Enter Expense ID to Delete: ");
                    int deleteId = sc.nextInt();
                    tracker.deleteExpense(deleteId);
                    break;

                case 9:
                    System.out.println(
                        "Thank you for using Personal Expense Tracker!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
