public class D1 
{
 public static void main(String[] args)
 {   
  try
  {
    System.out.println("India");
    System.out.println(10/0);
    System.out.println("West Bengal");
  }    
  catch(Exception e)
  {
     e.printStackTrace();
  }
 }
}
