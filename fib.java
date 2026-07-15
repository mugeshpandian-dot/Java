import java.util.Scanner;
public class fib
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for fibonacci: ");
        int n = sc.nextInt();
        
        int a = 0;
        int b = 1;
        System.out.println("Fibonacci Sequence up to " + n + " terms:");
        
        for (int i = 1; i <= n; ++i) 
        {
            System.out.print(a + " ");
            int nextTerm = a + b;
            a = b;
            b = nextTerm;
        }
    }
}