public class Sta2
{
  public static void main(String[] args)
  {
    fun1();
  }   
  public static void fun1()
  {
    System.out.println("Hi");
    fun2();
    //System.out.println("Hello");
  }
  public static void fun2()
  {
    System.out.println(10/0);
  }
}
