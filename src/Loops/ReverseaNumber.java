package Loops;

import java.util.Scanner;

public class ReverseaNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = input.nextInt();
        int reversed = 0;
        int number  = 0;
        while(n!=0){
            number  = n%10;
            reversed = reversed*10+number;
            n = n/10;
        }
        System.out.println("The reversed number is "+reversed);
    }

}
