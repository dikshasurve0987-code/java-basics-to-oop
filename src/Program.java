//Create a class named Car with properties like brand and color.
// Create objects and display their
        //details
public class Program {
    String name;
    int age;

    public void show() {
        System.out.println("name" + name);
        System.out.println("age" + age);
    }

    public static void main(String[] args) {
        Program obj = new Program();
        obj.name = "diksha";
        obj.age = 19;
        obj.show();
    }
}