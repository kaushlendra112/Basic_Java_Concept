
public class MultipleCatch {
    public static void main(String[] args) {
        int i = 4;
        int nums[] = new int[5];

        try{
            int j = i/2;
            System.out.println(j);
            System.out.println(nums[5]);
        }
        catch(ArithmeticException obj){
            System.out.println("Cant't Divide by Zero");
        }
        catch(Exception e){
            System.out.println(e);
        }

        String s = null;
        try{
            System.out.println(s.length());
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
