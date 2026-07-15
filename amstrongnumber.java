import java.util.Scanner;
public class amstrongnumber
{
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
        int a =num;
        int sum=0;
        while(num>0)
        {
            int rem=num%10;
            sum=sum+(rem*rem*rem);
            num=num/10;
        }
        if(sum==a)
        {
            System.out.println("armstrong number");
        }
        else
        {
            System.out.println("not armstrong number");
        }
    }
}