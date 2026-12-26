import java.util.Scanner;

public class problem_6 {
    //----------------A. Next Round--------------------
    public static void main(String[] args) {
        // ----------------take input in first loop----------
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        // ----------------------find the k th place element----------------
        k = arr[k-1];
        int count = 0;
        int i = 0;
        //----------count the element which are greater then or equal to kth elem and also positive----------------
        while(i<n && arr[i]>0 && arr[i]>=k){
            count++;
            i++;
        }
        // ------------print count---------------
        System.out.print(count);
        sc.close();
    }
}
