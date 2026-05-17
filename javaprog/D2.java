public class D2
{
  public static void main(String[] args)    
  {
    try
    {
        System.out.println("Bharat");
        System.out.println(10/0);
        System.out.println("West Bengal");
    }
    catch(Exception e)
    {
        System.out.println(e.toString());// Only prints te exception name and defination.
    }
  }
}
