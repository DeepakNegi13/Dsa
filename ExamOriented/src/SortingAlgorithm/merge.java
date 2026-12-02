package SortingAlgorithm;


public class merge {
    static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,1};
        mergeSort(arr,0,arr.length-1);
        for (int i = 0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }

    private static void mergeSort(int[] arr, int st, int end) {
        if (st >= end) return;

        int mid = st + (end - st) / 2;
        mergeSort(arr, st, mid);
        mergeSort(arr, mid + 1, end);
        combine(arr, st, mid, end);
    }

    public static void combine(int[] arr, int st, int mid, int end) {
        int[] arr1 = new int[mid - st + 1];
        int[] arr2 = new int[end - mid];

        int k = st;
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = arr[k];
            k++;
        }
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = arr[k];
            k++;
        }

        int i = st;
        int st1 = 0;
        int st2 = 0;

        while (st1 < arr1.length && st2 < arr2.length) {
            if (arr1[st1] <= arr2[st2]) {
                arr[i] = arr1[st1];
                st1++;
            } else {
                arr[i] = arr2[st2];
                st2++;
            }
            i++;
        }

        while (st1 < arr1.length) {
            arr[i] = arr1[st1];
            st1++;
            i++;
        }

        while (st2 < arr2.length) {
            arr[i] = arr2[st2];
            st2++;
            i++;
        }
    }

}
