package SortingAlgorithm;

public class selectionSort {
    public static void selection(int[] arr){
        int n = arr.length;
        for(int i = 0;i<n;i++){
            int min = i;
            for(int j = i;j<n;j++) {
                if(arr[min]>arr[j]) min = j;
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }
    static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,1};
        selection(arr);
        for (int i = 0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }
}
