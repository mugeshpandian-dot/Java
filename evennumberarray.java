public class evennumberarray
{
    public static void main(String[] args) 
    {
        int[] arr = {20, 50, 10, 80, 60};
        System.out.println("Even Numbers in the array are:");
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                System.out.println(arr[i]);
            }
        }
    }
}