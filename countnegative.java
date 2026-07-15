public class countnegative {
    public static void main(String[] args) {
        int[] arr = {20, -50, 10, -80, 60};
        int count = 0;
        for (int num : arr) {
            if (num < 0) {
                count++;
            }
        }
        System.out.println("Count of negative numbers = " + count);
    }
}