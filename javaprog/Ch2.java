import java.io.PrintWriter;

public class Ch2
{
  public static void main(String[] args)
  {
    try
    {
     PrintWriter pw=new PrintWriter("jjj.txt");
     pw.println("I am from Bolpur");
     pw.close();
    }
    catch(Exception e)
    {
       System.out.println("File not found in the directory");
    }
  }   
}
