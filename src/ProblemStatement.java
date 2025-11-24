import java.util.Scanner;

public class ProblemStatement {
    void takeName(String name){
        System.out.println("student name is "+name);
    }
    void  takeAge(int age) {
        System.out.println("student age is " + age);
    }
        public static void main(String []args) {
            ProblemStatement obj = new ProblemStatement();
            Scanner sc = new Scanner(System.in);
            System.out.println("enter student name");
            String studentName = sc.nextLine();
            System.out.println("enter student age");
            int age = sc.nextInt();
            obj.takeName(studentName);
            obj.takeAge(age);


        }
    }

