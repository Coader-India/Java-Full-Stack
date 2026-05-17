public class E9
{
   public static void main(String[] args)
   {
     try
     {
        System.out.println(10/0);
     }
     catch(ArithmeticException e)
     {
        System.out.println("A no. can't be divided by zero.");
     }
     catch(ArithmeticException e)
     {
        System.out.println("A no. can't divided by zero");
     }
   }    
}
