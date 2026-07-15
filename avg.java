public class avg
{
        public static void main(String[] args) 
    {
            int[] arr = {10, 20, 30, 40, 50};
            int sum =0;
            int avg =0;
            int max = arr[0];
            int min = arr[0];
            System.out.println("Array Elements:");
            for (int i = 0; i < arr.length; i++) 
        {
            sum+=arr[i];
            if (arr[i] > max) 
            {
                max = arr[i];
            }
            if (arr[i]< min)
            {
                min = arr[i];
            }
        } 
        avg = sum/arr.length;
        System.out.println(sum + " ");
        System.out.println(avg + " ");
        System.out.println(max + " ");
        System.out.println(min + " ");
    }
}