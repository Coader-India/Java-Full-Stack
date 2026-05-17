public class Ptt2 
{
  public static void main(String[] args)
  {
    try
    {
        System.out.println("Java is an object oriented Programming language");
        System.out.println(10/0);
        System.out.println("The Concept of OOPS came from C++");
    }
    catch(ArithmeticException e)
    {
        System.out.println("JAVA is a High Level Programming Language");
    }
    catch(Exception e)
    {
        System.out.println("Graphics Programming is possible in JAVA");
    }
  }    
}
