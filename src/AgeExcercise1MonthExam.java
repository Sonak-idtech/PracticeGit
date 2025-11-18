import java.util.Scanner;

public class AgeExcercise1MonthExam {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String firstName = input.nextLine();
        int age = input.nextInt();

        if (age < 18) {
            System.out.println("Access denied, " + firstName);
        }
        else {
            System.out.println("Welcome, " + firstName);
        }
    }

}
