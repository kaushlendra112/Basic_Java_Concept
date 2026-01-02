@FunctionalInterface //SAM = single Abstract method
interface A{
    int add(int i, int j);
}

public class ReturnInLemdaExp {
    public static void main(String[] args) {
        // A obj = (int i, int j) ->
        //     {
        //         return i+j;
        //     };

        A obj = (i, j) -> i+j;
        int result = obj.add(3,5);
        System.out.println(result);
    }
}
