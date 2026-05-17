import java.util.Scanner;
public class Strq
{
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your name:");
		
		String str =sc.nextLine();
		System.out.println("String :"+str);
		System.out.println("Length :"+str.length());
		System.out.println("Charecter present at 2nd position :"+str.charAt(2));
		System.out.println("Index position of 'a' :"+str.indexOf('a'));
	}
}