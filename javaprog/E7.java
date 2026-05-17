public class E7
{
   public static void main(String[] args)
   {
     try
     {
        System.out.println(10/0); 
     }
     catch(Exception e)
     {
        System.out.println("A no. can't be divided by zero");
     }
     catch(ArithmeticException e)
     {
        System.out.println("A no. can not be divided by zero");
     }
   }    
}
