import java.util.Scanner;

public class Name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter name");
        String name = sc.nextLine();
        for (int i = 0; i < 10; i++) {
            System.out.println(name);
        }
    }

}
