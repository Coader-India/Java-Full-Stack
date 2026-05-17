import java.util.Scanner;
class Constractor1
{
	Constractor1()
	{
		int original,rel,rem;
		rel=0;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number to check :");
		
		int num=sc.nextInt();
		original = num;
		while(num!=0)
		{
			rem=num%10;
			rel = rel+(rem*rem*rem);
			num = num /10;
		}
		if(rel == original)
		 
	 System.out.println(original+ " is an armstrom number");
	 else
     System.out.println(original+ " is 'NOT' an armstrom number");		 
	}
	public static void main(String[]args)
	{
		Constractor1 obj = new Constractor1();
	}
}
