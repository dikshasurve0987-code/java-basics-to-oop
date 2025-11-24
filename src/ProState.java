import java.util.Scanner;

public class ProState {
    Scanner sc=new Scanner(System.in);
    void takeName()
    {
        System.out.println("enter student name");
        String studentName=sc.nextLine();
        System.out.println("Student name is\t"+studentName);
    }
    void takeAge(){
        System.out.println("enter student age");
        int studentAge=sc.nextInt();
        System.out.println("student age is\t"+studentAge);
    }
    public static void main(String[] args)
    {
        ProState obj=new ProState();
        obj.takeName();
        obj.takeAge();
    }

}

