public class main
{
    public static void main(String[]args)
    {
        int si;
        student s1 = new student();
        s1.name = "Joe";
        s1.address = "New York";
        s1.age = 21;
        
        student s2 = new student();
        s2.name = "Mike";
        s2.address = "No";
        s2.age = 91;
        student s3 = new student();
        s3.name = "Miker";
        s3.address = "Npo";
        s3.age = 291;
        System.out.println("Student 1:");
        System.out.println("Name: " + s1.name);
        System.out.println("Age: " + s1.age);
        System.out.println("Address: " + s1.address);
        System.out.println("Student 2:");
        System.out.println("Name: " + s2.name);
        System.out.println("Age: " + s2.age);
        System.out.println("Address: " + s2.address);
         if (s1.age > s2.age && s1.age > s3.age) {
            System.out.println("Highest Age: " + s1.age);
        } 
        else if (s2.age > s1.age && s2.age > s3.age) {
            System.out.println("Highest Age: " + s2.age);
        } 
        else {
            System.out.println("Highest Age: " + s3.age);
        }
        
    }
}