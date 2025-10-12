import java.util.Scanner;

public class Grater {
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enetr number a");
        int a=sc.nextInt();
        System.out.println("enter number b");
        int b=sc.nextInt();
        if(a>b)
        {
            System.out.println(a+ "number is greater than "+b);
        } else if (a<b)
        {
            System.out.println(a +"number is less than" +b);

        }
        else
        {
            System.out.println("both numbers are same");
        }
    }
}