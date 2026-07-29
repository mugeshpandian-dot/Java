import java.util.Scanner;

public class Atmsim {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Balance: ");
        int balance = sc.nextInt();

        System.out.print("Enter Transactions: ");
        int transactions = sc.nextInt();

        try {
            int average = balance / transactions;
            System.out.println("Average Withdrawal: " + average);
        } catch (ArithmeticException e) {
            System.out.println("Cannot calculate average");
        } finally {
            System.out.println("Thank you for using the ATM");
        }

        sc.close();
    }
}