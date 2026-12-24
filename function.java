import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;

class function {
    public static void area1() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the length:");
        int length = input.nextInt();
        System.out.println("enter the width:");
        int width = input.nextInt();
        int area = length * width;
        System.out.println("area of a rectangle is:" + area);

    }

    public float area2(float length, float width) {
        Scanner input = new Scanner(System.in);
        System.out.println("input length:");
        length = input.nextFloat();
        System.out.println("input width:");
        width = input.nextFloat();
        float area = length * width;
        System.out.println("area of rectangle is" + area);
        return area;

    }

    public static void area3(float length, float width) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter length:");
        length = input.nextFloat();
        System.out.println("enter width:");
        width = input.nextFloat();
        float area = length * width;
        System.out.println("area of rectangle is:" + area);
    }

    public static float area4() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter length:");
        float length = input.nextFloat();
        System.out.println("enter width:");
        float width = input.nextFloat();
        float area = length * width;
        System.out.println("area of rectangle is:" + area);
        return area;
    }

    public static void menu() {
        Scanner input = new Scanner(System.in);
        int option;
        do {
            System.out.println("calculate area of rectangle");
            System.out.println("arae1: static method without parameter");
            System.out.println("area2: non-static method with parameter");
            System.out.println("area3: static method with parameter");
            System.out.println("area4: static method without parameter");
            System.out.println("\nPlease select an option");
            System.out.println("1.area1");
            System.out.println("2.area2");
            System.out.println("3.area3");
            System.out.println("4.area4");
            System.out.println("5.exit");
            System.out.println("you may enter your choice here:");
            option = input.nextInt();
            switch (option) {
                case 1:
                    area1();
                    break;
                case 2:
                    function f = new function();
                    f.area2(0, 0);
                    break;
                case 3:
                    area3(0, 0);
                    break;
                case 4:
                    area4();
                    break;
                case 5:
                    System.out.println("exit");
                    break;
            }

        } while (option != 5);
    }
}

class arrays {

    void s() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the size of the arrays:");
        int n = input.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("input the value of number" + (i + 1) + ":");
            a[i] = input.nextInt();
        }
        int option;
        do {
            System.out.println("Array of a:" + Arrays.toString(a));
            System.out.println("you may choose your choice below:");
            System.out.println("1.sort");
            System.out.println("2.insert");
            System.out.println("3.delete");
            System.out.println("4.search");
            System.out.println("5.update");
            System.out.println("6.exit");
            System.out.println("you may enter your choice here:");
            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.println("sorting");
                    Arrays.sort(a);
                    System.out.println("Array after sorting:" + Arrays.toString(a));
                    break;

                case 2:
                    System.out.println("inserting");
                    System.out.println("new position:");
                    int pos = input.nextInt();
                    if (pos < 0 || pos > a.length) {
                        System.out.println("Invalid position");
                        break;
                    }

                    System.out.println("value to insert:");
                    int value = input.nextInt();
                    int[] newarray = new int[a.length + 1];

                    for (int i = 0; i < pos; i++) {
                        newarray[i] = a[i];
                    }
                    newarray[pos] = value;
                    for (int i = pos; i < a.length; i++) {
                        newarray[i + 1] = a[i];
                    }

                    a = newarray;
                    System.out.println("Arrays a:" + Arrays.toString(a));
                    break;

                case 3:
                    System.out.println("delete");
                    System.out.println("position to delete:");
                    int pos1 = input.nextInt();
                    if (pos1 < 0 || pos1 >= a.length) {
                        System.out.println("invalid position");
                        break;
                    }
                    int[] newarrays1 = new int[a.length - 1];
                    for (int i = 0; i < pos1; i++) {
                        newarrays1[i] = a[i];
                    }
                    for (int i = pos1; i < a.length - 1; i++) {
                        newarrays1[i] = a[i + 1];
                    }
                    a = newarrays1;
                    System.out.println("Array a:" + Arrays.toString(a));
                    break;
                case 4:
                    System.out.println("search");
                    System.out.println("value to search:");
                    int x = input.nextInt();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (x == a[i]) {
                            System.out.println("found!!!");
                            found = true;
                            System.out.println("your value is at index " + i);
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("not found");
                    }
                    break;
                case 5:
                    System.out.println("update");
                    System.out.println("position to update");
                    int pos2 = input.nextInt();
                    if (pos2 < 0 && pos2 < a.length) {
                        System.out.println("invalid position");
                        break;
                    }
                    System.out.println("value to update:");
                    int value2 = input.nextInt();
                    a[pos2] = value2;
                    System.out.println("Array a:" + Arrays.toString(a));
                    break;
                case 6:
                    System.out.println("exit");
                    break;

            }
        } while (option != 6);
    }
}

class Collection {
    void s() {
        Scanner input = new Scanner(System.in);
        ArrayList<String> fruits = new ArrayList<>();
        int option;

        do {
            System.out.println("\n1.add  2.get  3.set  4.remove  5.contains  6.size  7.exit");
            System.out.println("enter your choice:");

            try {
                option = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                option = 0; // shows "invalid choice"
            }

            switch (option) {
                case 1:
                    System.out.println("enter item to add:");
                    fruits.add(input.nextLine());
                    break;
                case 2:
                case 3:
                    System.out.println("enter index:");
                    int index = Integer.parseInt(input.nextLine().trim());
                    if (index < 0 || index >= fruits.size()) {
                        System.out.println("invalid index");
                    } else if (option == 2) {
                        System.out.println("element: " + fruits.get(index));
                    } else {
                        System.out.println("enter new item:");
                        fruits.set(index, input.nextLine());
                    }
                    break;
                case 4:
                    System.out.println("enter item to remove:");
                    System.out.println("removed? " + fruits.remove(input.nextLine()));
                    break;
                case 5:
                    System.out.println("enter item to search:");
                    System.out.println("contains? " + fruits.contains(input.nextLine()));
                    break;
                case 6:
                    System.out.println("size: " + fruits.size());
                    break;
                case 7:
                    System.out.println("bye");
                    break;
                default:
                    System.out.println("invalid choice");
            }
            System.out.println("list: " + fruits);
        } while (option != 7);
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("please choose what program you wish to run:");
            Scanner input = new Scanner(System.in);
            System.out.println("1.function  2.array  3.collection  4.exit");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    function.menu();
                    break;
                case 2:
                    arrays a = new arrays();
                    a.s();
                    break;
                case 3:
                    Collection c = new Collection();
                    c.s();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("invalid choice");
            }
        } while (choice != 4);
    }
}
