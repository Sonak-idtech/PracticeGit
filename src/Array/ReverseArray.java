package Array;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        /*int[] reversed = new int[arr.length];
       for(int i = 0; i < arr.length; i++){
           reversed[i] = arr[arr.length - i - 1];
       }
       for(int i = 0; i < arr.length; i++){
           System.out.print(reversed[i] + " ");
       }*/
        for (int i = 0; i < arr.length/2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }

}
