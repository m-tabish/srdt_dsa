/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _22 {
    public static int getPairsCount(int[] arr, int target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 5, 7, -1, 5};
        System.out.println(getPairsCount(arr1, 6));

        int[] arr2 = {1, 1, 1, 1};
        System.out.println(getPairsCount(arr2, 2));

        int[] arr3 = {10, 12, 10, 15, -1};
        System.out.println(getPairsCount(arr3, 125));
    }
}
