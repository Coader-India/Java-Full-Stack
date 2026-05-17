import java.io.*;
class Cheked1
{
  public static void main(String[] args)
  {
	     try
		 {
	     PrintWriter pw=new PrintWriter("abc.txt");
	     pw.println("Hellow");
		 }
         catch(FileNotFoundException e)
		 {
             System.out.println("File not Found bro!!");
		 }			 
  }
}
