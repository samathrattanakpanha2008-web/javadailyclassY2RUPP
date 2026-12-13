import java.util.Arrays;
import java.util.Scanner;

public class practicearray3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] a = { 10, 20, 40, 50 };
        int n;
        System.out.println("how many n:");
        n = input.nextInt();
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("b" + i + ":");
            b[i] = input.nextInt();
        }
        System.out.println("for each a");
        for (int x : a) {
            System.out.println(x + "");
        }
        System.out.println("for each b");
        for (int y : b) {
            System.out.println(y + "");
        }
        System.out.println("array of a:" + Arrays.toString(a));
        System.out.println("array of b:" + Arrays.toString(b));
        input.close();

    }

}
