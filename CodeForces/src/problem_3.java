import java.util.Scanner;


//-------INSTRUCTION------------
//--------replace class name to 'Main' when submit to codeforces---------------
public class problem_3 {

    //-----------------A TEAM-----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if (a + b + c >= 2) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
