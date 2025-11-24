//Write a Java program to create a Student class with name and marks.
// Create objects and print their data.
public class Marks {
    String name;
    int marks;

     void show() {
        System.out.println("Student \n" + name);
        System.out.println("Student marks \n" + marks);
    }
        public static void main (String[]args)
        {
            Marks s1 = new Marks();
            s1.name = "Diksha";
            s1.marks = 90;
            Marks s2 = new Marks();
            s2.name = "sakshi";
            s2.marks = 90;
            Marks s3 = new Marks();
            s3.name = "prajkta";
            s3.marks = 95;
            s1.show();
            s2.show();
            s3.show();
        }
    }

