package BinarySearch;

import javax.imageio.stream.ImageInputStream;

public class FindSmallestCharcterGreaterThan {
    static int search(char[] ar,char target)
    {
        int start=0;
        int end=ar.length-1;

        while(start<=end)
        {
            int mid=(start+end)/2;
            if(ar[mid]==target)
            {
                return mid;
            }
            else if (ar[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }

        }
        return end;
    }

    public static void main(String[] args) {
        char[] ar={'a','b','d','e'};
        char target='c';
       int index= search(ar,target);
        System.out.println(ar[index]);
    }
}
