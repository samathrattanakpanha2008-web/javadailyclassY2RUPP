import java.util.Scanner;

public class function {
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

    public static int menu() {
        Scanner input = new Scanner(System.in);
        System.out.println("calculate area of rectangle");
        System.out.println("arae1: static method without parameter");
        System.out.println("area2: non-static method with parameter");
        System.out.println("area3: static method with parameter");
        System.out.println("area4: static method without parameter");
        System.out.println("Please select an option");
        System.out.println("1.area1");
        System.out.println("2.area2");
        System.out.println("3.area3");
        System.out.println("4.area4");
        System.out.println("5.exit");
        System.out.println("you may enter your choice here:");
        int option = input.nextInt();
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
        }
        return option;
    }

    public static void main(String[] args) {
        int option;
        do {
            option = menu();
        } while (option != 5);

    }

}
