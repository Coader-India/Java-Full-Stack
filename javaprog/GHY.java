import java.util.*;
public class GHY
{
	public static void main(String[] args)
	{
		try
		{
        System.out.println("Hello");		
        System.out.println(10/0);		
        System.out.println("Guys");
	}
        catch(ArithmeticException e)
	     {
	    	System.out.println("A no. can't be divided by zero");
	     }
    } 
}