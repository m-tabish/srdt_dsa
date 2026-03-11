/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _15 {
    public static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void print(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1)
                System.out.print(",");
        }
        System.out.println("}");
    }

    public static void main(String[] args) {
        int[] arr1 = {5, 4, 3, 2, 1};
        reverseArray(arr1);
        print(arr1);

        int[] arr2 = {10, 20, 30, 40};
        reverseArray(arr2);
        print(arr2);
    }
}
