import java.util.Scanner;

public class problem_4 {
    // ------------------A. Domino piling-----------------
    // thought --> looks for total number of block and try to filll as much as possible---------------
    public static void main(String[] args) {
        // ----------scan the Number "m" and "n"-----------
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        //----------------count the require number of pizza slices-------------
        int count = m*n/2;
        System.out.println(count);
        sc.close();
    }
}
