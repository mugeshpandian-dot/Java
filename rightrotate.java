class rightrotate{
    public static void main(String[] args){
        int[] arr = {10, 20, 30, 40, 50};
        int n = arr.length;
        int d = 2; // Number of positions to rotate

        // Right rotate the array by d positions
        for (int i = 0; i < d; i++) {
            int last = arr[n - 1];
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = last;
        }

        // Print the rotated array
        System.out.print("Rotated Array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}