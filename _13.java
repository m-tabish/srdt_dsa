/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _13 {
    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int n = arr.length;

        // Student bubble sort for 2D array
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j][0] > arr[j + 1][0]) {
                    int[] t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }

        int[][] res = new int[n][2];
        int idx = 0;
        res[idx] = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i][0] <= res[idx][1]) {
                if (arr[i][1] > res[idx][1]) {
                    res[idx][1] = arr[i][1];
                }
            } else {
                idx++;
                res[idx] = arr[i];
            }
        }

        System.out.print("[");
        for (int i = 0; i <= idx; i++) {
            System.out.print("[" + res[i][0] + "," + res[i][1] + "]");
            if (i != idx)
                System.out.print(",");
        }
        System.out.println("]");
    }
}
