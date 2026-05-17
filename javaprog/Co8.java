public class Co8 
{
   public static void main(String[] args)
   {
    try
    {
       System.out.println(10/0);
    }
    catch(Exception e)
    {
        System.out.println(" A no. can't be divided by zero");
    }
    System.out.println("hiii");
    finally
    {
        System.out.println("Database Closed");
    }
   } 
}
