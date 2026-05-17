class Swit
{
    void main(int floor, double price)
    {
        double dis = 0.0;
        switch(floor)
        {
            case 0:
            case 1:
                dis = 10.0;
                break;
            case 2:
            case 3:
                dis = 0.0;
                break;
            case 4:
            case 5:
                dis = 15.0;
                break;
            case 6:
            case 7:
            case 8:
                dis = 20.0;
                break;
            case 9:
            case 10:
                dis = 25.0;
                break;
            default:
            System.out.println("Invalid Floor Number no amount is to be paid.");
        }
        double amt = price - (price * dis/100);
        System.out.println("Final amount to be paid = Rs." +amt);
    }
}