package arrays;

public class Frequency_of_a_digit {

    // Function to count occurrences
    // in an element
    static int countOccurrences(int num, int K)
    {

        // If num is 0
        if (K == 0 && num == 0)
            return 1;

        // Initialize count
        int count = 0;

        // Count for occurrences of digit K
        while (num > 0) {
            if (num % 10 == K)
                count++;
            num /= 10;
        }
        return count;
    }

    // Function to return sum of
    // total occurrences of digit K
    static int totalOccurrences(int arr[], int N, int K)
    {

        // Initialize sum
        int sum = 0;

        // Traverse the array
        for (int i = 0; i < N; i++) {
            sum += countOccurrences(arr[i], K);
        }

        return sum;
    }

    // Driver Code
    public static void main (String[] args)
    {

        int arr[] = { 15, 66, 26, 91 };
        int K = 6;
        int N = arr.length;
        System.out.println( totalOccurrences(arr, N, K));
    }
}

