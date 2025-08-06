package Collections.mapConcepts;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class sortHashMap {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",25);
        map.put("B",15);
        map.put("C",34);
        // Sorting in ascending order
        Map<String,Integer> resultAsc = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(oldVal, newVal)-> oldVal, LinkedHashMap::new));
        System.out.println(resultAsc);
        //Sorting in descending order
        Map<String,Integer> resultDesc = map.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(oldVal, newVal)-> oldVal, LinkedHashMap::new));
        System.out.println(resultDesc);
    }
}
