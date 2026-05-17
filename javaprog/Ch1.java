public class Ch1 
{
  public static void main(String[] args) 
  {
    try
    {
      System.out.println("Hello");
      Thread.sleep(1000);
    }
    catch(InterruptedException e)
    {
      System.out.println("Message got Interrupted");
    }
  }   
}
