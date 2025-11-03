package Methods;

public class isPrime {

    public static boolean isPrime(int n) {
        boolean flag = true;
        if (n <= 1) {
            flag = true;
        }
        for (int i = 2; i <= Math.sqrt(n); i ++) {
            if (n % i == 0) {
                flag=  false;
            }
        }
        return flag;
    }

}
