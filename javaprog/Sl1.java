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
public class SL1 extends I2
{
	public static void main(String[] args)
	{
	    Scanner sc= new Scanner(System.in);
        System.out.println("Enter two number's:");
        int a=sc.nextInt();
        int c=sc.nextInt();

        SL1 obj = new SL1();
		obj.add(a,c);
        obj.sub(a,c);		
	}
}