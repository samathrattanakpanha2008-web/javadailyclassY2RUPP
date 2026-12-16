import java.util.Scanner;

public class javarevision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("how many student");
        int n = input.nextInt();
        input.nextLine();

        String[] name = new String[n];
        int[] id = new int[n];
        char[] sex = new char[n];

        for (int i = 0; i < n; i++) {
            System.out.println("student " + (i + 1) + ":");

            System.out.println("input name:");
            name[i] = input.nextLine();

            System.out.println("input id:");
            id[i] = input.nextInt();

            System.out.println("input sex:");
            sex[i] = input.next().charAt(0);
            input.nextLine();
        }
        for (int i = 0; i < n; i++) {
            System.out.println("student" + (i + 1) + ":");
            System.out.println("name:" + name[i]);
            System.out.println("id" + id[i]);
            System.out.println("sex" + sex[i]);
        }

        input.close();
    }
}