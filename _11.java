/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _11 {
    public static void main(String[] args) {
        int[][] mat =
                {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}, {17, 18, 19, 20}};
        int r = 5, c = 4;
        int top = 0, bot = r - 1;
        int left = 0, right = c - 1;

        while (top <= bot && left <= right) {
            for (int i = left; i <= right; i++)
                System.out.print(mat[top][i] + " ");
            top++;
            for (int i = top; i <= bot; i++)
                System.out.print(mat[i][right] + " ");
            right--;
            if (top <= bot) {
                for (int i = right; i >= left; i--)
                    System.out.print(mat[bot][i] + " ");
                bot--;
            }
            if (left <= right) {
                for (int i = bot; i >= top; i--)
                    System.out.print(mat[i][left] + " ");
                left++;
            }
        }
        System.out.println();
    }
}
