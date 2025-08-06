package arrays;

public class ReverseArray1 extends Swap{
    public static void main(String[] args) {
        int[] arr = {1,45,2,78,43};
        Reverse(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);

        }

    }
    public static void Reverse(int[] arr){
        int start=0;
        int end =(arr.length)-1;
        while(start<end){
            Swap(arr,start,end);
            start++;
            end--;

        }
    }
}