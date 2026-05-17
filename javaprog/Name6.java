import java.util.*;
public class Name6
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String str=sc.nextLine();
		
		System.out.println("String         : "+str);
		System.out.println("Length         : "+str.length());
		System.out.println("2nd Charecter  : "+str.charAt(2));
		System.out.println("Index of 'S'   : "+str.indexOf('S'));
		System.out.println("Upper Case     : "+str.toUpperCase());
		System.out.println("Lower Case     : "+str.toLowerCase());
	}
}