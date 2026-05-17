import java.util.Scanner;
class Rev
{
   public static void main(String[]args)
   {
	   int num,rem,sum=0;
       Scanner sc=new Scanner(System.in);
	   System.out.println("Enter the number :");
	    
		num=sc.nextInt();
		int original = num;
		while(num!=0)
		{
			rem=num%10;
			sum= sum*10 +rem;
			num = num/10;
		}
		System.out.println("The reverse of " +original+ " is " +sum);
   }	   
}