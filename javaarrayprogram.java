import java.util.Arrays;
import java.util.Scanner;

public class javaarrayprogram {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        int[] a = { 10, 20, 30, 40 };
        System.out.println("enter num:");
        n = input.nextInt();
        int[] b = new int[n];
        for (int i = 0; i < b.length; i++) {
            System.out.println("b" + i + ":");
            b[i] = input.nextInt();
            System.out.println("arrays of a:" + Arrays.toString(a));
            System.out.println("array of b:" + Arrays.toString(b));

        }
        System.out.println("for each of a");
        for (int x : a) {
            System.out.println(x + "");
        }
        System.out.println("for each of b");
        for (int y : b) {
            System.out.println(y + "");
        }
        System.out.println("create an array");
        int n1;
        System.out.println("how many num");
        n1 = input.nextInt();
        int[] c = new int[n1];
        for (int i = 0; i < c.length; i++) {
            System.out.println("c" + i + ":");
            c[i] = input.nextInt();
            System.out.println("arrays of c:" + Arrays.toString(c));
        }
        int choice;
        do {
            System.out.println("\nArray operations:");
            System.out.println("1. Sort  2. Update  3. Delete  4. Insert  5. Search  0. Exit");
            System.out.print("Choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    for (int i = 0; i < c.length - 1; i++) {
                        for (int j = 0; j < c.length - 1 - i; j++) {
                            if (c[j] > c[j + 1]) {
                                int tmp = c[j];
                                c[j] = c[j + 1];
                                c[j + 1] = tmp;
                            }
                        }
                    }
                    System.out.println("Sorted c: " + Arrays.toString(c));
                    break;

                case 2: // Update
                    System.out.print("Index to update: ");
                    int ui = input.nextInt();
                    if (ui >= 0 && ui < c.length) {
                        System.out.print("New value: ");
                        c[ui] = input.nextInt();
                        System.out.println("Updated c: " + Arrays.toString(c));
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;

                case 3: // Delete
                    System.out.print("Index to delete: ");
                    int di = input.nextInt();
                    if (di >= 0 && di < c.length) {
                        int[] smaller = new int[c.length - 1];
                        int k = 0;
                        for (int i = 0; i < c.length; i++) {
                            if (i != di) {
                                smaller[k] = c[i];
                                k++;
                            }
                        }
                        c = smaller;
                        System.out.println("After delete: " + Arrays.toString(c));
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;

                case 4: // Insert
                    System.out.print("Index to insert at: ");
                    int ii = input.nextInt();
                    if (ii >= 0 && ii <= c.length) {
                        System.out.print("Value to insert: ");
                        int value = input.nextInt();
                        int[] bigger = new int[c.length + 1];
                        for (int i = 0; i < ii; i++) {
                            bigger[i] = c[i];
                        }
                        bigger[ii] = value;
                        for (int i = ii; i < c.length; i++) {
                            bigger[i + 1] = c[i];
                        }
                        c = bigger;
                        System.out.println("After insert: " + Arrays.toString(c));
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;

                case 5: // Search
                    System.out.print("Value to search: ");
                    int key = input.nextInt();
                    int found = -1;
                    for (int i = 0; i < c.length; i++) {
                        if (c[i] == key) {
                            found = i;
                            break;
                        }
                    }
                    if (found >= 0) {
                        System.out.println("Found at index " + found);
                    } else {
                        System.out.println("Not found");
                    }
                    break;

                case 0:
                    System.out.println("Bye!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

        input.close();
    }
}
