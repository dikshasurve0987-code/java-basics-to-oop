//Create a class named Car with properties like brand and color.
//Create objects and display their details
public class Car {
    String name;
    String colour;
    void show() {
        System.out.println("car name is\n" + name);
        System.out.println("car colour is\n" + colour);

    }
    public static void main(String[] args){
        Car obj=new Car();
        obj.name="BMW";
        obj.colour="white";
        obj.name="tesla";
        obj.colour="green";
        obj.show();

    }
}
