import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner Sc = new Scanner (System.in);

        System.out.println(" Divisible number: ");
        int number = Sc.nextInt();

        if (number % 5== 0 )
        {
            System.out.println("the number is divisible by 5");
        }
        else
        {
            System.out.println("the number is not divide by 5");
        }
    }
}