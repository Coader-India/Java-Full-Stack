import java.util.*;
class Types
{
	public static void main(String[] args)
	{
		try
		{
		  System.out.println("Hi");
          System.out.println(10/0);
          System.out.println("Hello");		  
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}