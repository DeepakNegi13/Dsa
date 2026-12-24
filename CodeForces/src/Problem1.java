import java.util.Scanner;

public class Problem1 {

    //----------- Rating 800 ------------------
    //----------- Watermelon problem ------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%2==0 && n>2) System.out.println("YES");
        else System.out.println("NO");
    }
}
