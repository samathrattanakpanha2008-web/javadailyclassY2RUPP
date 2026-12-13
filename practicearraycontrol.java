import java.util.Arrays;
import java.util.Scanner;

public class practicearraycontrol {
    public static void main(String[] args) {
        int n, i;
        Scanner input = new Scanner(System.in);
        System.out.println("how many number:");
        n = input.nextInt();
        int[] c = new int[n];
        for (i = 0; i < n; i++) {
            System.out.println("c" + i + ":");
            c[i] = input.nextInt();
        }
        System.out.println("arrays of c:" + Arrays.toString(c));
        int option;
        System.out.println("choose your command\n 1.sort \n2.update\n 3.insert\n 4.delete\n5.search");
        System.out.println("choose your option here:");
        option = input.nextInt();
        switch (option) {
            case 1:
                System.out.println("sorting");
                for (i = 0; i < c.length - 1; i++) {
                    for (int j = 0; j < c.length - 1 - i; j++) {
                        if (c[j] > c[j + 1]) {
                            int temp = c[j];
                            c[j] = c[j + 1];
                            c[j + 1] = temp;
                        }
                    }
                }
                System.out.println("sorted arrays of c:" + Arrays.toString(c));
                break;
            case 2:
                System.out.println("update");
                System.out.println("index to update:");
                int ui = input.nextInt();
                if (ui >= 0 && ui < c.length) {
                    System.out.println("new value:");
                    c[ui] = input.nextInt();
                }
                System.out.println("array update:" + Arrays.toString(c));
                break;
            case 3:
                System.out.println("insert");
                System.out.println("select index:");
                int pos = input.nextInt();
                if (pos >= 0 && pos < c.length) {
                    System.out.println("value:");
                    int val = input.nextInt();
                    c = Arrays.copyOf(c, c.length + 1);
                    for (int k = c.length - 1; k > pos; k--) {
                        c[k] = c[k - 1];
                    }
                    c[pos] = val;

                }
                System.out.println("insert:" + Arrays.toString(c));
                break;
            case 4:
                System.out.println("delete");
                System.out.println("select the index:");
                pos = input.nextInt();
                if (pos >= 0 && pos < c.length) {
                    for (int k = pos; k < c.length - 1; k++) {
                        c[k] = c[k + 1];
                    }
                    c = Arrays.copyOf(c, c.length - 1);

                }
                System.out.println("delete:" + Arrays.toString(c));
                break;
            case 5:
                System.out.println("search");
                System.out.println("value to find:");
                int val = input.nextInt();
                int found = -1;
                for (i = 0; i < c.length; i++) {
                    if (c[i] == val)
                        ;
                    found = i;
                }
                System.out.println("search:" + val + "at index" + found);
                break;

        }
        input.close();
    }
}