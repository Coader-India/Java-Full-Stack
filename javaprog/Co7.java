public class Co7
{
  public static void main(String[] args)
  {
    try
    {
       System.out.println(10/0);
    }
    System.out.println("Hi");
    catch(Exception e)
    {
        System.out.println("Error 404");
    }
  }    
}
