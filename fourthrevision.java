import java.util.Scanner;

public class fourthrevision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int score;
        String name;
        char grade;
        System.out.println("input name:");
        name = input.nextLine();
        System.out.println("input score:");
        score = input.nextInt();
        if (score <= 100 && score >= 90) {
            grade = 'A';
        } else if (score <= 89 && score >= 80) {
            grade = 'B';

        } else if (score <= 79 && score >= 70) {
            grade = 'C';
        } else if (score <= 69 && score >= 60) {
            grade = 'E';
        } else
            grade = 'F';
        System.out.println("=======student informatuon===========");
        System.out.println("name:" + name);
        System.out.println("your score:" + score + "your grade:" + grade);
        input.close();

    }

}