import java.util.Scanner;

public class shopping {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name;
        int quan;
        double price, total, dis = 0, aftotal;

        System.out.print("Customer name: ");
        name = input.nextLine();

        System.out.print("Quantity of product: ");
        quan = input.nextInt();

        System.out.print("Price per item: $");
        price = input.nextDouble();

        if (quan <= 0 || price <= 0) {
            System.out.println("Invalid quantity or price!");
        } else {
            total = price * quan;

            // Calculate discount
            if (total <= 100) {
                dis = total * 0 / 100;
            } else if (total <= 120) {
                dis = total * 5 / 100;
            } else if (total <= 150) {
                dis = total * 10 / 100;
            } else {
                dis = total * 15 / 100;
            }

            aftotal = total - dis;

            // Display receipt
            System.out.println("\n========== RECEIPT ==========");
            System.out.println("Customer: " + name);
            System.out.println("Quantity: " + quan);
            System.out.printf("Price per item: $%.2f%n", price);
            System.out.printf("Subtotal: $%.2f%n", total);
            System.out.printf("Discount: -$%.2f%n", dis);
            System.out.println("-----------------------------");
            System.out.printf("Final price: $%.2f%n", aftotal);
            System.out.println("=============================");
        }

        input.close();
    }
}
