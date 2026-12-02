package SortingAlgorithm;

public class shell {
    static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,1};
        shellSort(arr);
        for (int i = 0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }

    private static void shellSort(int[] arr) {
        int n = arr.length;
        int gap = n/2;
        while (gap>=1){
            int i = 0;
            int j = gap;
            while (j<n){
                if (arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] =temp;
                    if (i>=gap && arr[i]<arr[i-gap]){
                        int temp2 = arr[i];
                        arr[i] = arr[i-gap];
                        arr[i-gap] =temp2;
                    }
                }
                i++;
                j++;
            }
            gap = gap / 2;
        }
    }

}
