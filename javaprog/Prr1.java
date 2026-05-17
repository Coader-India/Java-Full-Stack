import java.io.PrintWriter;

public class Prr1 
{
    public static void main(String[] args) 
    {
        try
        {
          PrintWriter pw = new PrintWriter("Sagnik.txt");
          pw.println("Student Details:");
          pw.println("Name : Sagnik Dutta");
          pw.println("Dept.: BCA");
          pw.println("Roll : 40");
          pw.close();
        }
        catch(Exception e)
        {
            System.out.println("File not found in the directory");
        }
    }   
}
