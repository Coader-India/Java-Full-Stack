class Pal {

    static int x = 5;

    static {
        x += 5;
    }

    Pal() {
        x += 5;
    }

    public static void main(String[] args) {
        Pal t1 = new Pal();
        Pal t2 = new Pal();

        System.out.println(x);
    }
}