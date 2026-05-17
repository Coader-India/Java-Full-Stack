public class Ch3
{
   public static void main(String[] args)
   {
    try
    {
     System.out.println("Hi");
     System.out.println(10/0);
     System.out.println("Bye");
    }
    catch(Exception e)
    {
        System.out.println("A no. can't be divided by zero");
    }
   }    
}
