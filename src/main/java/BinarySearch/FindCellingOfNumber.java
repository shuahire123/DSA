package BinarySearch;

public class FindCellingOfNumber {
    public static void main(String[] args) {
        int[] ar={10,12,13,14,16,17};
        int target =15;
        int cellingIndex=celling(ar,target);
        System.out.println("celling of "+target+" is "+ar[cellingIndex]);
        int floorIndex=floor(ar,target);
        System.out.println("floor of "+target+" is "+ar[floorIndex]);


    }
    static int celling(int[] ar,int target)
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
            if(ar[mid]<target)
            {
                start=mid+1;
            }
            else {
                end=mid-1;
            }
        }
        return start;

    }
    static int floor(int[] ar, int target)
    {
        int start=0;
        int end=ar.length-1;
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(ar[mid]<target)
            {
                start=mid+1;
            }
            else {
                end=mid-1;
            }
        }
        return end;

    }
}
