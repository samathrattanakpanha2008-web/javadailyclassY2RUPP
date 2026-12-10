import java.util.Scanner;

public class studentgrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name, rank = "-";
        int math, english, com;
        double avg, total = 0;
        char grade = '-', status = '-';
        System.out.println("name:");
        name = input.nextLine();
        System.out.println("math:");
        math = input.nextInt();
        System.out.println("english:");
        english = input.nextInt();
        System.out.println("com:");
        com = input.nextInt();
        total = (math + english + com);
        avg = total / 3.0;
        if (avg <= 100 && avg >= 90) {
            grade = 'A';
            rank = "excellent";
        } else if (avg <= 89 && avg >= 79) {
            grade = 'B';
            rank = "very good";
        } else if (avg <= 78 && avg >= 68) {
            grade = 'C';
            rank = ("impressive");
        } else if (avg <= 67 && avg >= 57) {
            grade = 'D';
            rank = ("good");
        } else if (avg <= 56 && avg >= 46) {
            grade = 'E';
            rank = "you need to try harder";
        } else if (avg <= 45 && avg >= 35) {
            grade = 'F';
            rank = "there always another chance dont give up";
        } else
            System.out.println("invalid number");
        if (avg > 50) {
            status = 'P';
        } else {
            status = 'F';
        }
        int highest = math;
        int lowest = math;
        if (english > highest) {
            highest = english;
        } else {
            lowest = math;
        }
        if (com > highest) {
            highest = com;
        } else if (com < lowest) {
            lowest = com;
        }

        System.out.println("========information display=========");
        System.out.println("1.name:" + name);
        System.out.println("2.total:" + total);
        System.out.println("3.average:" + avg);
        System.out.println("4.grade:" + grade);
        System.out.println("P=pass F=fail");
        System.out.println("your " + status);
        System.out.println("rank:" + rank);

        System.out.println("5. highest score:" + highest + " lowest score:" + lowest);
        input.close();
    }
}