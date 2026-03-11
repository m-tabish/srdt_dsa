/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
import java.util.Scanner;

public class _10 {
    public static void main(String[] args) {
        String input = "10\n1 2 3 3 4 1 4 5 1 2";
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (vis[i])
                continue;
            int cnt = 1;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    cnt++;
                    vis[j] = true;
                }
            }
            System.out.println(arr[i] + " occurs " + cnt + " times");
        }
        sc.close();
    }
}
