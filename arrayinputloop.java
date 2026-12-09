import java.util.Scanner;

public class arrayinputloop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            input.close();
            return;
        }

        int[] numbers = new int[n];
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter an integer: ");
                input.next(); // discard bad input
            }
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }

        double avg = (double) sum / numbers.length;

        System.out.print("\nNumbers: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println("\nSum: " + sum);
        System.out.println("Avg: " + avg);

        input.close();
    }
}
