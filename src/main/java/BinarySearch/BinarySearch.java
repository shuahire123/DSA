package BinarySearch;

public class BinarySearch {
    public static void main(String[] args) {
    int ar[]={100,-3,-14,104,78,71};
    int target=-3;
    int index=search(ar,target);
    if(index>=0)
        {
            System.out.println("number is present in array at index "+index);
        }

    else
        {
            System.out.println("number is not present in array");
        }
    }
    static int search(int[]ar,int target)
    {   //sorting of array
        for(int i=0;i<=ar.length-1;i++)
        {
            for(int j=i+1;j<=ar.length-1;j++)
            {
                if(ar[j]<ar[i])
                {
                    int temp=ar[i];
                    ar[i]=ar[j];
                    ar[j]=temp;
                }
            }
        }
       /* int centre=(ar.length-1)/2;
        if(ar[centre]==target)
        {
            return centre;
        }
        else if(ar[centre]<target)
        {
            for(int i=centre;i<=ar.length-1;i++)
            {
                if(target==ar[i])
                {
                    return i;
                }
            }
        }
        else if(ar[centre]>target)
        {
            for(int i=centre;i>=0;i--)
            {
                if(target==ar[i])
                {
                    return i;
                }
            }
        }*/
        int start=0;
        int end=ar.length-1;
        while(start<=end)
        {   int mid=(start+end)/2;
            if(ar[mid]==target)
            {
                return mid;
            }
            else if(ar[mid]<target)
            {
                start=mid+1;
            }
            else if(ar[mid]>target)
            {
                end=mid-1;
            }
        }
        return -1;

    }
}
