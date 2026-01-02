import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Creating a HashMap
        HashMap<Integer, String> map = new HashMap<>();

        // Adding key-value pairs
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        System.out.println(map);

        System.out.println(map.get(2));  // Output: Banana
        System.out.println(map.get(5));  // Output: null (key doesn't exist)

        System.out.println(map.containsKey(1));  // true
        System.out.println(map.containsValue("Mango")); // false

        map.remove(2);
        
        //Iteration
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // map.forEach((key, value) -> System.out.println(key + " -> " + value));

        System.out.println(map.size());  
        map.clear();  // Removes all elements
        System.out.println(map.isEmpty()); 

    }
}
