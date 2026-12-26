import java.util.Scanner;


//-------INSTRUCTION------------
//--------replace class name to 'Main' when submit to codeforces---------------

public class problem_3 {

    //-----------------Problem Name----------
    //-----------------A TEAM-----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        //----------------check all the number in a particular line-----------------
        for (int i = 0; i < n; i++) {
            //-----------simple intution just check the number is greater then or equal to 2-----------------
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            //---------main logic -----------------
            //-----------you can think some other think also---------------
            if (a + b + c >= 2) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
