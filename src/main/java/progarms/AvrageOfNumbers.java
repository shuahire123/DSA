package progarms;

public class AvrageOfNumbers {
    public static void main(String[] args) {
        int ar[]={10,11,21,21,32};
        System.out.println(avg(ar));
    }
    static double avg(int[] ar)
    {
        double avg = 0;
        for (int a : ar) {
            int sum = 0;
            sum += a;
            int numbers = ar.length - 1;
            avg = (double) sum / numbers;

        }
        return avg;
    }
}
