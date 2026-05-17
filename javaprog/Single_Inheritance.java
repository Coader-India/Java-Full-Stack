import java.util.Scanner;
class Single_Inheritance
{
   void prime(int num)
   {
   int num,flag=0 , i;
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter  the number to check:");
   num = sc.nextInt();
   for(i=1;i<=num;i++)
   {
	   if(num % i == 2)
	   {
      flag++;
	   }
   }	   
   if(flag == 2)
   {
	   System.out.println(num+ " is a prime number");
   }
   else
   {
	   System.out.println(num+ " is 'NOT' a prime number");
   }
 }
}
public class Single_Inheritance2 extends Single_Inheritance
{
	public void palin(int copy)
	int  sum=0,dig;
	copy=num ;
	while(copy!=0)
	{
	   dig= copy % 10;
       sum = sum*10+dig;
       copy/=10;	   
	}
	if(sum==num)
	{
		System.out.println(num+ "is also a Palindrom Number");
	}
	else
	{
		System.out.println(num+ "is 'NOT' a Palindrom Number");
	}
	public static void main(String args[])
	{
		Single_Inheritance2 obj = new Single_Inheritance2();
		obj.prime(num);
		obj.palin(num);
	}
}