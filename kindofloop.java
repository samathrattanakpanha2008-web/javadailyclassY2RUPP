import java.util.Scanner;

public class kindofloop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, i, sum = 0, option;

        do {
            System.out.println("choose loop\t 1.for loop\t 2.while loop\t 3.do while loop\t 4.label");
            option = input.nextInt();
            switch (option) {
                case 1:
                    System.out.println("for loop");
                    System.out.println("enetr n:");
                    n = input.nextInt();
                    for (i = 0; i <= n; i++) {
                        sum = sum + i;
                    }
                    System.out.println("sum" + sum);
                    break;

                case 2:
                    System.out.println("while loop");
                    System.out.println("enter n:");
                    n = input.nextInt();
                    i = 1;
                    while (i <= n) {
                        sum = sum + i;
                        i++;
                    }
                    System.out.println("sum" + sum);
                    break;
                case 3:
                    System.out.println("do while loop");
                    System.out.println("enter n:");
                    n = input.nextInt();
                    i = 1;
                    do {
                        sum = sum + i;
                        i++;
                    } while (i <= n);
                    System.out.println("sum" + sum);
                    break;
                case 4:
                    System.out.println("Label loop");
                    System.out.println("enter n:");
                    n = input.nextInt();
                    again: for (i = 1; i <= n;) {
                        while (true) {
                            sum = sum + i;
                            i++;
                            if (i > n) {
                                break again;
                            }
                        }

                    }
                    System.out.println("sum" + sum);
                    break;

                case 5:
                    System.out.println("exit");

            }
        } while (option != 5);

        input.close();

    }
}
