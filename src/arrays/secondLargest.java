package arrays;

public class secondLargest {

        public static void main(String[] args) {

            int[] arr = {1, 6, 3, 7, 8, 8, 4};

            int largest = Integer.MIN_VALUE;
            int secondLargest = Integer.MIN_VALUE;
//        Arrays.sort(arr);
//        int n = arr.length;
//        int secondLargest = arr[n-2];
//        System.out.println(secondLargest);
            for(int num: arr){
                if(num>largest){
                    secondLargest=largest;
                    largest=num;
                }
                else if(num>secondLargest && num!=largest){
                    secondLargest=num;
                }
            }
            if(secondLargest==Integer.MIN_VALUE){
                System.out.println("second largest not found");
            }
            else{
                System.out.println("second largest element is " + secondLargest);
            }
        }
    }
