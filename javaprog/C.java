class A
{
  String s="Parent"; 
}
class B extends A
{
  String s="Child";
  public static void f1()
  {
     System.out.println(s);
     System.out.println(this.s);
     System.out.println(super.s);
  }
}
public class C
{
   public static void main(String[] args)
   {
      B obj = new B();
	  obj.f1();
   }
}