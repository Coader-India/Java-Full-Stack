import java.util.*;
class Inher
{
    int[] arr;
    int n;
    public static void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements you want to keep in an array:");
        n=sc.nextInt();

        System.out.println("Enter " +n+ " elements:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
    }  
}
class Inher1 extends Inher
{
    public void display()
    {
        for(int i=0;i<n;i++)
        {
            System.out.println("arr["+i+"]= " +arr[i]);
        }
    }
}
class Inher2 extends Inher1
{
    int curr;
    int prev;
  public void Ins_sort()
  {
     for(int i=1;i<n-1;i++)
     {
         curr=arr[i];
         prev=i-1;
         while(prev=>0 && arr[prev] > curr )
         {
            arr[prev+1]=arr[prev];
            prev--;
         }
         arr[prev+1]=curr;
     }
  }
}
public class Inher6 
{
   public static void main()
   {
     
   }    
}
