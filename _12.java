/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _12 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 7, 7, 5};
        int n = arr.length;
        if (n < 2) {
            System.out.println("Second Smallest : -1");
            System.out.println("Second Largest : -1");
            return;
        }

        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] < min1) {
                min2 = min1;
                min1 = arr[i];
            } else if (arr[i] < min2 && arr[i] != min1) {
                min2 = arr[i];
            }

            if (arr[i] > max1) {
                max2 = max1;
                max1 = arr[i];
            } else if (arr[i] > max2 && arr[i] != max1) {
                max2 = arr[i];
            }
        }

        if (min2 == Integer.MAX_VALUE)
            min2 = -1;
        if (max2 == Integer.MIN_VALUE)
            max2 = -1;

        System.out.println("Second Smallest : " + min2);
        System.out.println("Second Largest : " + max2);
    }
}
