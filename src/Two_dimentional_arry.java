import java.util.Scanner;

public class Two_dimentional_arry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks[][] = {
                {12, 34, 23},
                {56, 45, 78},
                {67, 90, 65},
        };
        System.out.println(marks[2][1]);
        int numbers[] = {1, 2, 3, 4};
        System.out.println(numbers[3]);
        for (int j = 0; j < marks.length; j++) {
            for (int i = 0; i < marks[j].length; i++) {
                System.out.print(marks[j][i] + " ");

            }
            System.out.println();
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }

    int[] student = new int[10];{
        System.out.println("enter student names");
        for (int i = 0;i<student.length;i++)
    {
        System.out.println(student[i] + " ");
    }
}
}
