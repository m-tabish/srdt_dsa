/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
import java.util.Scanner;

public class _03 {
    public static void main(String[] args) {
        String input = "3\n3\n4\n2\n50 60 70\n90 98 76 67\n89 76";
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        sc.close();
        int[] sub = new int[n];
        for (int i = 0; i < n; i++) {
            sub[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            int max = 0;
            for (int j = 0; j < sub[i]; j++) {
                int m = sc.nextInt();
                if (m < 0 || m > 100) {
                    System.out.println("You have entered invalid mark.");
                    return;
                }
                if (m > max)
                    max = m;
            }
            System.out.println("Maximum mark in " + (i + 1) + " semester: " + max);
        }
    }
}
