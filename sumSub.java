class sumSub{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, };
        int sum = 0;
        
        for (int start = 0; start < arr.length; start++) {
           for(int end=start; end<arr.length;end++){
            for(int k=start;k<=end;k++)
            {
                System.out.print(arr[k]+" ");
                sum += arr[k];
            }
              System.out.print("sum: "+sum+" ");
              System.out.print("Modul ="+sum%2);
              sum=0;
              System.out.println();
        }
    }           
    
    }   

}