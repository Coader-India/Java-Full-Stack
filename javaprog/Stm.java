import java.util.*;
public class Stm
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name:");

        String st=sc.nextLine();
    
        System.out.println("Enter a integer from 0-"+(st.length()));
        int Num=sc.nextInt();
        

        System.out.println("Name : "+st);
        System.out.println("Length : "+st.length());
        System.out.println("Charecter at position "+Num+" is :"+st.charAt(Num));
        System.out.println("Index position of 't' is : "+st.indexOf('t'));
    }
}