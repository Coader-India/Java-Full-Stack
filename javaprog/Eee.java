public class Eee 
{
   public static void main(String[] args)
   {
      try 
      {
         System.out.println("Hello");
         System.out.println(10/0);
         System.out.println("Hi");
      } catch (Exception e) 
      {
         System.out.println("A no. can not be dividef by zero");
      }
   } 
}
