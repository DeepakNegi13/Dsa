package SortingAlgorithm;

public class quick {
    static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,1};
        quickSort(arr,0,arr.length-1);
        for (int i = 0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }

    private static void quickSort(int[] arr, int st, int end) {
        if (st>end) return;
        int pivot = arr[st];
        int i = st;
        int j = end;
        while (i<j){
            while (i<=end && arr[i]<=pivot) i++;
            while (j>=st && arr[j]>pivot) j--;
            if (i>j) break;
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        int temp = arr[j];
        arr[j] = arr[st];
        arr[st] = temp;
        quickSort(arr,st,j-1);
        quickSort(arr,j+1,end);
    }
}
