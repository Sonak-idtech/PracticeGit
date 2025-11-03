package Methods;

public class MultiplicationTable {
    public static void printTable(int n){
        int multiply= 0;
        for (int i=1; i<=10; i++){
            multiply= i * n;
            System.out.println(n + "x" + i + "=" + multiply);
        }
       // return multiply+"";
    }
}
