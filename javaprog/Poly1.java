public class Poly1
{
	public void p1()
	{
		System.out.println("No Parameter");
	}
	public void p1(int a)
	{
		System.out.println("Integer Parameter: "+a);
	}
	public void p1(double a)
	{
		System.out.println("Double Parameter: "+a);
	}
	public static void main(String[] args)
	{
		Poly1 ob = new Poly1();
		ob.p1();
		ob.p1(100);
		ob.p1(10.0);
	}
}