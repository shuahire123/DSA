package progarms;

public class CheckDigitsOfEvenNumber {
    public static void main(String[] args) {
        int[] nums={12,345,2,6,7896};
        checkEvenNumDigit(nums);
        checkDigitCount(nums);

    }
    static void checkEvenNumDigit(int[] nums)
    {
        for(int num:nums)
        {
            if(num%2==0)
            {   int digitCount=0;
                for (int digit = num; digit >0 ; digit=digit/10) {
                    digitCount++;
                }
                if (digitCount % 2 == 0) {

                    System.out.println(num+" Even num & num Of digits "+digitCount);
                }
            }
        }
    }
    static void checkDigitCount(int [] arr)
    {
        for(int a:arr)
        {
            if(Integer.toString(a).length()%2==0)
            {
                System.out.println(a);
            }
        }
    }
}
