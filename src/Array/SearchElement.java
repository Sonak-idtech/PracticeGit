package Array;

import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        boolean flag = false;

        int[] arr = {1,2,3,4,5,0};
        for (int i=0;i< arr.length;i++)
        {
            if (arr[i]==n)
            {
              flag = true;
              break;
            }
        }
        if(flag==true){
            System.out.println("The number "+n+" is present in the array");
        }
        else{
            System.out.println("The number "+n+" is not present in the array");
        }
    }

}
