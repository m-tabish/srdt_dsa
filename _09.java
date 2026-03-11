/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _09 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int tar = 4;

        int l = 0, r = arr.length - 1;
        int ans = -1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (arr[mid] == tar) {
                ans = mid;
                break;
            }
            if (arr[mid] < tar)
                l = mid + 1;
            else
                r = mid - 1;
        }
        System.out.println(ans);
    }
}
