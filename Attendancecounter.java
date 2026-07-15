import java.util.Scanner;
public class Attendancecounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int present = 0;
        int absent = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter attendance for student " + i + " (0/1): ");
            String attendance = scanner.nextLine().trim();

            if (attendance.equals("1")) {
                present++;
            } else if (attendance.equals("0")) {
                absent++;
            } else {
                System.out.println("Invalid input. Please enter '1' for present or '0' for absent.");
                i--; // Decrement i to repeat the iteration for the same student
            }
        }
        System.out.println("Total Present: " + present);
        System.out.println("Total Absent: " + absent);
    }
}