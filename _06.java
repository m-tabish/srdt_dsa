/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
import java.util.Scanner;

public class _06 {
    public static void main(String[] args) {
        String input = "4\nmobile,10000,20\nshoe,5000,10\nwatch,6000,15\nlaptop,35000,5";
        Scanner sc = new Scanner(input);
        int n = Integer.parseInt(sc.nextLine());
        String ans = "";
        int minD = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().split(",");
            String name = p[0];
            int pr = Integer.parseInt(p[1]);
            int per = Integer.parseInt(p[2]);
            int d = (pr * per) / 100;

            if (d < minD) {
                minD = d;
                ans = name;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}
