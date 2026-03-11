/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _02 {
    public static void getTriplets(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                for (int k = j; k <= n; k++) {
                    if (i * i + j * j == k * k) {
                        System.out.println(i + " " + j + " " + k);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        int limit = 20;
        getTriplets(limit);
    }
}
