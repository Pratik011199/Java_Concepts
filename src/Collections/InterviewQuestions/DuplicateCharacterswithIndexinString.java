package Collections.InterviewQuestions;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DuplicateCharacterswithIndexinString {
    public static void main(String[] args) {
        String str = "I am a good boy";
        findDuplicateCharacters(str);
    }

    public static void findDuplicateCharacters(String str) {
        // Map to store character frequencies and their indices
        Map<Character, List<Integer>> charMap = new LinkedHashMap<>();

        // Populate the map with characters and their indices
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!charMap.containsKey(c)) {
                charMap.put(c, new ArrayList<>());
            }
            charMap.get(c).add(i + 1); // Storing 1-based index
        }

        // Print duplicates with their frequency and indices
        for (Map.Entry<Character, List<Integer>> entry : charMap.entrySet()) {
            char c = entry.getKey();
            List<Integer> indices = entry.getValue();
            if (indices.size() > 1) {
                System.out.print(c + "," + indices.size() + ",");
                for (int i = 0; i < indices.size(); i++) {
                    System.out.print(indices.get(i));
                    if (i < indices.size() - 1) {
                        System.out.print(",");
                    }
                }
                System.out.println();
            }
        }
    }

}