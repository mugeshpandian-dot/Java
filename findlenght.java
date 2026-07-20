public class findlenght{
    public static void main(String[] args) {
    char[] ch = {'j', 'a', 'v', 'a',};
        String str = new String(ch);
        int tot =0;
        
        for (char c:ch){
            tot++;
            System.out.println("char :" +c);
            
        }
        System.out.println(str+" : " +tot);
    } 
}