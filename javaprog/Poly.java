public class Poly
{
  public void f1()
  {
	  System.out.println("No Parameter");
  }
   /*public void f1(int a)
  {
	  System.out.println("Int Parameter :"+a);
  }*/
  public void f1(double b)
  {
	  System.out.println("Double Parameter :"+b);
  }
  public static void main(String[] args)
  {
	  Poly obj = new Poly();
	  obj.f1();
	  obj.f1(10);
	  obj.f1(20.9);
	  obj.f1('A');
  }
} 