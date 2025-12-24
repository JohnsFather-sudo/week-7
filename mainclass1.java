
/**
 * Write a description of class mainclass1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class mainclass1
{
    public static void main(String [] args)
    {
    laptop a1 = new laptop();
        a1.brand = "lenovo";
        a1.ram =8;
        a1.price = 20000;
        
        laptop s2 = new laptop();
        s2.brand= "HP";
        s2.ram = 12;
        s2.price= 50000;
        laptop s3 = new laptop();
        s3.brand = "Dell";
        s3.ram = 24;
        s3.price = 60000;
         if (a1.ram > 8)
         {
            System.out.println("ram is greater than 8: " + a1.ram);
        } 
        else if (s2.ram > 8) {
            System.out.println("ram is greater than 8 " + s2.ram);
        } 
        else {
            System.out.println("ram is greater than 8: " + s3.ram);
        }
    }
}