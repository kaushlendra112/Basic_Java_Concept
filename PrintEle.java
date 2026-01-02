import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class PrintEle {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,7,3,1,6,9,8);

        // for(int i=0; i<nums.size(); i++){
        //     System.out.println(nums.get(i));
        // }

        // for(int n : nums){
        //     System.out.println(n);
        // }

        
        //@Overriding
        Consumer<Integer> con = new Consumer<Integer>() {
            public void accept(Integer n){
                System.out.println(n);
            }
        };

        // Consumer<Integer> con = n -> System.out.println(n);

        nums.forEach(con);

        //nums.forEach(n -> System.out.println(n));
    }
}
