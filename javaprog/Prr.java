public class Prr 
{
    public static void main(String[] args)
    {
      try
      {
        System.out.println("I am from Bolpur");
        Thread.sleep(1000);
      }
      catch(Exception e)
      {
        System.out.println("Message got interrupted");
      }
    }
}
