package LinearSearch;

import java.util.Arrays;

public class MinFromArray {
    static void minNumArray(int[] ar)
    {

        for(int i=0;i<=ar.length-1;i++)
        {
            for(int j=i+1;j<=ar.length-1;j++)
            {
                if(ar[i]>ar[j])
                {
                    int temp=ar[i];
                    ar[i]=ar[j];
                    ar[j]=temp;
                }
            }
        }
       // System.out.println(Arrays.toString(ar));
        System.out.println(ar[0]);
    }

    public static void main(String[] args) {
        int ar[]={4,-1,17,-77,13};
        minNumArray(ar);
    }
}
