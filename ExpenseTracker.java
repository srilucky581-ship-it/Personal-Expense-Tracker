
import java.util.ArrayList;
import java.util.Scanner;

class Transaction {
    String type;
    String description;
    double amount;

    Transaction(String type, String description, double amount) {
        this.type = type;
        this.description = description;
        this.amount = amount;
    }

    void display() {
        System.out.println(type + " | " + description + " | Rs. " + amount);
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Transaction> transactions = new ArrayList<>();

        int choice;
        double income = 0;
        double expense = 0;

        do {
            System.out.println("\n--- Personal Expense Tracker ---");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Summary");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter income description: ");
                    String incomeDesc = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double incomeAmount = sc.nextDouble();

                    if (incomeAmount > 0) {
                        transactions.add(new Transaction(
                            "Income", incomeDesc, incomeAmount
                        ));
                        income += incomeAmount;
                        System.out.println("Income Added Successfully!");
                    } else {
                        System.out.println("Enter a valid amount.");
                    }
                    break;

                case 2:
                    System.out.print("Enter expense description: ");
                    String expenseDesc = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double expenseAmount = sc.nextDouble();

                    if (expenseAmount > 0) {
                        transactions.add(new Transaction(
                            "Expense", expenseDesc, expenseAmount
                        ));
                        expense += expenseAmount;
                        System.out.println("Expense Added Successfully!");
                    } else {
                        System.out.println("Enter a valid amount.");
                    }
                    break;

                case 3:
                    if (transactions.isEmpty()) {
                        System.out.println("No Transactions Found.");
                    } else {
                        for (Transaction t : transactions) {
                            t.display();
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- Expense Summary ---");
                    System.out.println("Total Income: Rs. " + income);
                    System.out.println("Total Expenses: Rs. " + expense);
                    System.out.println("Remaining Balance: Rs. " +
                        (income - expense));
                    break;

                case 5:
                    System.out.println("Thank You for Using Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
