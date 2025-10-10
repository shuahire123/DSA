package BinarySearch;

import java.util.Arrays;

public class FindFirstLastPostionOfElementInArray {
    static int search(int[]ar, int target, boolean findStartIndex)
    {     int ans=-1;
        int start=0;
        int end=ar.length-1;
        while(start<=end)
        {   int mid=(start+end)/2;
            if(ar[mid]==target)
            {   ans=mid;
                //first found occurance
                if(findStartIndex)
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }

                //last found occurance
            }
            else if(ar[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }

        }
        return  ans;
    }
    static int[] FirstlastIndex(int []ar,int target)
    {
        int[] ans={-1,-1};
        int start= search( ar,target,true);
        int end =search(ar,target,false);
        ans[0]=start;
        ans[1]=end;
        return ans;
    }

    public static void main(String[] args) {
        int[]ar={1,2,2,2,2,2,3,4,5,6};
        int target=2;
        int[] index=FirstlastIndex(ar,target);
        System.out.println(Arrays.toString(index));
    }
}
