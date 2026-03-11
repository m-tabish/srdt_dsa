/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _05 {
    public static void main(String[] args) {
        int n = 3;
        int[][] arr = {{4, 2}, {4, 0}, {1, 2}};
        for (int i = 0; i < n; i++) {
            int c = arr[i][0];
            int b = arr[i][1];
            int t = (c * 4) + (b * 2);
            System.out.println(t);
        }
        System.out.println("There are total " + n + " dealerships");
        for (int i = 0; i < n; i++) {
            int c = arr[i][0];
            int b = arr[i][1];
            System.out.println(
                    "dealerships" + (i + 1) + " contains " + c + " cars and " + b + " bikes");
        }
        for (int i = 0; i < n; i++) {
            int c = arr[i][0];
            int b = arr[i][1];
            int t = (c * 4) + (b * 2);
            System.out.println("Total number of tyres in dealerships" + (i + 1) + " is (" + c
                    + " x 4) + (" + b + " x 2) = " + t);
        }
    }
}
