import java.util.Scanner;

public class Method {
   // public static void main() {
/*int a=5;
int b=10;
int c=a+b;
        System.out.println("addition"+ c);
    }P*/
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int a=sc.nextInt();
        System.out.println("enter b value");
        int b=sc.nextInt();
        int c =a+ b;
        int d=a-b;
        System.out.println("Addition = " + c+"\n substraction="+d);
    }
        static int logic(int a,int b)
        {
            return (a+b);
        }
        static int logic1(int a,int b)
        {
            return (a-b);
        }
}
