package Pa1;
import java.util.*;
import org.hospital.mission.ent.Deta;
public class Paitient
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter Patient Naame:");
		String pn=sc.nextLine();
		System.out.println("Enter age of Mr. "+pn);
		int ag=sc.nextInt();
		System.out.println("Enter weight of Mr. "+pn);
		double wt=sc.nextDouble();
		
		Deta obj = new Deta();
		obj.scan(pn,ag,wt);
		obj.solu();
	}
}