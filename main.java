import java.util.Scanner;
class Swap
{ 
    public static void main(String[] args)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("First number:");
    int a =sc.nextInt();
    System.out.println("Second no:");
    int b =sc.nextInt();
    a=a+b;
    b=a-b;
    a=a-b;
    System.out.println("After swap:");
    System.out.println("a="+a);
    System.out.println("b="+b);    
    }
}