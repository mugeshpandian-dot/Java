public class exc2{
    public static void main(String[] args){
        try{
            int a=10;
            int b=0;
            int result=a/b;
            System.out.println(result);
        }
        catch (ArithmeticException e){

        }
        finally{
            System.out.println("This block always executes");
        }
    }
}