import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        // Step 1: Create account
        System.out.println("----- Create Account -----");
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.println("Choose Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice: ");
        int type = sc.nextInt();

        if (type == 1) {
            System.out.print("Enter Interest Rate (%): ");
            double rate = sc.nextDouble();
            account = new SavingsAccount(name, accNo, balance, rate);
        } else if (type == 2) {
            System.out.print("Enter Overdraft Limit: ");
            double limit = sc.nextDouble();
            account = new CurrentAccount(name, accNo, balance, limit);
        } else {
            System.out.println("Invalid account type! Exiting...");
            sc.close();
            return;
        }

        // Step 2: Menu-driven operations
        int choice;
        do {
            System.out.println("\n----- Bank Menu -----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            if (account instanceof SavingsAccount) {
                System.out.println("5. Add Interest");
                System.out.println("6. Exit");
            } else {
                System.out.println("5. Exit");
            }

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double wit = sc.nextDouble();
                    account.withdraw(wit);
                    break;
                case 3:
                    System.out.println("Balance: " + account.balance);
                    break;
                case 4:
                    account.displayDetails();
                    break;
                case 5:
                    if (account instanceof SavingsAccount) {
                        ((SavingsAccount) account).addInterest();
                    } else {
                        System.out.println("Thank you! Exiting...");
                        choice = 6; // exit for CurrentAccount
                    }
                    break;
                case 6:
                    if (account instanceof SavingsAccount) {
                        System.out.println("Thank you! Exiting...");
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (!(account instanceof SavingsAccount && choice == 6) &&
                 !(account instanceof CurrentAccount && choice == 5));

        sc.close();
    }
}
