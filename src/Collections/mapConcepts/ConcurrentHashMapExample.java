package Collections.mapConcepts;
import java.util.concurrent.ConcurrentHashMap;
public class ConcurrentHashMapExample {

        public static void main(String[] args) {
            ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

            // Thread-safe insert
            map.put("apple", 10);
            map.put("banana", 20);

            // Fetch value
            System.out.println(map.get("apple"));  // Output: 10

            // Atomic operation (only put if absent)
            map.putIfAbsent("apple", 100);  // Won't overwrite
            map.computeIfAbsent("cherry", k -> 15);// Insert if not present
            System.out.println(map);
            map.forEach((k,v) -> System.out.println("Key:" + k + " Value:" + v));
        }
    }

