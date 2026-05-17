public class Co6
{
  public static void main(String[] args)
  {
    try
    {
        System.out.println(10/0);
    }
    catch(Exception e)
    {
        System.out.println("No can't be divided by zero");
    }
    finally
    {
        System.out.println("Database Clased");
    }
    finally
    {
        System.out.println("No Data");
    }
  }
}
