public class mainclass2
{
    public static void main(String[] args)
    {
        rectangle sid = new rectangle();
        sid.lenght = 21;
        sid.breadth = 21;
        System.out.println("Length: " + sid.lenght);
        System.out.println("Breadth: " + sid.breadth);
        int area = sid.lenght + sid.breadth;
        System.out.println("Area is " + area);
    }
}