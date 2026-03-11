import java.util.Scanner;

public class ATM_Machine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 1000;
        int pin = 1234;
        boolean exit = false;

        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("Incorrect PIN. Sorry!!!");
            return;
        }

        while (!exit) {
            System.out.println("ATM MACHINE");
            System.out.println("1. Deposit");
            System.out.println("2. Check Balance");
            System.out.println("3. Cash Withdraw");
            System.out.println("4. Change PIN");
            System.out.println("5. Quick Withdraw (500)");
            System.out.println("6. Exit");

            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount: ");
                int amount = sc.nextInt();
                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposited successfully!!! Your new balance: " + balance);
                } else {
                    System.out.println("Invalid amount");
                }
            }
            else if (choice == 2) {
                System.out.println("Balance: " + balance);
            }
            else if (choice == 3) {
                System.out.print("Enter amount: ");
                int amount = sc.nextInt();
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdrawal successful!!! Your new balance: " + balance);
                } else {
                    System.out.println("Insufficient balance");
                }
            }
            else if (choice == 4) {
                System.out.print("Enter old PIN: ");
                int oldPin = sc.nextInt();
                if (oldPin == pin) {
                    System.out.print("Enter new PIN: ");
                    pin = sc.nextInt();
                    System.out.println("PIN changed successfully");
                } else {
                    System.out.println("Incorrect PIN");
                }
            }
            else if (choice == 5) {
                int quickAmount = 500;
                if (balance >= quickAmount) {
                    balance -= quickAmount;
                    System.out.println("Withdrawal successful!!! Your new balance: " + balance);
                } else {
                    System.out.println("Insufficient balance");
                }

            }
            else if (choice == 6) {
                exit = true;
                System.out.println("See you again");
            }
        }
    }
}
