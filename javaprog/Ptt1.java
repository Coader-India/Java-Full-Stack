public class Ptt1 
{
   public static void main(String[] args)
   {
     try
     {
        System.out.println("India Is my Country");
        System.out.println(10/0);
        System.out.println("West Bengal");
     }
     catch(Exception e)
     {
        System.out.println("All Indian's are my brother and sister");
     }
     catch(ArithmeticException e)
     {
        System.out.println("Error : 404");
     }
   }    
}
