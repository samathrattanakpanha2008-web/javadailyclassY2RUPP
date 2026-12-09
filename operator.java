import java.util.Scanner;

public class operator {
    public static void main(String[] args) {
        int a, b;
        Scanner input = new Scanner(System.in);
        System.out.println("enter a:");
        a = input.nextInt();
        System.out.println("enter b:");
        b = input.nextInt();
        System.out.println("a+b=" + (a + b));
        input.close();

    }
}
