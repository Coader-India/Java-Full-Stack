class prime
{
  public static void main(String args[])
   {
     int N=3,flag=0,i;
     for(i=1;i<=N;i++)
      {
         if(N%i==0)
          {
             flag++;
          }   
      }
          if(flag==2)
           {
              System.out.println(+N+"is a prime number");
           } 
           else
           {
              System.out.println(+N+"is 'NOT' a prime number");
           }
   }
}