public class E1 
{
    public static void main(String[] args)
    {
        try
        {
            System.out.println("Hii");
            System.out.println("Hello");
            System.out.println(10/0);
            System.out.println("HUIII");
        }
        catch(ArithmeticException e)
        {
            System.out.println("A no. can't be divided by zero");
        }   
    }
}
