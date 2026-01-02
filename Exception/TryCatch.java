
public class TryCatch {
    public static void main(String[] args) {
        int i = 0;

        try{
            int j = 5/i;
            System.out.println(j);
        } //next line only work, when try throw any error
        catch(Exception obj){
            System.out.println("Somthing went wrong..");
        }
    }
}
