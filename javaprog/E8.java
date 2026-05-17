public class E8 
{
   public static void main(String[] args)
   {
     try
     {
        System.out.println(10/0); 
     }
     catch(ArithmeticException e)
     {
        System.out.println("A no. can't be divided by zero");
     }
     catch(Exception e)
     {
        System.out.println("A no. can't be divided by zero");
     }
   }    
}
