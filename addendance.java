import java.util.Scanner;
class main
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("attendance percentage is: ");
        int attendancepercentage = sc.nextInt();
        if(attendancepercentage>=75)
        {
            System.out.println("Allowed to exam");
        }

    }
}