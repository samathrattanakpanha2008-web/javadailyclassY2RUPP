import java.util.Scanner;

public class fifithrevision {
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    double balance = 100;
    double deposit, withdraw;
    int option;

    do {
        System.out.println("\n====== LITTLE BANK SIMULATION ======");
        System.out.println("1. Check balance");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");

        option = input.nextInt();

        switch (option) {

            case 1:
                System.out.println("Your balance: $" + balance);
                break;

            case 2:
                System.out.print("Enter deposit amount: ");
                deposit = input.nextDouble();

                if (deposit > 0) {
                    balance = balance + deposit;
                    System.out.println("Deposit successful!");
                    System.out.println("New balance: $" + balance);
                } else {
                    System.out.println("Invalid deposit amount!");
                }
                break;

            case 3:
                System.out.print("Enter withdrawal amount: ");
                withdraw = input.nextDouble();

                if (withdraw <= 0) {
                    System.out.println("Invalid withdrawal amount!");
                } else if (withdraw > balance) {
                    System.out.println("Insufficient balance!");
                } else {
                    balance = balance - withdraw;
                    System.out.println("Withdrawal successful!");
                    System.out.println("New balance: $" + balance);
                }
                break;

            case 4:
                System.out.println("Thank you for using our bank!");
                break;

            default:
                System.out.println("Invalid option!");
        }

    } while (option != 4);

    
    input.close();
    //export;
}
}