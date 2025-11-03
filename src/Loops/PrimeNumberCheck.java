package Loops;

import java.util.Scanner;

public class PrimeNumberCheck {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        boolean isPrime = true;
        int i=2;
        if (number <=1) {
            isPrime = false;
        }
        else {
            while (i < number) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
                i++;
            }
        }
        if (isPrime) {
            System.out.println(number + " is Prime number");
        }
        else {
            System.out.println(number + " is not Prime number");
        }
    }

}
