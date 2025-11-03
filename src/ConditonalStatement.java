import com.sun.security.jgss.GSSUtil;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ConditonalStatement {

    public static void main(String[] args) {
       /* //Assignment 1
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a integer: ");
        int a = input.nextInt();
         if (a%2==0){
            System.out.println("Your input is even");
         }
         else{
            System.out.println("Your input is odd");
         }*/

        /*//Assignment 2
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a integer: ");
        int a = input.nextInt();
        if (a > 0){
            System.out.println("Your input is Positive");
        }
        else if (a < 0 ) {
            System.out.println("Your input is Negative");
        }
        else {
            System.out.println("Your input is Zero");
        }*/

        /*//Assignement 3
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = input.nextInt();
        System.out.println("Enter second number: ");
        int b = input.nextInt();
        if (a > b) {
            System.out.println("The first number is larger: " + a);
        }
        else if (a < b) {
            System.out.println("The second number is larger: " + b);
        }
        else  {
            System.out.println("Both numbers are equal");
        }*/

        /*//Assignement 4
        Scanner input = new Scanner(System.in);
        System.out.println("Enter student's score : ");
        int score = input.nextInt();
        if (score >=50) {
            System.out.println("Pass");
        }
        else {
            System.out.println("Fail");
        }*/
        //Assignement 5
        /*Scanner input = new Scanner(System.in);
        System.out.println("Enter a year");
        int year = input.nextInt();
        if ( year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println("a is a leap year");
        }
        else {
            System.out.println("a is not a leap year");
        }*/

        //Assignement 6
        /*Scanner input = new Scanner(System.in);
        System.out.println("Enter the score: ");
        int score = input.nextInt();
        if( score <= 100 &&  score >= 90 ){
            System.out.println("A!");
        }
        else if (score <= 89 && score >= 80 ){
            System.out.println("B!");
        }
        else if (score <= 79 && score >= 70 ){
            System.out.println("C!");
        }
        else if (score <= 69 && score >= 60 ){
            System.out.println("D!");
        }
        else {
            System.out.println("F!");
        }*/

        /*//Assignement 7
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a1 = input.nextInt();
        System.out.println("Enter second number: ");
        int b1 = input.nextInt();
        System.out.println("Enter third number: ");
        int c1 = input.nextInt();

        if ( a1 > b1 && a1 > c1 ){
            System.out.println("First number is greater number: " + a1);
        }
        else if (b1 > a1 && b1 > c1 ){
            System.out.println("Second number is greater number: " + b1);
        }
        else if (c1 > a1 && c1 > b1 ){
            System.out.println("Third number is greater number: " + c1);
        }*/

       /* //Assignement 8
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = input.nextInt();
        System.out.println("Enter second number: ");
        int b = input.nextInt();
        System.out.println("Enter the operator(+, -, *, /)");
        char operator = input.next().charAt(0);
        switch (operator) {
            case '+' -> System.out.println("The result is " + (a + b));
            case '-' -> System.out.println("The result is " + (a - b));
            case '*' -> System.out.println("The result is " + (a * b));
            case '/' -> System.out.println("The result is " + (a / b));
        }*/

        /*//Assignement 9
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the day of week: ");
        int day = input.nextInt();
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid day");
        }*/

       //Assignement 10
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the total purchase amount: ");
        int a = input.nextInt();

        if (a >= 1000){
            System.out.println("Total discount is 20%: " + (a * 0.20));
        }
        else if (a > 500 && a < 999){
            System.out.println("Total discount is 10%: " + (a * 0.10));
        }
        else {
            System.out.println("Total discount is 0% ") ;
        }

    }

}
