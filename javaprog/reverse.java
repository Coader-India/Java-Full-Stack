class Rceverse
{
  public static void main(String args[])
   {
      int A=132;
      int temp=A;
      int rev,sum=0;
      while(temp!=0) 
       {
          rev=temp%10;
          sum=sum*10+rev;
          temp/=10;
       }
         System.out.println("The Reverse of"+A+" is "+sum);
   } 
}