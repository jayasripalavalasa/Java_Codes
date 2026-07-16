import java.util.*;
public class Bubble
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int a[]=new int[size];
        System.out.println("Enter array elements");
        for(int i=0;i<size;i++)
        {
         a[i]=sc.nextInt();
        }
        for(int i=0;i<size-1;i++)
        {
            for(int j=0;j<size-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
              int temp=a[j];
              a[j] =a[j+1];
              a[j+1]=temp;
                }
            }
             }
            System.out.println("the sorted array is:");
            for( int i=0;i<size;i++)
            {
            System.out.println(a[i]);
            }
        }
}

    
