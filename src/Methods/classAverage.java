package Methods;

public class classAverage {
    public static double average(int... numbers){
        int sum=0;
        for(int i=0;i<numbers.length;i++){
            sum+=numbers[i];
        }
        double avg=(double)sum/numbers.length;
        return avg;
    }

}
