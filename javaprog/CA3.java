import java.util.*;
class Inherit
{
   int a,b;
   public void accept()
   {
	   Scanner sc= new Scanner(System.in);
	   System.out.println("Enter two integer's:");
	   
	   a=sc.nextInt();
	   b=sc.nextInt();
   }
}
public class  CA3 extends Inherit
{
	public void add()
	{
	   System.out.println("The Addition of "+a+" and "+b+" is "+(a+b));
	}
	public static void main(String[] args)
	{
		CA3 obj = new CA3();
		obj.accept();
		obj.add();
	}
}
