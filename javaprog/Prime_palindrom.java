import java.util.Scanner;
class Prime_palin
{
  public satic void main(String[]args)
   {
      int n,copy,rem,flg=0,sum=0;
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the number to check:");
      
      n=sc.nextInt();
      
      for(int i=1;i<n ;i++)
       {
          if(n%i==0)
           {
              flg++;
           }
       } 
       copy=n;
       while(copy!=0)
        {
          rem=copy%10;
          sum=sum*10+rem;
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