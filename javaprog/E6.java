public class E6
{
   public static void main(String[] args)
   {
     try
     {
        System.out.println("Good Morning");
        System.out.println(10/0); 
        System.out.println("Hi");
     }
     catch(ArithmeticException e)
     {
        System.out.println(e.getMessage()); // will print the exception object i.e Exception Defination
     }
   }    
}
