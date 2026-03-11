/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class _25 {
    public static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        Set<Integer> set2 = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                set2.add(num);
            }
        }
        int[] result = new int[set2.size()];
        int i = 0;
        for (int num : set2) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums11 = {1, 2, 2, 1};
        int[] nums12 = {2, 2};
        System.out.println(Arrays.toString(intersection(nums11, nums12)));

        int[] nums21 = {4, 9, 5};
        int[] nums22 = {9, 4, 9, 8, 4};
        System.out.println(Arrays.toString(intersection(nums21, nums22)));
    }
}
