 class Revtwono
 {
    public static void main(String[] args) {
        int number = 47; 
    
        int last_no = number % 10;  
        int first_no = number / 10;
        
        int reversed = (last_no * 10) + first_no;
        
        System.out.println("Original: " + number);
        System.out.println("Reversed: " + reversed);
    }
}
