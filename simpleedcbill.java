import java.util.Scanner;

public class simpleedcbill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int unit;
        double total = 0;
        System.out.println("input unit:");
        unit = input.nextInt();
        if (unit <= 50) {
            total = (unit * 0.10);

        } else if (unit <= 100) {
            total = (50 * 0.10) + ((unit - 50) * 0.15);
        } else {
            total = (50 * 0.10) + (50 * 0.15) + ((unit - 100) * 0.20);
        }
        System.out.println("======electric trascac======");
        System.out.println("1.unit:" + unit);
        System.out.println("2.total:" + total);
        input.close();

    }
}
