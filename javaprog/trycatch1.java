import java.util.*;
class Trycatch1
{
	public static void main(String[] args)
	{
		try
		{
		   System.out.println("Hi");
           System.out.println(10/0);
		   System.out.println("Good Morning");
		}
		catch(NullPointerException e)
		{
			System.out.println("A no. can't be devided by zero");
		}
		System.out.println("Bye Bye");
	}
}                                           