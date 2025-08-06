package Collections;

public class test20 {
    public static void bubbleSort(int[] arr){
        int n = arr.length;
        boolean swapped;
        for(int i =0; i<n;i++){
            swapped = false;
            for(int j =0;j<n;j++){
                if(arr[j] > arr[j+1]){
                        int temp =arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1]  =temp;
                        swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
        public static void printArray(int[] arr){
            for(int num : arr){
                System.out.println(num + " ");
            }
            System.out.println();
        }
        psv
    }
}
