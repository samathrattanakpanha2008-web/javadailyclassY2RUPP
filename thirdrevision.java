import java.util.Scanner;

public class thirdrevision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret, guess;
        System.out.print("secret:");
        secret = input.nextInt();
        do {
            System.out.print("guess the number");
            guess = input.nextInt();
            if (guess > secret) {
                System.out.println("number too high/incorrect");
            } else if (secret > guess) {
                System.out.println("number too low/incorrect");
            } else
                System.out.println("your guess number:" + guess + "and secret number is" + secret);
        } while (guess != secret);
        input.close();
    }

}
