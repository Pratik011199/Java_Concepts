package arrays;

public class Maxvalue {
    public static void main(String[] args) {
        int[] arr = {1, 45, 2, 78, 43};
        System.out.println(Max(arr));
        //for (int i = 0; i < arr.length; i++) {
          //  System.out.println(arr[i]);
        //}
    }
    public static int Max(int[] arr){
        int max = arr[0];
        for(int i= 1;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        return max;

    }
}



