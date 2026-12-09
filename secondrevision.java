import java.util.Scanner;

public class secondrevision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int unit;
        double total;
        System.out.println("enter unit:");
        unit = input.nextInt();
        if (unit <= 50) {
            total = unit * 0.10;
        } else if (unit <= 100) {
            total = 50 * 0.10 + (unit - 50) * 0.15;
        } else
            total = 50 * 0.10 + 50 * 0.15 + (unit - 100) * 0.20;

        System.out.println("total=" + total);
        input.close();

    }

}
