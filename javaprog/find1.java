import java.util.Scanner;
class Find
{
   public static void main(String[]args)
    {
      int n,copy,sum=0,rem;
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter a number:");

      n=sc.nextInt();
      
       copy=n;
       while(copy!=0)
        {
          rem=copy%10;
          sum=sum+10*rem;
          copy/=10;
        }
          if(sum==n)
          {
              System.out.println(n+"is a prime palindrom number");
          }
           else
          {
              System.out.println(n+"is 'NOT' a prime palindrom");
          } 

    }
}