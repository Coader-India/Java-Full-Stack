public class Exe
{
   public static void main(String[] args)
   {
     System.out.println("Hi");
     System.out.println(10/0);
     System.out.println("Hello");
   } 
   catch(Exception e)
   {
     System.out.println("A no. can't be divided by zero");
   }
}
