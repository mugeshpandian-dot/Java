import java.util.Scanner;

public class waterintaketracka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 0;

        System.out.println("Enter water intake for 8 times (in ml):");

        for (int i = 1; i <= 8; i++) {
            System.out.print("Time " + i + ": ");
            int water = sc.nextInt();
            total += water;
        }

        System.out.println("Total water consumed = " + total + " ml");

        sc.close();
    }
}