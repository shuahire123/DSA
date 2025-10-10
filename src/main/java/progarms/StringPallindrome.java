package progarms;

import java.util.Scanner;

public class StringPallindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
       checkPallundrome(sc.next());
    }
    static void checkPallundrome(String str)
    {   String rev = "";
        for(int i=str.length()-1;i>=0;i--)
        {
            rev=rev+str.charAt(i);
        }
        if(str.equals(rev))
        {
            System.out.println("String is pallindrome "+str);
        }
        else {
            System.out.println("String is not pallindrome "+str);
        }
    }
}
