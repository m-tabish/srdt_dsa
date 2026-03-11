/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _14 {
    public static void checkIdentical(int[][] A, int[][] B) {
        if (A.length != B.length || A[0].length != B[0].length) {
            System.out.println("Matrices are not identical");
            return;
        }
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                if (A[i][j] != B[i][j]) {
                    System.out.println("Matrices are not identical");
                    return;
                }
            }
        }
        System.out.println("Matrices are identical");
    }

    public static void main(String[] args) {
        int[][] A = {{1, 1, 1, 1}, {2, 2, 2, 2}, {3, 3, 3, 3}, {4, 4, 4, 4}};
        int[][] B = {{1, 1, 1, 1}, {2, 2, 2, 2}, {3, 3, 3, 3}, {4, 4, 4, 4}};
        checkIdentical(A, B);
    }
}
