import java.util.Scanner;

public class problem_5 {
    //------------------A. Beautiful Matrix----------------
    //----------------easy problem-----------------
    public static void main(String[] args) {
        // ----------------take input in first loop----------
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[5][5];
        for(int i = 0;i<5;i++){
            for(int j = 0;j<5;j++){
                arr[i][j] = sc.nextInt();
            }

        }
        // ---------------find the coordinate of the elem ---------------
        int k = 0;
        int l = 0;
        boolean flag = false;
        for(int i = 0;i<5;i++){
            for(int j = 0;j<5;j++){
                if(arr[i][j] == 1) {
                    k = i+1;
                    l = j + 1;
                    flag = true;
                    break;
                }
            }
            if (flag) break;

        }
        // -----------gives the number of operations required---------------
        int ans = Math.abs(3-k) + Math.abs(3-l);
        System.out.print(ans);
        return;
    }
}
