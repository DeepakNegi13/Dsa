package SortingAlgorithm;


public class bubbleSort {
    public static void bubblesort(int[] arr){
        int n = arr.length;
        int i = 0;
        while(i<n){
            boolean flag = true;
            for(int j = 0;j<n-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = false;
                }
            }
            if(flag) break;
            i++;
        }
    }
    static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,1};
        bubblesort(arr);
        for (int i = 0;i<arr.length;i++) System.out.print(arr[i]+" ");

    }
}
