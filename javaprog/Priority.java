public class Priority
{
	public void P()
		{
			System.out.println("No Parameter");
		}
		public void  P(int a)
		{
			System.out.println("Int Parameter");
		}
		public void  P(double b)
		{
			System.out.println("Double Parameter");
		}
	public static void main(String[] args)
	{
		Priority ob = new Priority();
		ob.P();
		ob.P(10);
		ob.P(10.09);
	}
}