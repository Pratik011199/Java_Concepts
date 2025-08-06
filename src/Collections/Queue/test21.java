package Collections.Queue;

import java.util.Arrays;
import java.util.List;

public class test21 {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("1", "2", "three", "4");

        List<Integer> result = istrings.stream(.map(obj -> {
            if(obj.innstanceof Integer) return (integer) obj;
            if(obj instanceof String){
                try {
                    return integer.parseInt((String) obj);
                }
                catch(Number)
                }
            }
        }))
       // Output: [1, 2, 4]
    }
}
