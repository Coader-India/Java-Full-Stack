import java.util.*;
class In
{
   static int a,b;
  public static void Input()
  {
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter two integer's");
	  
	  a = sc.nextInt();
	  b = sc.nextInt();
  }
}
public class Cm3 extends In
{
	public static void Output()
	{
		System.out.println("Sum= "+(a+b));
	}
	public static void main(String[] args)
	{
		Input();
		Output();
	}
		
}