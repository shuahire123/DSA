package progarms;

public interface Max_from_2d_array {
    public static void main(String[] args) {
        int[][] arr={{12,13,14,15},{-1,-2,-4},{101,102,103,104,05},{45,555,88}};

        System.out.println( maxFromArray(arr));
    }
    static int maxFromArray(int[][]arr)
    {
        int max=Integer.MIN_VALUE;
        for(int[] ar:arr)
        {
            for(int a:ar)
            {
                if(a>max)
                {
                    max=a;
                }
            }
        }
        return max;
    }
}
