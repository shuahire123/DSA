package progarms;

public class SearchElemenent {
    public static void main(String[] args) {
        int[][] arr ={{101,22,44,5},{13,11,7},{11,22,33,44,55},{77,88}};
        int target =170;
        boolean res=check(arr,target);
        System.out.println(res);
    }
    static boolean check(int[][] arr,int target)
    {
        for(int[] ar:arr)
        {
            for(int num:ar)
            {
                if(num==target)
                {
                    return true;
                }
            }
        }
        return false;
    }
}
