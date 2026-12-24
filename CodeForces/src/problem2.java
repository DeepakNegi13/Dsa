import java.util.Scanner;

public class problem2 {
    //----------way too long word--------------

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); // consume the newline after n

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String word = sc.nextLine().trim();
            int len = word.length();

            if (len > 10) {
                out.append(word.charAt(0))
                        .append(len - 2)
                        .append(word.charAt(len - 1))
                        .append('\n');
            } else {
                out.append(word).append('\n');
            }
        }

        System.out.print(out.toString());
        sc.close();
    }
}
