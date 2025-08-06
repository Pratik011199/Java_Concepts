package Collections.Queue;

public class TEST123 {
    public static void main(String[] args) {

        int[] arr = {2, 2, 3, 1, -1};
        if(arr == null || arr.length == 0){
            System.out.println("Array is empty");
            return;
        }
        Integer first = null, second = null, third = null;
        for (int num : arr) {
            if (first != null && num == first) continue;
            if (second != null && num == second) continue;
            if (third != null && num == third) continue;
            if (first == null || num == third) continue;

            if (first == null || num > first) {
                third = second;
                second = first;
                first = num;
            } else if (second == null || num > second) {
                third = second;
                second = num;
            } else if (third == null || num > third) {
                third = num;
            }
        }
        if (third != null) {
            System.out.println("Third largest: " + third);}
        else if (first != null) {
                System.out.println("Less than 3 distinct elements max value is " + first);
//            } else {
//                System.out.println("Array is empty");
//            }
        }
    }
    }
