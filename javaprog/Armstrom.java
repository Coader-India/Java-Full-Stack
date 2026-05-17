class Armstrom
{ 
   public static void main()
    {
      int n=153;
      int rem,sum=0,copy;
      copy=n;
      while(copy!=0)
       {
          rem=copy%10;
          sum+=(rem*rem*rem);
          copy/=10;
       }
       if(sum==n)
        {
           System.out.println(+n+" is an armstrom number"); 
        }
        else
        {
           System.out.println(+n+" is'NOT' an armstrom number");      
        }
    } 
}