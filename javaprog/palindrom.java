class Palindrom
{
  public static void main(String args[])
   {
      int N=151;
      int Copy=N;
      int sum=0;
      int i,rem;
      while(Copy!=0)
       {
          rem=Copy%10;
          sum=sum*10+rem;
          Copy/=10;
       } 
     if(sum==N) 
       {
          System.out.println(+N+" is a palindrom Number");
       }
       else
       {
          System.out.println(+N+" is 'NOT' a palindrom number");
       }
   }
}