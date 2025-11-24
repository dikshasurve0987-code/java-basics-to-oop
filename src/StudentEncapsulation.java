public class StudentEncapsulation {
    String name;
    int Marks;

    void setName(String newName) {
        name = newName;
    }

    String getName() {
        return name;
    }

    public void setMarks(int newMarks) {
        if (newMarks >= 0 && newMarks <= 100) {
            Marks = newMarks;
        } else System.out.println("invalid marks");
    }

    public int getMarks() {
        return Marks;
    }
}
class Main1{
    public static void main(String[] args) {
        StudentEncapsulation obj = new StudentEncapsulation();
        obj.setName("Diksha");
        obj.setMarks(89);
        System.out.println("Student name" + obj.getName());
        System.out.println("Student Marks" + obj.getMarks());
    }

    }

