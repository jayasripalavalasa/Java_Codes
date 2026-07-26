
import java.util.*;
class InvalidPasswordException extends Exception
{
   public  InvalidPasswordException(String p)
    {
       super(p);
    }
}
public class Password
{
    public static void main(String[] args)throws InvalidPasswordException  {
     String str;
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter password");
     str=sc.nextLine();
        char c[]=str.toCharArray();
     int j=0;
     for(int i=0;i<str.length();i++)
     {
        if(c[i]>='a'&&c[i]<='z')
        {
            continue;
        }
        else{
           j=1;
            throw new InvalidPasswordException("Invalid");

        }
     }
     if(j==0)
     {
        System.out.println("correct password");
     }
        
        
    }
}
