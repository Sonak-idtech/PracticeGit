package Array;

import java.util.Arrays;

public class CopyArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int[] copyArr = new int[arr.length];
        System.out.println("Arr is: "+ Arrays.toString(arr));
        for (int i=0;i<arr.length;i++){
            copyArr[i]=arr[i];
        }
        //int [] copy = Arrays.copyOf(copyArr,copyArr.length);
        //System.out.println("Copy array is: "+ Arrays.toString(copy));
        System.out.println("Copy arr is: "+ Arrays.toString(copyArr));
    }

}
