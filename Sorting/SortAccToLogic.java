import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class SortAccToLogic {
    public static void main(String[] args) {
        Comparator<Integer> com = new Comparator<Integer>() {
            public int compare(Integer i, Integer j){
                if(i%10 > j%10) return 1; //Swap
                else return -1; //Not Swap
            }
        };

    HashMap
        List<Integer> nums = new ArrayList<>();
        nums.add(51);
        nums.add(29);
        nums.add(94);
        nums.add(42);
        nums.add(37);

        System.out.println(nums);

        Collections.sort(nums, com);
        System.out.println(nums);
    }
}
