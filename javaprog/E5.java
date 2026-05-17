public class E5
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
        System.out.println(e.toString()); // will print the exception object i.e Exception Name and Defination
     }
   }    
}
