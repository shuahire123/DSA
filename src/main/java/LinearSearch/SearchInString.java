package LinearSearch;

public class SearchInString {
    public static void main(String[] args) {
        String str="shubhAm";
        char target='k';
        System.out.println(searchChar(str,target));
    }
    static boolean searchChar(String str,char target)
    {   if(str.length()==0)
    {
        return false;
    }
        for(char c:str.toLowerCase().toCharArray())
        {
            if(c==target)
            {
                return true;
            }
        }
            return false;
    }
}
