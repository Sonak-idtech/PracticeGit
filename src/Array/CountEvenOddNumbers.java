package Array;

public class CountEvenOddNumbers {
    public static void main(String[] args) {
        int[] arr = {3, 4, 6, 7, 9, 12};
        int countOdd = 0;
        int countEven = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                countEven++;
            }
            else if (arr[i] % 2 != 0) {
                countOdd++;
            }
        }

        System.out.println("Count of Even number : " + countEven);
        System.out.println("Count of Odd number : " +countOdd);
    }

}
