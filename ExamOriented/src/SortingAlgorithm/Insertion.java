package SortingAlgorithm;

public class Insertion {

    static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,1};
        insertionSort(arr);
        for (int i = 0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }

    private static void insertionSort(int[] arr) {
        int n = arr.length;
        for(int i = 0;i<n;i++){
            int key = arr[i];
            int j = i-1;
            while (j>=0){
                if(arr[j]>key){
                    arr[j+1] = arr[j];
                    arr[j] = key;
                }
                j--;
            }
        }
    }
}
