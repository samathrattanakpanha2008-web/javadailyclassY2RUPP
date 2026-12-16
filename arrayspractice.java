import java.util.Scanner;
import java.util.Arrays;

public class arrayspractice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("how many n:");
        int n = input.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("please input number" + (i + 1) + ":");
            c[i] = input.nextInt();

        }
        System.out.println("Array of c:" + Arrays.toString(c));
        int choice;
        do {
            System.out.println("\nchoose any option below");
            System.out.println("1.search");
            System.out.println("2.sort");
            System.out.println("3.insert");
            System.out.println("4.delete");
            System.out.println("5.update");
            System.out.println("0.exit");
            System.out.println("===================");
            System.out.println("you may input your choice here:");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("\n search");
                    int value;
                    boolean found = false;
                    System.out.println("please input value to search:");
                    value = input.nextInt();
                    for (int i = 0; i < c.length; i++) {
                        if (c[i] == value) {
                            System.out.println("found!!");
                            found = true;
                            System.out.println("your value is at index" + i);
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("\n sort");
                    int temp;
                    for (int i = 0; i < c.length - 1; i++) {
                        for (int j = 0; j < c.length - i - 1; j++) {
                            if (c[j] > c[j + 1]) {
                                temp = c[j];
                                c[j] = c[j + 1];
                                c[j + 1] = temp;
                            }

                        }
                    }
                    System.out.println("sorting:" + Arrays.toString(c));
                    break;
                case 3:
                    System.out.println("insert");
                    int pos, x;
                    System.out.println("input position:");
                    pos = input.nextInt();
                    System.out.println("enter value:");
                    x = input.nextInt();
                    int[] newarray = new int[c.length + 1];
                    for (int i = 0; i < pos; i++) {
                        newarray[i] = c[i];
                    }
                    newarray[pos] = x;
                    for (int i = pos; i < c.length; i++) {
                        newarray[i + 1] = c[i];
                    }
                    c = newarray;
                    System.out.println("Arrays of c" + Arrays.toString(c));

                    break;
                case 4:
                    System.out.println("Delete:");
                    System.out.println("input pos");
                    pos = input.nextInt();
                    int[] newarray1 = new int[c.length - 1];
                    for (int i = 0; i < pos; i++) {
                        newarray1[i] = c[i];
                    }
                    for (int i = pos + 1; i < c.length; i++) {
                        newarray1[i - 1] = c[i];
                    }
                    c = newarray1;
                    System.out.println("Arrays of c" + Arrays.toString(c));
                    break;
                case 5:
                    System.out.println("update:");
                    System.out.println("input pos");
                    pos = input.nextInt();
                    System.out.println("input value");
                    x = input.nextInt();
                    c[pos] = x;
                    System.out.println("Arrays of c" + Arrays.toString(c));
                    break;

                case 0:
                    System.out.println("thank you");

            }
        } while (choice != 0);
        input.close();
    }
}