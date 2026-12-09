import java.util.Scanner;

public class firstrevision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a, b, ans = 0;

        int option;
        System.out.println("a:");
        a = input.nextInt();
        System.out.println("b:");
        b = input.nextInt();
        do {

            System.out.println("1.add \n 2.sub \n 3.mul \n 4.dev");
            System.out.print("please choose option:");
            option = input.nextInt();
            switch (option) {
                case 1:
                    System.out.println("add");
                    ans = a + b;
                    break;
                case 2:
                    System.out.println("sub");
                    ans = a - b;
                    if (b > a) {
                        ans = b - a;
                    }
                    break;
                case 3:
                    System.out.println("mul");
                    ans = a * b;
                    break;
                case 4:
                    System.out.println("dev");
                    ans = a / b;
                    if (b > a) {
                        ans = b / a;

                    }
                    break;
                case 5:
                    System.out.println("invalid");

            }
            if (option >= 1 && option <= 4) {
                System.out.println("ans " + ans);
            }
        } while (option != 5);
        input.close();
    }

}
