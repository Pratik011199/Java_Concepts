package Collections.InterviewQuestions;
import java.util.*;

public class DutchNationalProblem {

    public static void main(String[] args) {
            int[] input = {1, 1, 2, 2, 2, 2, 0, 0, 0};
            int[] output = rearrangeArray(input);

            System.out.println("Output: " + Arrays.toString(output));
        }

        public static int[] rearrangeArray(int[] arr) {
            // Count occurrences of each number
            Map<Integer, Integer> frequencyMap = new HashMap<>();
            for (int num : arr) {
                frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
            }

            // Create a list of map entries and sort by descending frequency, then by value
            List<Map.Entry<Integer, Integer>> entryList = new ArrayList<>(frequencyMap.entrySet());
            entryList.sort((a, b) -> {
                if (b.getValue().equals(a.getValue())) {
                    return Integer.compare(b.getKey(), a.getKey());
                }
                return Integer.compare(b.getValue(), a.getValue());
            });

            // Build the output array
            int[] result = new int[arr.length];
            int index = 0;
            for (Map.Entry<Integer, Integer> entry : entryList) {
                int value = entry.getKey();
                int count = entry.getValue();
                for (int i = 0; i < count; i++) {
                    result[index++] = value;
                }
            }

            return result;
        }
    }


