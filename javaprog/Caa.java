public class Caa 
{
  public static void main(String[] args)
  {
   try 
   {
     System.out.println("St1");
     System.out.println(10/0);
     System.out.println("St2");
   }    
   catch(NullPointerException e)
    {
      System.out.println("St3");
    }
    System.out.println("St4");
 }  
}
