import java.io.FileReader;
import java.io.IOException;

public class check{
    public static void main(String[] args){

        try{
            FileReader file=new FileReader("attanace.csv");
            System.out.println("file opened");
        }
        catch(IOException e){
            System.out.println("File not found");
        }
    }
}