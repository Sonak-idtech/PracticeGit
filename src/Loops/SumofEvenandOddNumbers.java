package Loops;

import java.util.Scanner;

public class SumofEvenandOddNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = input.nextInt();
        int sumOfEven = 0;
        int sumOfOdd = 0;
        for (int i = 1; i <= n; i++){
            if (i % 2 == 0){
                sumOfEven += i;
            }
            else {
                sumOfOdd += i;

            }
        }
        System.out.println("Sum Of Even numbers:"+sumOfEven);
        System.out.println("Sum Of Odd numbers:"+sumOfOdd);
    }

}
