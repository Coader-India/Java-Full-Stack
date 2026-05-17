public class F 
{
  public static void main(String[] args)
  {
    try
    {
        System.out.println(10/0);
    }
    catch(NullPointerException e)
    {
        System.out.println("Opps not match");
    }
    finally
    {
        System.out.println("Database Closed");
    }
  }  
}
