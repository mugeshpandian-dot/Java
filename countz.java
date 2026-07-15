public class countz
{
            public static void main(String[] args) 
    {
                int[] arr = {5, 0, -2, 0, 10, 0};
                int count = 0;
                for (int i = 0; i < arr.length; i++) 
        {
                if (arr[i] == 0) 
            {
                count++;
            }
        }
        System.out.println("Zeroes = " + count);
}   }
