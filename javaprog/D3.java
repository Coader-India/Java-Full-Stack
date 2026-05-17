public class D3 
{
  public static void main(String[] args)
  {
    try
    {
        System.out.println("West Bengal");
        System.out.println(10/0);
        System.out.println("Birbhum");
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());// This only prints the defination.
    }
  }    
}
