package LinearSearch;

public class SearchSrtingUsingIndex {

    static int searchChar(String str,char target)
    {
        if(str==null||str.isEmpty())
        {
            return -1;
        }
        for(int index=0;index<=str.length()-1;index++)
        {
            if(str.toLowerCase().charAt(index)==Character.toLowerCase(target))
            {
                return index;
            }
        }
        return -1;
    }
    static int searchChar1(String str,char target,int start, int end)
    {
        if(str==null||str.isEmpty())
        {
            return -1;
        }
        for(int index=start;index<=end;index++)
        {
            if(str.toLowerCase().charAt(index)==Character.toLowerCase(target))
            {
                return index;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        String str="shubham";
        char target='k';
        if(searchChar1(str,target,1,4)<0)
        {
            System.out.println("character is not present in string "+target);
        }
        else
        {
            System.out.println("character is present at index "+searchChar1(str,target,1,4));
        }
    }
}

