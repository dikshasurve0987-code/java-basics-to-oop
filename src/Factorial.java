import java.util.Scanner;

public class Factorial {
    /*public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int num = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }
            System.out.println("fact\t" + num + "\tis\t" + fact);

        }
    }*/

        /*public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter number:");
            int num = sc.nextInt();
            int fact = 1;

            for (int i = 1; i <= num; i++) {
                fact = fact * i;  // ✅ Correct multiplication
            }

            System.out.println("Factorial of " + num + " is " + fact);
        }
    }*/


public static void main(String[] args)
{
    Scanner sc= new Scanner(System.in);
    String [] name = new String[5];
    int []age=new int[5];
    for(int i=0;i<5;++i){
        System.out.println("enter student name");
        name[i]=sc.nextLine();
        System.out.println("enter student age");
        age[i]=sc.nextInt();
        sc.nextLine();
    }
    for(int i=1;i<5;++i)
    System.out.println(name[i]+"\t"+age[i]);
}
}
