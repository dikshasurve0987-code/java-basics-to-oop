import java.util.Scanner;

public class Single_array {
    public static void main(String[] args)
    {
        //step1
        Scanner sc=new Scanner(System.in);
        String[] name=new String[5];
        int[] stud_marks=new int[5];

        //step2
        System.out.println("enter student name and marks");
        //System.out.println("enter student marks");
        for(int i=0;i<5;i++) {
            //use for getting input
            System.out.println("enter student name");
            name[i] = sc.nextLine();
            System.out.println("enter student marks");
            stud_marks[i] = sc.nextInt();
           sc.nextLine();
        }
        System.out.println("*****************Student marksheet************");
        for(int i=0;i<5;i++) {
            System.out.println(name[i] + "\t-"+ stud_marks[i]);
        }
            sc.close();
    }
}
