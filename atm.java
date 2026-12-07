
import java.util.Scanner;

public class atm {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 5000;
        int choice;

        do {
            System.out.println("===== WELCOME TO ATM =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Your account balance is: Rs." + balance);
            }

            else if (choice == 2) {
                System.out.print("Enter amount to deposit: Rs.");
                double amount = sc.nextDouble();

                if (amount > 0) {
                    balance = balance + amount;
                    System.out.println("Amount deposited successfully!");
                    System.out.println("Updated balance: Rs." + balance);
                } else {
                    System.out.println("Invalid deposit amount!");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter amount to withdraw: Rs.");
                double amount = sc.nextDouble();

                if (amount <= balance && amount > 0) {
                    balance = balance - amount;

                    System.out.println("Please collect your cash!");
                    System.out.println("Remaining balance: Rs." + balance);
                } else {
                    System.out.println("Insufficient balance or invalid amount!");
                }
            } else if (choice == 4) {
                System.out.println("Thank you for using our ATM!");
            } else {
                System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
