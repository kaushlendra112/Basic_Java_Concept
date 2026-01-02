public class WrapperClass {
    public static void main(String[] args) {
        int num = 8;
        Integer num1 = num; //AutoBoxing
        //Integer num1 = new Integer(num); //Boxing (show warning)

        int num2 = num1; //Auto-UnBoxing
        //int num2 = num1.intValue(); //unBoxing

        System.out.println(num2);

        //Some method in Integer class
        String str = "123";
        int num3 = Integer.parseInt(str);

        System.out.println(num3 * 2);
    }
}
