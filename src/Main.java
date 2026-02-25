import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Expense> expenses = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter title: ");
                String title = sc.nextLine();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                expenses.add(new Expense(title, amount));
                System.out.println("Expense Added!");
            }

            else if (choice == 2) {
                double total = 0;
                for (Expense e : expenses) {
                    System.out.println(e);
                    total += e.getAmount();
                }
                System.out.println("Total: ₹" + total);
            }

            else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}