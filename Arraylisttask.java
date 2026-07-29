import java.util.ArrayList;

public class Arraylisttask {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Bala");
        students.add("Kumar");
        students.add("David");
        students.add("Eshan");

        System.out.println("Student List: " + students);

        System.out.println("Student at index 2: " + students.get(2));

        students.set(3, "Ravi");
        System.out.println("After set(): " + students);

        students.remove(1);
        System.out.println("After remove(): " + students);

        System.out.println("Total Students: " + students.size());

        System.out.println("Is Kumar present? " + students.contains("Kumar"));

        students.clear();

        System.out.println("Final List: " + students);
    }
}