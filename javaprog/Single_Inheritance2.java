import java.util.Scanner;
class Single_Inheritance
{
   void prime(int num)
   {
   int flag=0;
   for(int i=1;i<=num;i++)
   {
	   if(num % i == 0)
	   
      flag++;
	   
   }	   
   if(flag == 2)
   
	   System.out.println(num+ " is a prime number");
   
   else
   
	   System.out.println(num+ " is 'NOT' a prime number");
   }
}
public class Single_Inheritance2 extends Single_Inheritance
{
	void palin(int num)
	{
		int original = num;
		int sum=0,dig;
	    
	while(num!=0)
	{
	   dig= num % 10;
       sum = sum*10+dig;
       num=num/10;	   
	}
	if(sum== original)
	
		System.out.println(original+ "is  a Palindrom Number");
	
	else
	
		System.out.println(original+ "is 'NOT' a Palindrom Number");
		
}	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
        System.out.println("Enter  the number to check prime :");
        int num = sc.nextInt();
		
		Single_Inheritance2 obj = new Single_Inheritance2();
		obj.prime(num);
		obj.palin(num);
	}
}