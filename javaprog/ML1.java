import java.util.Scanner;
class  I1
{
      public void add(int x,int y)
	  {
		  System.out.println("The Addition of "+x+" and "+y+" is "+(x+y));
	  }
}
class I2 extends I1
{
	public void sub(int x,int y)
	{
	     System.out.println("The Substraction of "+x+" and "+y+" is "+(x-y));	
	}
}
class I3 extends I2
{
	public void mult(int x,int y)
	{
		System.out.println("The Multiplication of "+x+" and "+y+" is "+(x*y));
	}
}
public class ML1 extends I3
{
	public static void main(String[] args)
	{
	    Scanner sc= new Scanner(System.in);
        System.out.println("Enter two number's:");
        int a=sc.nextInt();
        int c=sc.nextInt();

        ML1 obj = new ML1();
		obj.add(a,c);
        obj.sub(a,c);	
        obj.mult(a,c);		
	}
}