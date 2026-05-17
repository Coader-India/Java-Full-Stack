import java.util.Scanner;
class  P
{
	int x,y;
      public void accept()
	  {
		Scanner sc= new Scanner(System.in);
        System.out.println("Enter two number's:");
        x=sc.nextInt();
        y=sc.nextInt();
	  }
}
class C1 extends P
{
	public void sub()
	{
	     System.out.println("Substraction of "+x+" and "+y+" is "+(x-y));	
	}
}
class C2 extends P
{
	public void mult()
	{
		System.out.println("The Multiplication of "+x+" and "+y+" is "+(x*y));
	}
}
public class HL1
{
	public static void main(String[] args)
	{
       C1 ob1 = new C1();
	   ob1.accept();
	   ob1.sub();
	   
	   C2 ob2 = new C2();
	   ob2.accept();
	   ob2.mult();
	}
}