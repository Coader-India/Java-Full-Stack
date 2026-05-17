class Inheritance
{
	int z;
	public void addition(int x , int y)
	{
		z= x + y;
		System.out.println("The sum of the given number:"+z);
	}
	public void Substraction(int x , int y)
	{
		z=x - y;
		System.out.println("The difference between the given number:"+z);
	}
}
class My_Inheritance extends Inheritance
{
	public void multiplication(int x, int y)
	{
		z= x * y;
		System.out.println("The product of the given number :" +z);
	}
}
public class My_Inheritance1 extends My_Inheritance
{
	 public void division(int x, int y)
	 {
		 z=x/y;
		 System.out.println("The division is : " +z);
	 }
	 public static void main(String args [])
	{
		int a = 20 ,b =10;
		My_Inheritance1 demo = new My_Inheritance1();
		demo.addition(a , b);
		demo.Substraction(a , b);
		demo.multiplication(a,b);
		demo.division(a,b);
	}
}
