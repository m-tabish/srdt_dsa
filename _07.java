/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _07 {
    public static void main(String[] args) {
        int n = 54;
        if (n == 0) {
            System.out.println("No Factors");
            return;
        }
        if (n < 0)
            n = -n;

        int cnt = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0)
                cnt++;
        }

        int[] arr = new int[cnt];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                arr[idx++] = i;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println();
    }
}
