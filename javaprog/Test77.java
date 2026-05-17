import java.util.*;

// Parent class
class P1 {
    int a, b;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        a = sc.nextInt();
        b = sc.nextInt();
    }
}

// Child class 1
class C1 extends P1 {
    public void add() {
        System.out.println("Addition = " + (a + b));
    }
}

// Child class 2
class C2 extends P1 {
    public void sub() {
        System.out.println("Subtraction = " + (a - b));
    }
}

// Main class
public class Test77 {
    public static void main(String[] args) {

        C1 obj1 = new C1();
        obj1.input();
        obj1.add();

        C2 obj2 = new C2();
        obj2.input();
        obj2.sub();
    }
}