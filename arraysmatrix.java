import java.util.Scanner;

public class arraysmatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("row");
        int row = input.nextInt();
        System.out.println("col:");
        int col = input.nextInt();
        int[][] m = new int[row][col];
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                System.out.println("m[" + r + "]" + "[" + c + "]");
                m[r][c] = input.nextInt();
            }
        }
        System.out.println("matrix:");
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                System.out.print(m[r][c] + " ");
            }
            System.out.println();
        }
        input.close();
    }
}
