package CodingNinjaQuestions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class SmallestSubarraywithKDistinctElemenents {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the arraylist");
        int n = sc.nextInt();
        arr.add(4);
        arr.add(2);
        arr.add(2);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(4);
        arr.add(3);
        System.out.println("Enter the number of distinct integers in the arraylist");
        int K = sc.nextInt();
        System.out.println(smallestSubarray(arr, K));
    }

    public static ArrayList<Integer> smallestSubarray(ArrayList<Integer> arr, int K) {
        int n = arr.size();
        int start = 0;
        int end = n;
        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();
            int j;
            for (j = i; j < n; j++) {
                set.add(arr.get(j));
                if (set.size() == K) {
                    if (j - i < end - start) {
                        start = i;
                        end = j;
                    }
                    break;
                }
            }
            if (j == n) {
                break;
            }
        }
        ArrayList<Integer> ans = new ArrayList<Integer>();
        if (end == n)
        {
            ans.add(-1);
        }
        else
        {
            ans.add(start);
            ans.add(end);
        }

        return ans;

    }
}