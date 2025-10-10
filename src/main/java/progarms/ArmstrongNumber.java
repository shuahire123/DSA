package progarms;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Number ");
        Armstorng(sc.nextInt());
    }
    static void Armstorng(int num)
    {   int expectedSum=num;
        int ActualSum=0;
        while(num>0)
        {
            int rem=num%10;
            ActualSum=ActualSum+(rem*rem*rem);
            num=num/10;
        }
        if(ActualSum==expectedSum)
        {
            System.out.println("Given number is armstrong number"+num);
        }
        else
        {
            System.out.println("Given number is not armstrong number"+num);

        }
    }
}
