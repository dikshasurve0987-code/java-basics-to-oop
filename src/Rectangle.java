import java.util.Scanner;

//Create a class Rectangle with length and width.
//Add methods to calculate area and perimeter.
public class Rectangle {
    double length;
    double width;
    double calculatearea()
    {
        System.out.println("enter lenth\n"+length);
        System.out.println("enter width\n"+width);
        double area=length*width;
        return area;
    }
    public static void main(String[] args){
        Rectangle r1=new Rectangle();
        r1.length=2;
        r1.width=2;
        System.out.println("calculate area"+r1.calculatearea());

    }

}
