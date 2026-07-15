import java.util.Scanner;
    public class Main 
    {
        public static void main(String[] args)
        {
            Scanner Sc = new Scanner(System.in);
            System.out.println(" Enter the vowels : ");
            String str = Sc.nextLine();
            int count = 0;
            for(int i = 0; i < str.length(); i++)
            {
                char ch = str.charAt(i);
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                   ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
                {
                    count++;
                }
            }   System.out.println("The number of vowels is: " + count);

        }
    }
