public class Ptt3 
{
   public static void main(String[] args)
   {
     try
     {
        System.out.println("West Bengal");
        System.out.println(10/0);
        System.out.println("Kolkata");
     }
     catch(ArithmeticException e)
     {
        System.out.println("a no. can't be divided by zero");
     }
     catch(ArithmeticException e)
     {
        System.out.println("A no. can't be divided by zero.(1)");
     }
   } 
}
