package arrays;

public class Bubble_sort {
    public static void bubbleSort(int[] arr) {
        for(int i=0;i<arr.length-1;i++) {
            for(int j=0;j<arr.length-1-i;j++) {
                if(arr[j]>arr[j+1]) {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void printArray(int[] arr) {
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int[] arr= {2,13,4,1,3,6,28};
        bubbleSort(arr);
        System.out.print("Sorted Array is ");
        printArray(arr);
    }

}

