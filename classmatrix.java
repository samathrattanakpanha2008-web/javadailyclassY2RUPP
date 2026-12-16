import java.util.Arrays;
import java.util.Scanner;

public class classmatrix {
    public static void main(String[] args) {
        onearray one = new onearray();
        twoarray two = new twoarray();
        one.s();
        two.s();
    }

}

class onearray {
    void s() {
        Scanner input = new Scanner(System.in);
        System.out.println("how many number");
        int n = input.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("number" + (i + 1) + ":");
            c[i] = input.nextInt();
        }
        System.out.println("Array of c:" + Arrays.toString(c));

    }
}

class twoarray {
    void s() {
        Scanner input = new Scanner(System.in);
        System.out.println("row:");
        int row = input.nextInt();
        System.out.println("col");
        int col = input.nextInt();
        int[][] m = new int[row][col];
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                System.out.println("m[" + r + "]" + "[" + c + "]");
                m[r][c] = input.nextInt();
            }
        }
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                System.out.print(m[r][c] + "");

            }
            System.out.println();
        }
        input.close();
    }
}
