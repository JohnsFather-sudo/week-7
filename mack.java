public class mack
{
    public static void main(String[] args)
    {
        employee s1 = new employee();
        s1.id = 1;
        s1.name = "Joe";
        s1.salary = 211221;
        
        employee s2 = new employee();
        s2.name = "Mike";
        s2.id = 2;
        s2.salary = 912222;
        employee s3 = new employee();
        s3.name = "Miker";
        s3.id = 3;
        s3.salary = 291.10;
         if (s1.salary > s2.salary && s1.salary > s3.salary)
         {
            System.out.println("Highest salary: " + s1.salary);
        } 
        else if (s2.salary > s1.salary && s2.salary > s3.salary) {
            System.out.println("Highest salary: " + s2.salary);
        } 
        else {
            System.out.println("Highest salary: " + s3.salary);
        }
    }
}